package edu.hacettepe.cmp453.group16.dsl.ocl;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EClassifier;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EEnumLiteral;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EStructuralFeature;

/**
 * A small interpreter for the subset of OCL that is used by the invariants of the Submission 1
 * metamodel. It parses the ORIGINAL expression text stored in the Ecore annotations
 * ({@code http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot}) and evaluates it reflectively on
 * dynamic EObjects.
 *
 * <p>Supported: {@code self}, property navigation, {@code size() oclIsKindOf(T) oclIsTypeOf(T)
 * oclIsUndefined()}, collection operations {@code ->forAll ->exists ->isUnique ->select ->reject
 * ->collect ->size ->isEmpty ->notEmpty ->includes ->excludes} (iterators with one or more
 * variables), enum literals {@code Type::LITERAL}, {@code = <> < <= > >=}, {@code + - * /},
 * {@code and or xor implies not}, {@code if then else endif}, Integer/Real/String/Boolean literals.
 * Undefined navigation (on null) yields {@code invalid}; a constraint is satisfied only if it
 * evaluates to {@code true}. This is NOT a complete OCL implementation (see technical report).
 */
public final class OclEvaluator {

	/** OCL {@code invalid}. */
	public static final Object INVALID = new Object() {
		@Override
		public String toString() {
			return "invalid";
		}
	};

	/** Thrown for expressions outside the supported subset or with unknown names. */
	public static final class OclException extends RuntimeException {
		private static final long serialVersionUID = 1L;

		public OclException(String message) {
			super(message);
		}
	}

	/**
	 * Thrown when an expression navigates to an unresolved cross-reference (EMF proxy). The value
	 * of such a constraint is unknown; the caller reports the unresolved reference instead.
	 */
	public static final class UnresolvedReferenceException extends RuntimeException {
		private static final long serialVersionUID = 1L;

		public UnresolvedReferenceException(String feature) {
			super("unresolved reference " + feature);
		}
	}

	private interface Node {
		Object eval(Map<String, Object> env);
	}

	private final EPackage typePackage;
	private final Map<String, Node> cache = new ConcurrentHashMap<>();

	public OclEvaluator(EPackage typePackage) {
		this.typePackage = typePackage;
	}

	/** Parses (cached) and evaluates the expression with {@code self} bound to the given object. */
	public Object evaluate(String expression, EObject self) {
		Node node = cache.computeIfAbsent(expression, e -> new Parser(e).parseAll());
		Map<String, Object> env = new HashMap<>();
		env.put("self", self);
		return node.eval(env);
	}

	/** {@code true} iff the expression evaluates to Boolean true. */
	public boolean holds(String expression, EObject self) {
		return Boolean.TRUE.equals(evaluate(expression, self));
	}

	/** Checks that the expression is syntactically inside the supported subset. */
	public void parseOnly(String expression) {
		cache.computeIfAbsent(expression, e -> new Parser(e).parseAll());
	}

	// ------------------------------------------------------------------ tokenizer

	private enum T {
		IDENT, NUMBER, STRING, SYM, EOF
	}

	private record Tok(T type, String text, int pos) {
	}

	private static final String[] SYMBOLS = { "->", "::", "<=", ">=", "<>", "=", "<", ">", "(", ")", ",", "|", ".",
			"+", "-", "*", "/", ":" };

	private static List<Tok> tokenize(String s) {
		List<Tok> out = new ArrayList<>();
		int i = 0;
		while (i < s.length()) {
			char c = s.charAt(i);
			if (Character.isWhitespace(c)) {
				i++;
				continue;
			}
			if (Character.isLetter(c) || c == '_') {
				int j = i;
				while (j < s.length() && (Character.isLetterOrDigit(s.charAt(j)) || s.charAt(j) == '_')) {
					j++;
				}
				out.add(new Tok(T.IDENT, s.substring(i, j), i));
				i = j;
				continue;
			}
			if (Character.isDigit(c)) {
				int j = i;
				while (j < s.length() && Character.isDigit(s.charAt(j))) {
					j++;
				}
				if (j + 1 < s.length() && s.charAt(j) == '.' && Character.isDigit(s.charAt(j + 1))) {
					j++;
					while (j < s.length() && Character.isDigit(s.charAt(j))) {
						j++;
					}
				}
				out.add(new Tok(T.NUMBER, s.substring(i, j), i));
				i = j;
				continue;
			}
			if (c == '\'') {
				int j = i + 1;
				StringBuilder sb = new StringBuilder();
				while (j < s.length() && s.charAt(j) != '\'') {
					sb.append(s.charAt(j));
					j++;
				}
				if (j >= s.length()) {
					throw new OclException("Unterminated string literal at " + i);
				}
				out.add(new Tok(T.STRING, sb.toString(), i));
				i = j + 1;
				continue;
			}
			boolean matched = false;
			for (String sym : SYMBOLS) {
				if (s.startsWith(sym, i)) {
					out.add(new Tok(T.SYM, sym, i));
					i += sym.length();
					matched = true;
					break;
				}
			}
			if (!matched) {
				throw new OclException("Unexpected character '" + c + "' at " + i);
			}
		}
		out.add(new Tok(T.EOF, "", s.length()));
		return out;
	}

	// ------------------------------------------------------------------ parser

	private final class Parser {
		private final String source;
		private final List<Tok> toks;
		private int p;

		Parser(String source) {
			this.source = source;
			this.toks = tokenize(source);
		}

		Node parseAll() {
			Node n = expr();
			if (peek().type != T.EOF) {
				throw err("Unexpected '" + peek().text + "'");
			}
			return n;
		}

		private OclException err(String msg) {
			return new OclException(msg + " at position " + peek().pos + " in: " + source);
		}

		private Tok peek() {
			return toks.get(p);
		}

		private boolean isSym(String s) {
			return peek().type == T.SYM && peek().text.equals(s);
		}

		private boolean isKw(String s) {
			return peek().type == T.IDENT && peek().text.equals(s);
		}

		private void expectSym(String s) {
			if (!isSym(s)) {
				throw err("Expected '" + s + "'");
			}
			p++;
		}

		private void expectKw(String s) {
			if (!isKw(s)) {
				throw err("Expected '" + s + "'");
			}
			p++;
		}

		private String ident() {
			if (peek().type != T.IDENT) {
				throw err("Expected identifier");
			}
			return toks.get(p++).text;
		}

		Node expr() {
			return implies();
		}

		private Node implies() {
			Node left = or();
			while (isKw("implies")) {
				p++;
				Node l = left;
				Node r = or();
				left = env -> {
					Object a = l.eval(env);
					if (Boolean.FALSE.equals(a)) {
						return Boolean.TRUE;
					}
					Object b = r.eval(env);
					if (Boolean.TRUE.equals(b)) {
						return Boolean.TRUE;
					}
					if (Boolean.TRUE.equals(a) && Boolean.FALSE.equals(b)) {
						return Boolean.FALSE;
					}
					return INVALID;
				};
			}
			return left;
		}

		private Node or() {
			Node left = and();
			while (isKw("or") || isKw("xor")) {
				boolean xor = isKw("xor");
				p++;
				Node l = left;
				Node r = and();
				if (xor) {
					left = env -> {
						Object a = l.eval(env);
						Object b = r.eval(env);
						if (a instanceof Boolean x && b instanceof Boolean y) {
							return x ^ y;
						}
						return INVALID;
					};
				} else {
					left = env -> {
						Object a = l.eval(env);
						if (Boolean.TRUE.equals(a)) {
							return Boolean.TRUE;
						}
						Object b = r.eval(env);
						if (Boolean.TRUE.equals(b)) {
							return Boolean.TRUE;
						}
						if (Boolean.FALSE.equals(a) && Boolean.FALSE.equals(b)) {
							return Boolean.FALSE;
						}
						return INVALID;
					};
				}
			}
			return left;
		}

		private Node and() {
			Node left = equality();
			while (isKw("and")) {
				p++;
				Node l = left;
				Node r = equality();
				left = env -> {
					Object a = l.eval(env);
					if (Boolean.FALSE.equals(a)) {
						return Boolean.FALSE;
					}
					Object b = r.eval(env);
					if (Boolean.FALSE.equals(b)) {
						return Boolean.FALSE;
					}
					if (Boolean.TRUE.equals(a) && Boolean.TRUE.equals(b)) {
						return Boolean.TRUE;
					}
					return INVALID;
				};
			}
			return left;
		}

		private Node equality() {
			Node left = relational();
			while (isSym("=") || isSym("<>")) {
				boolean eq = isSym("=");
				p++;
				Node l = left;
				Node r = relational();
				left = env -> {
					Object a = l.eval(env);
					Object b = r.eval(env);
					if (a == INVALID || b == INVALID) {
						return INVALID;
					}
					boolean same = oclEquals(a, b);
					return eq ? same : !same;
				};
			}
			return left;
		}

		private Node relational() {
			Node left = additive();
			while (isSym("<") || isSym(">") || isSym("<=") || isSym(">=")) {
				String op = toks.get(p++).text;
				Node l = left;
				Node r = additive();
				left = env -> compare(op, l.eval(env), r.eval(env));
			}
			return left;
		}

		private Node additive() {
			Node left = multiplicative();
			while (isSym("+") || isSym("-")) {
				String op = toks.get(p++).text;
				Node l = left;
				Node r = multiplicative();
				left = env -> arithmetic(op, l.eval(env), r.eval(env));
			}
			return left;
		}

		private Node multiplicative() {
			Node left = unary();
			while (isSym("*") || isSym("/")) {
				String op = toks.get(p++).text;
				Node l = left;
				Node r = unary();
				left = env -> arithmetic(op, l.eval(env), r.eval(env));
			}
			return left;
		}

		private Node unary() {
			if (isKw("not")) {
				p++;
				Node n = unary();
				return env -> {
					Object v = n.eval(env);
					return v instanceof Boolean b ? !b : INVALID;
				};
			}
			if (isSym("-")) {
				p++;
				Node n = unary();
				return env -> {
					BigDecimal v = number(n.eval(env));
					return v == null ? INVALID : v.negate();
				};
			}
			return postfix();
		}

		private Node postfix() {
			Node n = primary();
			while (true) {
				if (isSym(".")) {
					p++;
					String name = ident();
					if (isSym("(")) {
						p++;
						List<Node> args = args();
						Node src = n;
						n = env -> dotOperation(name, src.eval(env), evalAll(args, env));
					} else {
						Node src = n;
						n = env -> navigate(src.eval(env), name);
					}
				} else if (isSym("->")) {
					p++;
					String name = ident();
					expectSym("(");
					List<String> vars = tryIteratorVariables();
					if (vars != null) {
						Node body = expr();
						expectSym(")");
						Node src = n;
						n = env -> iterate(name, src.eval(env), vars, body, env);
					} else {
						List<Node> args = args();
						Node src = n;
						n = env -> collectionOperation(name, src.eval(env), evalAll(args, env));
					}
				} else {
					return n;
				}
			}
		}

		/** Returns iterator variable names if the input is "v1, v2 (: Type)? |", else null (no consumption). */
		private List<String> tryIteratorVariables() {
			int save = p;
			List<String> vars = new ArrayList<>();
			while (peek().type == T.IDENT) {
				vars.add(toks.get(p++).text);
				if (isSym(":")) {
					p++;
					ident();
				}
				if (isSym(",")) {
					p++;
					continue;
				}
				break;
			}
			if (!vars.isEmpty() && isSym("|")) {
				p++;
				return vars;
			}
			p = save;
			return null;
		}

		private List<Node> args() {
			List<Node> args = new ArrayList<>();
			if (isSym(")")) {
				p++;
				return args;
			}
			args.add(expr());
			while (isSym(",")) {
				p++;
				args.add(expr());
			}
			expectSym(")");
			return args;
		}

		private Node primary() {
			Tok t = peek();
			if (t.type == T.NUMBER) {
				p++;
				BigDecimal v = new BigDecimal(t.text);
				return env -> v;
			}
			if (t.type == T.STRING) {
				p++;
				String v = t.text;
				return env -> v;
			}
			if (isSym("(")) {
				p++;
				Node n = expr();
				expectSym(")");
				return n;
			}
			if (t.type == T.IDENT) {
				switch (t.text) {
				case "true":
					p++;
					return env -> Boolean.TRUE;
				case "false":
					p++;
					return env -> Boolean.FALSE;
				case "null":
					p++;
					return env -> null;
				case "invalid":
					p++;
					return env -> INVALID;
				case "if": {
					p++;
					Node c = expr();
					expectKw("then");
					Node a = expr();
					expectKw("else");
					Node b = expr();
					expectKw("endif");
					return env -> {
						Object v = c.eval(env);
						if (Boolean.TRUE.equals(v)) {
							return a.eval(env);
						}
						if (Boolean.FALSE.equals(v)) {
							return b.eval(env);
						}
						return INVALID;
					};
				}
				default:
					break;
				}
				p++;
				String name = t.text;
				if (isSym("::")) {
					p++;
					String literal = ident();
					EEnumLiteral lit = enumLiteral(name, literal);
					return env -> lit;
				}
				return env -> {
					if (env.containsKey(name)) {
						return env.get(name);
					}
					EClassifier type = typePackage.getEClassifier(name);
					if (type == null) {
						throw new OclException("Unknown variable or type '" + name + "'");
					}
					return type;
				};
			}
			throw err("Unexpected '" + t.text + "'");
		}

		private EEnumLiteral enumLiteral(String type, String literal) {
			EClassifier c = typePackage.getEClassifier(type);
			if (!(c instanceof EEnum e)) {
				throw err("Unknown enumeration '" + type + "'");
			}
			EEnumLiteral lit = e.getEEnumLiteral(literal);
			if (lit == null) {
				throw err("Unknown literal '" + type + "::" + literal + "'");
			}
			return lit;
		}
	}

	// ------------------------------------------------------------------ semantics

	private static List<Object> evalAll(List<Node> nodes, Map<String, Object> env) {
		List<Object> out = new ArrayList<>(nodes.size());
		for (Node n : nodes) {
			out.add(n.eval(env));
		}
		return out;
	}

	private static BigDecimal number(Object v) {
		if (v instanceof BigDecimal b) {
			return b;
		}
		if (v instanceof Integer || v instanceof Long || v instanceof Short || v instanceof Byte) {
			return BigDecimal.valueOf(((Number) v).longValue());
		}
		if (v instanceof Double || v instanceof Float) {
			double d = ((Number) v).doubleValue();
			if (Double.isNaN(d) || Double.isInfinite(d)) {
				return null;
			}
			return BigDecimal.valueOf(d);
		}
		return null;
	}

	static boolean oclEquals(Object a, Object b) {
		if (a == null || b == null) {
			return a == b;
		}
		BigDecimal x = number(a);
		BigDecimal y = number(b);
		if (x != null && y != null) {
			return x.compareTo(y) == 0;
		}
		if (a instanceof Enumerator ea && b instanceof Enumerator eb) {
			return ea.getName().equals(eb.getName());
		}
		if (a instanceof EObject || b instanceof EObject) {
			return a == b;
		}
		if (a instanceof List<?> la && b instanceof List<?> lb) {
			if (la.size() != lb.size()) {
				return false;
			}
			for (int i = 0; i < la.size(); i++) {
				if (!oclEquals(la.get(i), lb.get(i))) {
					return false;
				}
			}
			return true;
		}
		return Objects.equals(a, b);
	}

	private static Object compare(String op, Object a, Object b) {
		int c;
		BigDecimal x = number(a);
		BigDecimal y = number(b);
		if (x != null && y != null) {
			c = x.compareTo(y);
		} else if (a instanceof String s && b instanceof String t) {
			c = s.compareTo(t);
		} else {
			return INVALID;
		}
		return switch (op) {
		case "<" -> c < 0;
		case ">" -> c > 0;
		case "<=" -> c <= 0;
		case ">=" -> c >= 0;
		default -> INVALID;
		};
	}

	private static Object arithmetic(String op, Object a, Object b) {
		BigDecimal x = number(a);
		BigDecimal y = number(b);
		if (x == null || y == null) {
			return INVALID;
		}
		return switch (op) {
		case "+" -> x.add(y);
		case "-" -> x.subtract(y);
		case "*" -> x.multiply(y);
		case "/" -> y.signum() == 0 ? INVALID : x.divide(y, MathContext.DECIMAL64);
		default -> INVALID;
		};
	}

	private static Object navigate(Object source, String property) {
		if (source == INVALID || source == null) {
			return INVALID;
		}
		if (source instanceof List<?> list) {
			List<Object> out = new ArrayList<>();
			for (Object e : list) {
				Object v = navigate(e, property);
				if (v == INVALID) {
					return INVALID;
				}
				if (v instanceof List<?> l) {
					out.addAll(l);
				} else if (v != null) {
					out.add(v);
				}
			}
			return out;
		}
		if (!(source instanceof EObject eo)) {
			throw new OclException("Cannot navigate '" + property + "' on " + source.getClass().getSimpleName());
		}
		EStructuralFeature f = eo.eClass().getEStructuralFeature(property);
		if (f == null) {
			throw new OclException("Unknown property '" + property + "' of " + eo.eClass().getName());
		}
		if (f.isMany()) {
			List<Object> values = new ArrayList<Object>((Collection<?>) eo.eGet(f));
			for (Object v : values) {
				if (v instanceof EObject ref && ref.eIsProxy()) {
					throw new UnresolvedReferenceException(eo.eClass().getName() + "." + property);
				}
			}
			return values;
		}
		if (f.isUnsettable() && !eo.eIsSet(f)) {
			return null;
		}
		Object v = eo.eGet(f);
		if (v instanceof EObject ref && ref.eIsProxy()) {
			throw new UnresolvedReferenceException(eo.eClass().getName() + "." + property);
		}
		return v;
	}

	private static Object dotOperation(String name, Object source, List<Object> args) {
		switch (name) {
		case "oclIsUndefined":
			return source == null || source == INVALID;
		case "oclIsInvalid":
			return source == INVALID;
		default:
			break;
		}
		if (source == INVALID || source == null) {
			return INVALID;
		}
		switch (name) {
		case "size":
			if (source instanceof String s) {
				return BigDecimal.valueOf(s.length());
			}
			if (source instanceof List<?> l) {
				return BigDecimal.valueOf(l.size());
			}
			return INVALID;
		case "oclIsKindOf":
		case "oclIsTypeOf": {
			if (args.size() != 1 || !(args.get(0) instanceof EClassifier type)) {
				throw new OclException(name + " expects a type argument");
			}
			if (source instanceof EObject eo && type instanceof EClass ec) {
				return name.equals("oclIsTypeOf") ? eo.eClass() == ec
						: eo.eClass() == ec || ec.isSuperTypeOf(eo.eClass());
			}
			return type.isInstance(source);
		}
		case "toUpper":
			return source instanceof String s ? s.toUpperCase(java.util.Locale.ROOT) : INVALID;
		case "toLower":
			return source instanceof String s ? s.toLowerCase(java.util.Locale.ROOT) : INVALID;
		case "abs": {
			BigDecimal v = number(source);
			return v == null ? INVALID : v.abs();
		}
		default:
			if (source instanceof List<?>) {
				return collectionOperation(name, source, args);
			}
			throw new OclException("Unsupported operation '" + name + "()'");
		}
	}

	private static List<?> asCollection(Object source) {
		if (source instanceof List<?> l) {
			return l;
		}
		List<Object> single = new ArrayList<>();
		if (source != null) {
			single.add(source);
		}
		return single;
	}

	private static Object collectionOperation(String name, Object source, List<Object> args) {
		if (source == INVALID) {
			return INVALID;
		}
		List<?> c = asCollection(source);
		switch (name) {
		case "size":
			return BigDecimal.valueOf(c.size());
		case "isEmpty":
			return c.isEmpty();
		case "notEmpty":
			return !c.isEmpty();
		case "includes":
		case "excludes": {
			boolean found = false;
			for (Object o : c) {
				if (oclEquals(o, args.get(0))) {
					found = true;
					break;
				}
			}
			return name.equals("includes") ? found : !found;
		}
		case "count": {
			int n = 0;
			for (Object o : c) {
				if (oclEquals(o, args.get(0))) {
					n++;
				}
			}
			return BigDecimal.valueOf(n);
		}
		default:
			throw new OclException("Unsupported collection operation '->" + name + "()'");
		}
	}

	private static Object iterate(String name, Object source, List<String> vars, Node body, Map<String, Object> env) {
		if (source == INVALID) {
			return INVALID;
		}
		List<?> c = asCollection(source);
		switch (name) {
		case "forAll":
		case "exists": {
			boolean forAll = name.equals("forAll");
			boolean sawInvalid = false;
			for (List<Object> binding : bindings(c, vars.size())) {
				Object v = body.eval(bind(env, vars, binding));
				if (forAll && Boolean.FALSE.equals(v)) {
					return Boolean.FALSE;
				}
				if (!forAll && Boolean.TRUE.equals(v)) {
					return Boolean.TRUE;
				}
				if (!(v instanceof Boolean)) {
					sawInvalid = true;
				}
			}
			return sawInvalid ? INVALID : forAll;
		}
		case "isUnique": {
			requireOne(name, vars);
			List<Object> seen = new ArrayList<>();
			for (Object e : c) {
				Object v = body.eval(bind(env, vars, List.of(e)));
				if (v == INVALID) {
					return INVALID;
				}
				for (Object s : seen) {
					if (oclEquals(s, v)) {
						return Boolean.FALSE;
					}
				}
				seen.add(v);
			}
			return Boolean.TRUE;
		}
		case "select":
		case "reject": {
			requireOne(name, vars);
			List<Object> out = new ArrayList<>();
			for (Object e : c) {
				Object v = body.eval(bind(env, vars, List.of(e)));
				if (!(v instanceof Boolean b)) {
					return INVALID;
				}
				if (b == name.equals("select")) {
					out.add(e);
				}
			}
			return out;
		}
		case "collect": {
			requireOne(name, vars);
			List<Object> out = new ArrayList<>();
			for (Object e : c) {
				Object v = body.eval(bind(env, vars, List.of(e)));
				if (v == INVALID) {
					return INVALID;
				}
				if (v instanceof List<?> l) {
					out.addAll(l);
				} else {
					out.add(v);
				}
			}
			return out;
		}
		default:
			throw new OclException("Unsupported iterator '->" + name + "'");
		}
	}

	private static void requireOne(String name, List<String> vars) {
		if (vars.size() != 1) {
			throw new OclException("->" + name + " expects exactly one iterator variable");
		}
	}

	private static Map<String, Object> bind(Map<String, Object> env, List<String> vars, List<Object> values) {
		Map<String, Object> e = new HashMap<>(env);
		for (int i = 0; i < vars.size(); i++) {
			e.put(vars.get(i), values.get(i));
		}
		return e;
	}

	/** Cartesian product of the collection with itself, {@code arity} times. */
	private static List<List<Object>> bindings(List<?> c, int arity) {
		List<List<Object>> result = new ArrayList<>();
		result.add(new ArrayList<>());
		for (int k = 0; k < arity; k++) {
			List<List<Object>> next = new ArrayList<>();
			for (List<Object> prefix : result) {
				for (Object e : c) {
					List<Object> l = new ArrayList<>(prefix);
					l.add(e);
					next.add(l);
				}
			}
			result = next;
		}
		return result;
	}
}

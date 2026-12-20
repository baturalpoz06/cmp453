package edu.hacettepe.cmp453.group16.dsl.conversion;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.eclipse.xtext.common.services.DefaultTerminalConverters;
import org.eclipse.xtext.conversion.IValueConverter;
import org.eclipse.xtext.conversion.ValueConverter;
import org.eclipse.xtext.conversion.ValueConverterException;
import org.eclipse.xtext.nodemodel.INode;
import org.eclipse.xtext.util.Strings;

/**
 * Converts the textual notation into metamodel values. Conversions are exact; values that are
 * syntactically well-formed but semantically wrong (e.g. capacity 0, end time 25:00, 150 %) are
 * NOT corrected here - they are reported later by the OCL invariants.
 */
public class ClassroomDslValueConverters extends DefaultTerminalConverters {

	private static final Pattern PLAIN_IDENT = Pattern.compile("[A-Za-z0-9_]+(-[A-Za-z0-9_]+)*");
	private static final Pattern TIME = Pattern.compile("(\\d{1,2}):(\\d{2})");
	private static final Pattern DURATION = Pattern.compile("(-?\\d+)\\s*(min|minute|minutes|hour|hours)?");

	static String unquote(String text, INode node) {
		if (text.length() >= 2 && text.startsWith("\"") && text.endsWith("\"")) {
			try {
				return Strings.convertFromJavaString(text.substring(1, text.length() - 1), true);
			} catch (IllegalArgumentException e) {
				throw new ValueConverterException("Illegal escape in " + text, node, e);
			}
		}
		return text;
	}

	static String quoteIfNeeded(String value) {
		return PLAIN_IDENT.matcher(value).matches() ? value : "\"" + Strings.convertToJavaString(value, false) + "\"";
	}

	@ValueConverter(rule = "Ident")
	public IValueConverter<String> Ident() {
		return new IValueConverter<>() {
			@Override
			public String toValue(String string, INode node) {
				if (string == null) {
					return null;
				}
				return unquote(string.trim(), node);
			}

			@Override
			public String toString(String value) {
				return quoteIfNeeded(value);
			}
		};
	}

	/** {@code L1} or {@code ENG-102.L1}; quoted segments are unquoted. Result is a dotted name. */
	@ValueConverter(rule = "DeviceRef")
	public IValueConverter<String> DeviceRef() {
		return new IValueConverter<>() {
			@Override
			public String toValue(String string, INode node) {
				if (string == null) {
					return null;
				}
				List<String> parts = new ArrayList<>();
				StringBuilder cur = new StringBuilder();
				boolean inQuote = false;
				for (int i = 0; i < string.length(); i++) {
					char c = string.charAt(i);
					if (c == '"' && (i == 0 || string.charAt(i - 1) != '\\')) {
						inQuote = !inQuote;
					}
					if (c == '.' && !inQuote) {
						parts.add(cur.toString());
						cur.setLength(0);
					} else {
						cur.append(c);
					}
				}
				parts.add(cur.toString());
				StringBuilder out = new StringBuilder();
				for (String part : parts) {
					if (out.length() > 0) {
						out.append('.');
					}
					out.append(unquote(part.trim(), node));
				}
				return out.toString();
			}

			@Override
			public String toString(String value) {
				return value;
			}
		};
	}

	@ValueConverter(rule = "SignedInt")
	public IValueConverter<Integer> SignedInt() {
		return new IValueConverter<>() {
			@Override
			public Integer toValue(String string, INode node) {
				try {
					return Integer.valueOf(string.replace(" ", ""));
				} catch (NumberFormatException e) {
					throw new ValueConverterException("Integer out of range: " + string, node, e);
				}
			}

			@Override
			public String toString(Integer value) {
				return String.valueOf(value);
			}
		};
	}

	@ValueConverter(rule = "Decimal")
	public IValueConverter<Double> Decimal() {
		return new IValueConverter<>() {
			@Override
			public Double toValue(String string, INode node) {
				try {
					return new BigDecimal(string.replace(" ", "")).doubleValue();
				} catch (NumberFormatException e) {
					throw new ValueConverterException("Not a number: " + string, node, e);
				}
			}

			@Override
			public String toString(Double value) {
				return BigDecimal.valueOf(value).toPlainString();
			}
		};
	}

	/** {@code 90%} becomes 0.9; {@code 0.9} stays 0.9. */
	@ValueConverter(rule = "Fraction")
	public IValueConverter<Double> Fraction() {
		return new IValueConverter<>() {
			@Override
			public Double toValue(String string, INode node) {
				String s = string.replace(" ", "");
				try {
					if (s.endsWith("%")) {
						return new BigDecimal(s.substring(0, s.length() - 1)).movePointLeft(2).doubleValue();
					}
					return new BigDecimal(s).doubleValue();
				} catch (NumberFormatException e) {
					throw new ValueConverterException("Not a fraction: " + string, node, e);
				}
			}

			@Override
			public String toString(Double value) {
				return BigDecimal.valueOf(value).movePointRight(2).stripTrailingZeros().toPlainString() + "%";
			}
		};
	}

	/** {@code HH:MM} to minutes after midnight. Minutes must be 00-59. */
	@ValueConverter(rule = "Time")
	public IValueConverter<Integer> Time() {
		return new IValueConverter<>() {
			@Override
			public Integer toValue(String string, INode node) {
				Matcher m = TIME.matcher(string.replace(" ", ""));
				if (!m.matches()) {
					throw new ValueConverterException("Time must be written as HH:MM, found '" + string + "'", node, null);
				}
				int h = Integer.parseInt(m.group(1));
				int min = Integer.parseInt(m.group(2));
				if (min > 59) {
					throw new ValueConverterException("Minutes must be 00-59 in '" + string + "'", node, null);
				}
				return h * 60 + min;
			}

			@Override
			public String toString(Integer value) {
				return String.format("%02d:%02d", value / 60, value % 60);
			}
		};
	}

	/** {@code 10 min}, {@code 2 hours}, {@code 5} (minutes) to minutes. */
	@ValueConverter(rule = "Duration")
	public IValueConverter<Integer> Duration() {
		return new IValueConverter<>() {
			@Override
			public Integer toValue(String string, INode node) {
				Matcher m = DURATION.matcher(string.trim());
				if (!m.matches()) {
					throw new ValueConverterException("Duration expected (e.g. '10 min', '2 hours'), found '"
							+ string + "'", node, null);
				}
				try {
					int n = Integer.parseInt(m.group(1));
					String unit = m.group(2);
					return unit != null && unit.startsWith("hour") ? Math.multiplyExact(n, 60) : n;
				} catch (ArithmeticException | NumberFormatException e) {
					throw new ValueConverterException("Duration out of range: " + string, node, e);
				}
			}

			@Override
			public String toString(Integer value) {
				return value + " min";
			}
		};
	}
}

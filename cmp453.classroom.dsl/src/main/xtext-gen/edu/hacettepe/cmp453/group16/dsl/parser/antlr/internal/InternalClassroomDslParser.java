package edu.hacettepe.cmp453.group16.dsl.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import edu.hacettepe.cmp453.group16.dsl.services.ClassroomDslGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalClassroomDslParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_STRING", "RULE_ID", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'notification'", "'service'", "'classroom'", "'{'", "'capacity'", "'floor'", "'}'", "'projector'", "'initially'", "'light'", "'hvac'", "'mode'", "'sensor'", "'every'", "'course'", "'students'", "'schedule'", "'on'", "'from'", "'to'", "'rule'", "'in'", "'when'", "'then'", "'and'", "'for'", "'('", "')'", "'all'", "','", "'of'", "'turn'", "'off'", "'set'", "'notify'", "'simulate'", "'-'", "'.'", "'%'", "':'", "'min'", "'minute'", "'minutes'", "'hour'", "'hours'", "'heating'", "'cooling'", "'automatic'", "'occupancy'", "'temperature'", "'illuminance'", "'Monday'", "'Tuesday'", "'Wednesday'", "'Thursday'", "'Friday'", "'Saturday'", "'Sunday'", "'='", "'>'", "'<'"
    };
    public static final int T__50=50;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__59=59;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__55=55;
    public static final int T__12=12;
    public static final int T__56=56;
    public static final int T__13=13;
    public static final int T__57=57;
    public static final int T__14=14;
    public static final int T__58=58;
    public static final int T__51=51;
    public static final int T__52=52;
    public static final int T__53=53;
    public static final int T__54=54;
    public static final int T__60=60;
    public static final int T__61=61;
    public static final int RULE_ID=5;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=6;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int T__66=66;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__67=67;
    public static final int T__24=24;
    public static final int T__68=68;
    public static final int T__25=25;
    public static final int T__69=69;
    public static final int T__62=62;
    public static final int T__63=63;
    public static final int T__20=20;
    public static final int T__64=64;
    public static final int T__21=21;
    public static final int T__65=65;
    public static final int T__70=70;
    public static final int T__71=71;
    public static final int RULE_STRING=4;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int T__33=33;
    public static final int T__34=34;
    public static final int T__35=35;
    public static final int T__36=36;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__48=48;
    public static final int T__49=49;
    public static final int T__44=44;
    public static final int T__45=45;
    public static final int T__46=46;
    public static final int T__47=47;
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__42=42;
    public static final int T__43=43;

    // delegates
    // delegators


        public InternalClassroomDslParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalClassroomDslParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalClassroomDslParser.tokenNames; }
    public String getGrammarFileName() { return "InternalClassroomDsl.g"; }



     	private ClassroomDslGrammarAccess grammarAccess;

        public InternalClassroomDslParser(TokenStream input, ClassroomDslGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "ClassroomModel";
       	}

       	@Override
       	protected ClassroomDslGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleClassroomModel"
    // InternalClassroomDsl.g:65:1: entryRuleClassroomModel returns [EObject current=null] : iv_ruleClassroomModel= ruleClassroomModel EOF ;
    public final EObject entryRuleClassroomModel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleClassroomModel = null;


        try {
            // InternalClassroomDsl.g:65:55: (iv_ruleClassroomModel= ruleClassroomModel EOF )
            // InternalClassroomDsl.g:66:2: iv_ruleClassroomModel= ruleClassroomModel EOF
            {
             newCompositeNode(grammarAccess.getClassroomModelRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleClassroomModel=ruleClassroomModel();

            state._fsp--;

             current =iv_ruleClassroomModel; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleClassroomModel"


    // $ANTLR start "ruleClassroomModel"
    // InternalClassroomDsl.g:72:1: ruleClassroomModel returns [EObject current=null] : ( () ( (lv_notificationService_1_0= ruleNotificationService ) )? ( ( (lv_classrooms_2_0= ruleClassroom ) ) | ( (lv_courses_3_0= ruleCourse ) ) | ( (lv_rules_4_0= ruleAutomationRule ) ) | ( (lv_simulations_5_0= ruleSimulation ) ) )* ) ;
    public final EObject ruleClassroomModel() throws RecognitionException {
        EObject current = null;

        EObject lv_notificationService_1_0 = null;

        EObject lv_classrooms_2_0 = null;

        EObject lv_courses_3_0 = null;

        EObject lv_rules_4_0 = null;

        EObject lv_simulations_5_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:78:2: ( ( () ( (lv_notificationService_1_0= ruleNotificationService ) )? ( ( (lv_classrooms_2_0= ruleClassroom ) ) | ( (lv_courses_3_0= ruleCourse ) ) | ( (lv_rules_4_0= ruleAutomationRule ) ) | ( (lv_simulations_5_0= ruleSimulation ) ) )* ) )
            // InternalClassroomDsl.g:79:2: ( () ( (lv_notificationService_1_0= ruleNotificationService ) )? ( ( (lv_classrooms_2_0= ruleClassroom ) ) | ( (lv_courses_3_0= ruleCourse ) ) | ( (lv_rules_4_0= ruleAutomationRule ) ) | ( (lv_simulations_5_0= ruleSimulation ) ) )* )
            {
            // InternalClassroomDsl.g:79:2: ( () ( (lv_notificationService_1_0= ruleNotificationService ) )? ( ( (lv_classrooms_2_0= ruleClassroom ) ) | ( (lv_courses_3_0= ruleCourse ) ) | ( (lv_rules_4_0= ruleAutomationRule ) ) | ( (lv_simulations_5_0= ruleSimulation ) ) )* )
            // InternalClassroomDsl.g:80:3: () ( (lv_notificationService_1_0= ruleNotificationService ) )? ( ( (lv_classrooms_2_0= ruleClassroom ) ) | ( (lv_courses_3_0= ruleCourse ) ) | ( (lv_rules_4_0= ruleAutomationRule ) ) | ( (lv_simulations_5_0= ruleSimulation ) ) )*
            {
            // InternalClassroomDsl.g:80:3: ()
            // InternalClassroomDsl.g:81:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getClassroomModelAccess().getClassroomModelAction_0(),
            					current);
            			

            }

            // InternalClassroomDsl.g:87:3: ( (lv_notificationService_1_0= ruleNotificationService ) )?
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0==11) ) {
                alt1=1;
            }
            switch (alt1) {
                case 1 :
                    // InternalClassroomDsl.g:88:4: (lv_notificationService_1_0= ruleNotificationService )
                    {
                    // InternalClassroomDsl.g:88:4: (lv_notificationService_1_0= ruleNotificationService )
                    // InternalClassroomDsl.g:89:5: lv_notificationService_1_0= ruleNotificationService
                    {

                    					newCompositeNode(grammarAccess.getClassroomModelAccess().getNotificationServiceNotificationServiceParserRuleCall_1_0());
                    				
                    pushFollow(FOLLOW_3);
                    lv_notificationService_1_0=ruleNotificationService();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getClassroomModelRule());
                    					}
                    					set(
                    						current,
                    						"notificationService",
                    						lv_notificationService_1_0,
                    						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.NotificationService");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            // InternalClassroomDsl.g:106:3: ( ( (lv_classrooms_2_0= ruleClassroom ) ) | ( (lv_courses_3_0= ruleCourse ) ) | ( (lv_rules_4_0= ruleAutomationRule ) ) | ( (lv_simulations_5_0= ruleSimulation ) ) )*
            loop2:
            do {
                int alt2=5;
                switch ( input.LA(1) ) {
                case 13:
                    {
                    alt2=1;
                    }
                    break;
                case 25:
                    {
                    alt2=2;
                    }
                    break;
                case 31:
                    {
                    alt2=3;
                    }
                    break;
                case 46:
                    {
                    alt2=4;
                    }
                    break;

                }

                switch (alt2) {
            	case 1 :
            	    // InternalClassroomDsl.g:107:4: ( (lv_classrooms_2_0= ruleClassroom ) )
            	    {
            	    // InternalClassroomDsl.g:107:4: ( (lv_classrooms_2_0= ruleClassroom ) )
            	    // InternalClassroomDsl.g:108:5: (lv_classrooms_2_0= ruleClassroom )
            	    {
            	    // InternalClassroomDsl.g:108:5: (lv_classrooms_2_0= ruleClassroom )
            	    // InternalClassroomDsl.g:109:6: lv_classrooms_2_0= ruleClassroom
            	    {

            	    						newCompositeNode(grammarAccess.getClassroomModelAccess().getClassroomsClassroomParserRuleCall_2_0_0());
            	    					
            	    pushFollow(FOLLOW_3);
            	    lv_classrooms_2_0=ruleClassroom();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getClassroomModelRule());
            	    						}
            	    						add(
            	    							current,
            	    							"classrooms",
            	    							lv_classrooms_2_0,
            	    							"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Classroom");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalClassroomDsl.g:127:4: ( (lv_courses_3_0= ruleCourse ) )
            	    {
            	    // InternalClassroomDsl.g:127:4: ( (lv_courses_3_0= ruleCourse ) )
            	    // InternalClassroomDsl.g:128:5: (lv_courses_3_0= ruleCourse )
            	    {
            	    // InternalClassroomDsl.g:128:5: (lv_courses_3_0= ruleCourse )
            	    // InternalClassroomDsl.g:129:6: lv_courses_3_0= ruleCourse
            	    {

            	    						newCompositeNode(grammarAccess.getClassroomModelAccess().getCoursesCourseParserRuleCall_2_1_0());
            	    					
            	    pushFollow(FOLLOW_3);
            	    lv_courses_3_0=ruleCourse();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getClassroomModelRule());
            	    						}
            	    						add(
            	    							current,
            	    							"courses",
            	    							lv_courses_3_0,
            	    							"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Course");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 3 :
            	    // InternalClassroomDsl.g:147:4: ( (lv_rules_4_0= ruleAutomationRule ) )
            	    {
            	    // InternalClassroomDsl.g:147:4: ( (lv_rules_4_0= ruleAutomationRule ) )
            	    // InternalClassroomDsl.g:148:5: (lv_rules_4_0= ruleAutomationRule )
            	    {
            	    // InternalClassroomDsl.g:148:5: (lv_rules_4_0= ruleAutomationRule )
            	    // InternalClassroomDsl.g:149:6: lv_rules_4_0= ruleAutomationRule
            	    {

            	    						newCompositeNode(grammarAccess.getClassroomModelAccess().getRulesAutomationRuleParserRuleCall_2_2_0());
            	    					
            	    pushFollow(FOLLOW_3);
            	    lv_rules_4_0=ruleAutomationRule();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getClassroomModelRule());
            	    						}
            	    						add(
            	    							current,
            	    							"rules",
            	    							lv_rules_4_0,
            	    							"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.AutomationRule");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 4 :
            	    // InternalClassroomDsl.g:167:4: ( (lv_simulations_5_0= ruleSimulation ) )
            	    {
            	    // InternalClassroomDsl.g:167:4: ( (lv_simulations_5_0= ruleSimulation ) )
            	    // InternalClassroomDsl.g:168:5: (lv_simulations_5_0= ruleSimulation )
            	    {
            	    // InternalClassroomDsl.g:168:5: (lv_simulations_5_0= ruleSimulation )
            	    // InternalClassroomDsl.g:169:6: lv_simulations_5_0= ruleSimulation
            	    {

            	    						newCompositeNode(grammarAccess.getClassroomModelAccess().getSimulationsSimulationParserRuleCall_2_3_0());
            	    					
            	    pushFollow(FOLLOW_3);
            	    lv_simulations_5_0=ruleSimulation();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getClassroomModelRule());
            	    						}
            	    						add(
            	    							current,
            	    							"simulations",
            	    							lv_simulations_5_0,
            	    							"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Simulation");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleClassroomModel"


    // $ANTLR start "entryRuleNotificationService"
    // InternalClassroomDsl.g:191:1: entryRuleNotificationService returns [EObject current=null] : iv_ruleNotificationService= ruleNotificationService EOF ;
    public final EObject entryRuleNotificationService() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleNotificationService = null;


        try {
            // InternalClassroomDsl.g:191:60: (iv_ruleNotificationService= ruleNotificationService EOF )
            // InternalClassroomDsl.g:192:2: iv_ruleNotificationService= ruleNotificationService EOF
            {
             newCompositeNode(grammarAccess.getNotificationServiceRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleNotificationService=ruleNotificationService();

            state._fsp--;

             current =iv_ruleNotificationService; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleNotificationService"


    // $ANTLR start "ruleNotificationService"
    // InternalClassroomDsl.g:198:1: ruleNotificationService returns [EObject current=null] : ( () otherlv_1= 'notification' otherlv_2= 'service' ) ;
    public final EObject ruleNotificationService() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_2=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:204:2: ( ( () otherlv_1= 'notification' otherlv_2= 'service' ) )
            // InternalClassroomDsl.g:205:2: ( () otherlv_1= 'notification' otherlv_2= 'service' )
            {
            // InternalClassroomDsl.g:205:2: ( () otherlv_1= 'notification' otherlv_2= 'service' )
            // InternalClassroomDsl.g:206:3: () otherlv_1= 'notification' otherlv_2= 'service'
            {
            // InternalClassroomDsl.g:206:3: ()
            // InternalClassroomDsl.g:207:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getNotificationServiceAccess().getNotificationServiceAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,11,FOLLOW_4); 

            			newLeafNode(otherlv_1, grammarAccess.getNotificationServiceAccess().getNotificationKeyword_1());
            		
            otherlv_2=(Token)match(input,12,FOLLOW_2); 

            			newLeafNode(otherlv_2, grammarAccess.getNotificationServiceAccess().getServiceKeyword_2());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleNotificationService"


    // $ANTLR start "entryRuleClassroom"
    // InternalClassroomDsl.g:225:1: entryRuleClassroom returns [EObject current=null] : iv_ruleClassroom= ruleClassroom EOF ;
    public final EObject entryRuleClassroom() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleClassroom = null;


        try {
            // InternalClassroomDsl.g:225:50: (iv_ruleClassroom= ruleClassroom EOF )
            // InternalClassroomDsl.g:226:2: iv_ruleClassroom= ruleClassroom EOF
            {
             newCompositeNode(grammarAccess.getClassroomRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleClassroom=ruleClassroom();

            state._fsp--;

             current =iv_ruleClassroom; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleClassroom"


    // $ANTLR start "ruleClassroom"
    // InternalClassroomDsl.g:232:1: ruleClassroom returns [EObject current=null] : (otherlv_0= 'classroom' ( (lv_identifier_1_0= ruleIdent ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= '{' otherlv_4= 'capacity' ( (lv_capacity_5_0= ruleSignedInt ) ) otherlv_6= 'floor' ( (lv_floor_7_0= ruleSignedInt ) ) ( ( (lv_equipment_8_0= ruleEquipment ) ) | ( (lv_sensors_9_0= ruleSensor ) ) | ( (lv_schedule_10_0= ruleScheduleEntry ) ) )* otherlv_11= '}' ) ;
    public final EObject ruleClassroom() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_2_0=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        Token otherlv_11=null;
        AntlrDatatypeRuleToken lv_identifier_1_0 = null;

        AntlrDatatypeRuleToken lv_capacity_5_0 = null;

        AntlrDatatypeRuleToken lv_floor_7_0 = null;

        EObject lv_equipment_8_0 = null;

        EObject lv_sensors_9_0 = null;

        EObject lv_schedule_10_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:238:2: ( (otherlv_0= 'classroom' ( (lv_identifier_1_0= ruleIdent ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= '{' otherlv_4= 'capacity' ( (lv_capacity_5_0= ruleSignedInt ) ) otherlv_6= 'floor' ( (lv_floor_7_0= ruleSignedInt ) ) ( ( (lv_equipment_8_0= ruleEquipment ) ) | ( (lv_sensors_9_0= ruleSensor ) ) | ( (lv_schedule_10_0= ruleScheduleEntry ) ) )* otherlv_11= '}' ) )
            // InternalClassroomDsl.g:239:2: (otherlv_0= 'classroom' ( (lv_identifier_1_0= ruleIdent ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= '{' otherlv_4= 'capacity' ( (lv_capacity_5_0= ruleSignedInt ) ) otherlv_6= 'floor' ( (lv_floor_7_0= ruleSignedInt ) ) ( ( (lv_equipment_8_0= ruleEquipment ) ) | ( (lv_sensors_9_0= ruleSensor ) ) | ( (lv_schedule_10_0= ruleScheduleEntry ) ) )* otherlv_11= '}' )
            {
            // InternalClassroomDsl.g:239:2: (otherlv_0= 'classroom' ( (lv_identifier_1_0= ruleIdent ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= '{' otherlv_4= 'capacity' ( (lv_capacity_5_0= ruleSignedInt ) ) otherlv_6= 'floor' ( (lv_floor_7_0= ruleSignedInt ) ) ( ( (lv_equipment_8_0= ruleEquipment ) ) | ( (lv_sensors_9_0= ruleSensor ) ) | ( (lv_schedule_10_0= ruleScheduleEntry ) ) )* otherlv_11= '}' )
            // InternalClassroomDsl.g:240:3: otherlv_0= 'classroom' ( (lv_identifier_1_0= ruleIdent ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= '{' otherlv_4= 'capacity' ( (lv_capacity_5_0= ruleSignedInt ) ) otherlv_6= 'floor' ( (lv_floor_7_0= ruleSignedInt ) ) ( ( (lv_equipment_8_0= ruleEquipment ) ) | ( (lv_sensors_9_0= ruleSensor ) ) | ( (lv_schedule_10_0= ruleScheduleEntry ) ) )* otherlv_11= '}'
            {
            otherlv_0=(Token)match(input,13,FOLLOW_5); 

            			newLeafNode(otherlv_0, grammarAccess.getClassroomAccess().getClassroomKeyword_0());
            		
            // InternalClassroomDsl.g:244:3: ( (lv_identifier_1_0= ruleIdent ) )
            // InternalClassroomDsl.g:245:4: (lv_identifier_1_0= ruleIdent )
            {
            // InternalClassroomDsl.g:245:4: (lv_identifier_1_0= ruleIdent )
            // InternalClassroomDsl.g:246:5: lv_identifier_1_0= ruleIdent
            {

            					newCompositeNode(grammarAccess.getClassroomAccess().getIdentifierIdentParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_6);
            lv_identifier_1_0=ruleIdent();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getClassroomRule());
            					}
            					set(
            						current,
            						"identifier",
            						lv_identifier_1_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Ident");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:263:3: ( (lv_name_2_0= RULE_STRING ) )
            // InternalClassroomDsl.g:264:4: (lv_name_2_0= RULE_STRING )
            {
            // InternalClassroomDsl.g:264:4: (lv_name_2_0= RULE_STRING )
            // InternalClassroomDsl.g:265:5: lv_name_2_0= RULE_STRING
            {
            lv_name_2_0=(Token)match(input,RULE_STRING,FOLLOW_7); 

            					newLeafNode(lv_name_2_0, grammarAccess.getClassroomAccess().getNameSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getClassroomRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_3=(Token)match(input,14,FOLLOW_8); 

            			newLeafNode(otherlv_3, grammarAccess.getClassroomAccess().getLeftCurlyBracketKeyword_3());
            		
            otherlv_4=(Token)match(input,15,FOLLOW_9); 

            			newLeafNode(otherlv_4, grammarAccess.getClassroomAccess().getCapacityKeyword_4());
            		
            // InternalClassroomDsl.g:289:3: ( (lv_capacity_5_0= ruleSignedInt ) )
            // InternalClassroomDsl.g:290:4: (lv_capacity_5_0= ruleSignedInt )
            {
            // InternalClassroomDsl.g:290:4: (lv_capacity_5_0= ruleSignedInt )
            // InternalClassroomDsl.g:291:5: lv_capacity_5_0= ruleSignedInt
            {

            					newCompositeNode(grammarAccess.getClassroomAccess().getCapacitySignedIntParserRuleCall_5_0());
            				
            pushFollow(FOLLOW_10);
            lv_capacity_5_0=ruleSignedInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getClassroomRule());
            					}
            					set(
            						current,
            						"capacity",
            						lv_capacity_5_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.SignedInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_6=(Token)match(input,16,FOLLOW_9); 

            			newLeafNode(otherlv_6, grammarAccess.getClassroomAccess().getFloorKeyword_6());
            		
            // InternalClassroomDsl.g:312:3: ( (lv_floor_7_0= ruleSignedInt ) )
            // InternalClassroomDsl.g:313:4: (lv_floor_7_0= ruleSignedInt )
            {
            // InternalClassroomDsl.g:313:4: (lv_floor_7_0= ruleSignedInt )
            // InternalClassroomDsl.g:314:5: lv_floor_7_0= ruleSignedInt
            {

            					newCompositeNode(grammarAccess.getClassroomAccess().getFloorSignedIntParserRuleCall_7_0());
            				
            pushFollow(FOLLOW_11);
            lv_floor_7_0=ruleSignedInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getClassroomRule());
            					}
            					set(
            						current,
            						"floor",
            						lv_floor_7_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.SignedInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:331:3: ( ( (lv_equipment_8_0= ruleEquipment ) ) | ( (lv_sensors_9_0= ruleSensor ) ) | ( (lv_schedule_10_0= ruleScheduleEntry ) ) )*
            loop3:
            do {
                int alt3=4;
                switch ( input.LA(1) ) {
                case 18:
                case 20:
                case 21:
                    {
                    alt3=1;
                    }
                    break;
                case 59:
                case 60:
                case 61:
                    {
                    alt3=2;
                    }
                    break;
                case 27:
                    {
                    alt3=3;
                    }
                    break;

                }

                switch (alt3) {
            	case 1 :
            	    // InternalClassroomDsl.g:332:4: ( (lv_equipment_8_0= ruleEquipment ) )
            	    {
            	    // InternalClassroomDsl.g:332:4: ( (lv_equipment_8_0= ruleEquipment ) )
            	    // InternalClassroomDsl.g:333:5: (lv_equipment_8_0= ruleEquipment )
            	    {
            	    // InternalClassroomDsl.g:333:5: (lv_equipment_8_0= ruleEquipment )
            	    // InternalClassroomDsl.g:334:6: lv_equipment_8_0= ruleEquipment
            	    {

            	    						newCompositeNode(grammarAccess.getClassroomAccess().getEquipmentEquipmentParserRuleCall_8_0_0());
            	    					
            	    pushFollow(FOLLOW_11);
            	    lv_equipment_8_0=ruleEquipment();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getClassroomRule());
            	    						}
            	    						add(
            	    							current,
            	    							"equipment",
            	    							lv_equipment_8_0,
            	    							"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Equipment");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalClassroomDsl.g:352:4: ( (lv_sensors_9_0= ruleSensor ) )
            	    {
            	    // InternalClassroomDsl.g:352:4: ( (lv_sensors_9_0= ruleSensor ) )
            	    // InternalClassroomDsl.g:353:5: (lv_sensors_9_0= ruleSensor )
            	    {
            	    // InternalClassroomDsl.g:353:5: (lv_sensors_9_0= ruleSensor )
            	    // InternalClassroomDsl.g:354:6: lv_sensors_9_0= ruleSensor
            	    {

            	    						newCompositeNode(grammarAccess.getClassroomAccess().getSensorsSensorParserRuleCall_8_1_0());
            	    					
            	    pushFollow(FOLLOW_11);
            	    lv_sensors_9_0=ruleSensor();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getClassroomRule());
            	    						}
            	    						add(
            	    							current,
            	    							"sensors",
            	    							lv_sensors_9_0,
            	    							"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Sensor");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 3 :
            	    // InternalClassroomDsl.g:372:4: ( (lv_schedule_10_0= ruleScheduleEntry ) )
            	    {
            	    // InternalClassroomDsl.g:372:4: ( (lv_schedule_10_0= ruleScheduleEntry ) )
            	    // InternalClassroomDsl.g:373:5: (lv_schedule_10_0= ruleScheduleEntry )
            	    {
            	    // InternalClassroomDsl.g:373:5: (lv_schedule_10_0= ruleScheduleEntry )
            	    // InternalClassroomDsl.g:374:6: lv_schedule_10_0= ruleScheduleEntry
            	    {

            	    						newCompositeNode(grammarAccess.getClassroomAccess().getScheduleScheduleEntryParserRuleCall_8_2_0());
            	    					
            	    pushFollow(FOLLOW_11);
            	    lv_schedule_10_0=ruleScheduleEntry();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getClassroomRule());
            	    						}
            	    						add(
            	    							current,
            	    							"schedule",
            	    							lv_schedule_10_0,
            	    							"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.ScheduleEntry");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);

            otherlv_11=(Token)match(input,17,FOLLOW_2); 

            			newLeafNode(otherlv_11, grammarAccess.getClassroomAccess().getRightCurlyBracketKeyword_9());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleClassroom"


    // $ANTLR start "entryRuleEquipment"
    // InternalClassroomDsl.g:400:1: entryRuleEquipment returns [EObject current=null] : iv_ruleEquipment= ruleEquipment EOF ;
    public final EObject entryRuleEquipment() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEquipment = null;


        try {
            // InternalClassroomDsl.g:400:50: (iv_ruleEquipment= ruleEquipment EOF )
            // InternalClassroomDsl.g:401:2: iv_ruleEquipment= ruleEquipment EOF
            {
             newCompositeNode(grammarAccess.getEquipmentRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEquipment=ruleEquipment();

            state._fsp--;

             current =iv_ruleEquipment; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEquipment"


    // $ANTLR start "ruleEquipment"
    // InternalClassroomDsl.g:407:1: ruleEquipment returns [EObject current=null] : (this_Projector_0= ruleProjector | this_Light_1= ruleLight | this_Hvac_2= ruleHvac ) ;
    public final EObject ruleEquipment() throws RecognitionException {
        EObject current = null;

        EObject this_Projector_0 = null;

        EObject this_Light_1 = null;

        EObject this_Hvac_2 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:413:2: ( (this_Projector_0= ruleProjector | this_Light_1= ruleLight | this_Hvac_2= ruleHvac ) )
            // InternalClassroomDsl.g:414:2: (this_Projector_0= ruleProjector | this_Light_1= ruleLight | this_Hvac_2= ruleHvac )
            {
            // InternalClassroomDsl.g:414:2: (this_Projector_0= ruleProjector | this_Light_1= ruleLight | this_Hvac_2= ruleHvac )
            int alt4=3;
            switch ( input.LA(1) ) {
            case 18:
                {
                alt4=1;
                }
                break;
            case 20:
                {
                alt4=2;
                }
                break;
            case 21:
                {
                alt4=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 4, 0, input);

                throw nvae;
            }

            switch (alt4) {
                case 1 :
                    // InternalClassroomDsl.g:415:3: this_Projector_0= ruleProjector
                    {

                    			newCompositeNode(grammarAccess.getEquipmentAccess().getProjectorParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_Projector_0=ruleProjector();

                    state._fsp--;


                    			current = this_Projector_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:424:3: this_Light_1= ruleLight
                    {

                    			newCompositeNode(grammarAccess.getEquipmentAccess().getLightParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_Light_1=ruleLight();

                    state._fsp--;


                    			current = this_Light_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:433:3: this_Hvac_2= ruleHvac
                    {

                    			newCompositeNode(grammarAccess.getEquipmentAccess().getHvacParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_Hvac_2=ruleHvac();

                    state._fsp--;


                    			current = this_Hvac_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEquipment"


    // $ANTLR start "entryRuleProjector"
    // InternalClassroomDsl.g:445:1: entryRuleProjector returns [EObject current=null] : iv_ruleProjector= ruleProjector EOF ;
    public final EObject entryRuleProjector() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleProjector = null;


        try {
            // InternalClassroomDsl.g:445:50: (iv_ruleProjector= ruleProjector EOF )
            // InternalClassroomDsl.g:446:2: iv_ruleProjector= ruleProjector EOF
            {
             newCompositeNode(grammarAccess.getProjectorRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleProjector=ruleProjector();

            state._fsp--;

             current =iv_ruleProjector; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleProjector"


    // $ANTLR start "ruleProjector"
    // InternalClassroomDsl.g:452:1: ruleProjector returns [EObject current=null] : (otherlv_0= 'projector' ( (lv_identifier_1_0= ruleIdent ) ) (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )? ) ;
    public final EObject ruleProjector() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        AntlrDatatypeRuleToken lv_identifier_1_0 = null;

        Enumerator lv_initialState_3_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:458:2: ( (otherlv_0= 'projector' ( (lv_identifier_1_0= ruleIdent ) ) (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )? ) )
            // InternalClassroomDsl.g:459:2: (otherlv_0= 'projector' ( (lv_identifier_1_0= ruleIdent ) ) (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )? )
            {
            // InternalClassroomDsl.g:459:2: (otherlv_0= 'projector' ( (lv_identifier_1_0= ruleIdent ) ) (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )? )
            // InternalClassroomDsl.g:460:3: otherlv_0= 'projector' ( (lv_identifier_1_0= ruleIdent ) ) (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )?
            {
            otherlv_0=(Token)match(input,18,FOLLOW_5); 

            			newLeafNode(otherlv_0, grammarAccess.getProjectorAccess().getProjectorKeyword_0());
            		
            // InternalClassroomDsl.g:464:3: ( (lv_identifier_1_0= ruleIdent ) )
            // InternalClassroomDsl.g:465:4: (lv_identifier_1_0= ruleIdent )
            {
            // InternalClassroomDsl.g:465:4: (lv_identifier_1_0= ruleIdent )
            // InternalClassroomDsl.g:466:5: lv_identifier_1_0= ruleIdent
            {

            					newCompositeNode(grammarAccess.getProjectorAccess().getIdentifierIdentParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_12);
            lv_identifier_1_0=ruleIdent();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getProjectorRule());
            					}
            					set(
            						current,
            						"identifier",
            						lv_identifier_1_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Ident");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:483:3: (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==19) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalClassroomDsl.g:484:4: otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) )
                    {
                    otherlv_2=(Token)match(input,19,FOLLOW_13); 

                    				newLeafNode(otherlv_2, grammarAccess.getProjectorAccess().getInitiallyKeyword_2_0());
                    			
                    // InternalClassroomDsl.g:488:4: ( (lv_initialState_3_0= ruleEquipmentState ) )
                    // InternalClassroomDsl.g:489:5: (lv_initialState_3_0= ruleEquipmentState )
                    {
                    // InternalClassroomDsl.g:489:5: (lv_initialState_3_0= ruleEquipmentState )
                    // InternalClassroomDsl.g:490:6: lv_initialState_3_0= ruleEquipmentState
                    {

                    						newCompositeNode(grammarAccess.getProjectorAccess().getInitialStateEquipmentStateEnumRuleCall_2_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_initialState_3_0=ruleEquipmentState();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getProjectorRule());
                    						}
                    						set(
                    							current,
                    							"initialState",
                    							lv_initialState_3_0,
                    							"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.EquipmentState");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleProjector"


    // $ANTLR start "entryRuleLight"
    // InternalClassroomDsl.g:512:1: entryRuleLight returns [EObject current=null] : iv_ruleLight= ruleLight EOF ;
    public final EObject entryRuleLight() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLight = null;


        try {
            // InternalClassroomDsl.g:512:46: (iv_ruleLight= ruleLight EOF )
            // InternalClassroomDsl.g:513:2: iv_ruleLight= ruleLight EOF
            {
             newCompositeNode(grammarAccess.getLightRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLight=ruleLight();

            state._fsp--;

             current =iv_ruleLight; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLight"


    // $ANTLR start "ruleLight"
    // InternalClassroomDsl.g:519:1: ruleLight returns [EObject current=null] : (otherlv_0= 'light' ( (lv_identifier_1_0= ruleIdent ) ) (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )? ) ;
    public final EObject ruleLight() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        AntlrDatatypeRuleToken lv_identifier_1_0 = null;

        Enumerator lv_initialState_3_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:525:2: ( (otherlv_0= 'light' ( (lv_identifier_1_0= ruleIdent ) ) (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )? ) )
            // InternalClassroomDsl.g:526:2: (otherlv_0= 'light' ( (lv_identifier_1_0= ruleIdent ) ) (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )? )
            {
            // InternalClassroomDsl.g:526:2: (otherlv_0= 'light' ( (lv_identifier_1_0= ruleIdent ) ) (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )? )
            // InternalClassroomDsl.g:527:3: otherlv_0= 'light' ( (lv_identifier_1_0= ruleIdent ) ) (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )?
            {
            otherlv_0=(Token)match(input,20,FOLLOW_5); 

            			newLeafNode(otherlv_0, grammarAccess.getLightAccess().getLightKeyword_0());
            		
            // InternalClassroomDsl.g:531:3: ( (lv_identifier_1_0= ruleIdent ) )
            // InternalClassroomDsl.g:532:4: (lv_identifier_1_0= ruleIdent )
            {
            // InternalClassroomDsl.g:532:4: (lv_identifier_1_0= ruleIdent )
            // InternalClassroomDsl.g:533:5: lv_identifier_1_0= ruleIdent
            {

            					newCompositeNode(grammarAccess.getLightAccess().getIdentifierIdentParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_12);
            lv_identifier_1_0=ruleIdent();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getLightRule());
            					}
            					set(
            						current,
            						"identifier",
            						lv_identifier_1_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Ident");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:550:3: (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==19) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // InternalClassroomDsl.g:551:4: otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) )
                    {
                    otherlv_2=(Token)match(input,19,FOLLOW_13); 

                    				newLeafNode(otherlv_2, grammarAccess.getLightAccess().getInitiallyKeyword_2_0());
                    			
                    // InternalClassroomDsl.g:555:4: ( (lv_initialState_3_0= ruleEquipmentState ) )
                    // InternalClassroomDsl.g:556:5: (lv_initialState_3_0= ruleEquipmentState )
                    {
                    // InternalClassroomDsl.g:556:5: (lv_initialState_3_0= ruleEquipmentState )
                    // InternalClassroomDsl.g:557:6: lv_initialState_3_0= ruleEquipmentState
                    {

                    						newCompositeNode(grammarAccess.getLightAccess().getInitialStateEquipmentStateEnumRuleCall_2_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_initialState_3_0=ruleEquipmentState();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getLightRule());
                    						}
                    						set(
                    							current,
                    							"initialState",
                    							lv_initialState_3_0,
                    							"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.EquipmentState");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLight"


    // $ANTLR start "entryRuleHvac"
    // InternalClassroomDsl.g:579:1: entryRuleHvac returns [EObject current=null] : iv_ruleHvac= ruleHvac EOF ;
    public final EObject entryRuleHvac() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleHvac = null;


        try {
            // InternalClassroomDsl.g:579:45: (iv_ruleHvac= ruleHvac EOF )
            // InternalClassroomDsl.g:580:2: iv_ruleHvac= ruleHvac EOF
            {
             newCompositeNode(grammarAccess.getHvacRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleHvac=ruleHvac();

            state._fsp--;

             current =iv_ruleHvac; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleHvac"


    // $ANTLR start "ruleHvac"
    // InternalClassroomDsl.g:586:1: ruleHvac returns [EObject current=null] : (otherlv_0= 'hvac' ( (lv_identifier_1_0= ruleIdent ) ) (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )? (otherlv_4= 'mode' ( (lv_initialMode_5_0= ruleHvacMode ) ) )? ) ;
    public final EObject ruleHvac() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        AntlrDatatypeRuleToken lv_identifier_1_0 = null;

        Enumerator lv_initialState_3_0 = null;

        Enumerator lv_initialMode_5_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:592:2: ( (otherlv_0= 'hvac' ( (lv_identifier_1_0= ruleIdent ) ) (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )? (otherlv_4= 'mode' ( (lv_initialMode_5_0= ruleHvacMode ) ) )? ) )
            // InternalClassroomDsl.g:593:2: (otherlv_0= 'hvac' ( (lv_identifier_1_0= ruleIdent ) ) (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )? (otherlv_4= 'mode' ( (lv_initialMode_5_0= ruleHvacMode ) ) )? )
            {
            // InternalClassroomDsl.g:593:2: (otherlv_0= 'hvac' ( (lv_identifier_1_0= ruleIdent ) ) (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )? (otherlv_4= 'mode' ( (lv_initialMode_5_0= ruleHvacMode ) ) )? )
            // InternalClassroomDsl.g:594:3: otherlv_0= 'hvac' ( (lv_identifier_1_0= ruleIdent ) ) (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )? (otherlv_4= 'mode' ( (lv_initialMode_5_0= ruleHvacMode ) ) )?
            {
            otherlv_0=(Token)match(input,21,FOLLOW_5); 

            			newLeafNode(otherlv_0, grammarAccess.getHvacAccess().getHvacKeyword_0());
            		
            // InternalClassroomDsl.g:598:3: ( (lv_identifier_1_0= ruleIdent ) )
            // InternalClassroomDsl.g:599:4: (lv_identifier_1_0= ruleIdent )
            {
            // InternalClassroomDsl.g:599:4: (lv_identifier_1_0= ruleIdent )
            // InternalClassroomDsl.g:600:5: lv_identifier_1_0= ruleIdent
            {

            					newCompositeNode(grammarAccess.getHvacAccess().getIdentifierIdentParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_14);
            lv_identifier_1_0=ruleIdent();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getHvacRule());
            					}
            					set(
            						current,
            						"identifier",
            						lv_identifier_1_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Ident");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:617:3: (otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) ) )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==19) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // InternalClassroomDsl.g:618:4: otherlv_2= 'initially' ( (lv_initialState_3_0= ruleEquipmentState ) )
                    {
                    otherlv_2=(Token)match(input,19,FOLLOW_13); 

                    				newLeafNode(otherlv_2, grammarAccess.getHvacAccess().getInitiallyKeyword_2_0());
                    			
                    // InternalClassroomDsl.g:622:4: ( (lv_initialState_3_0= ruleEquipmentState ) )
                    // InternalClassroomDsl.g:623:5: (lv_initialState_3_0= ruleEquipmentState )
                    {
                    // InternalClassroomDsl.g:623:5: (lv_initialState_3_0= ruleEquipmentState )
                    // InternalClassroomDsl.g:624:6: lv_initialState_3_0= ruleEquipmentState
                    {

                    						newCompositeNode(grammarAccess.getHvacAccess().getInitialStateEquipmentStateEnumRuleCall_2_1_0());
                    					
                    pushFollow(FOLLOW_15);
                    lv_initialState_3_0=ruleEquipmentState();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getHvacRule());
                    						}
                    						set(
                    							current,
                    							"initialState",
                    							lv_initialState_3_0,
                    							"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.EquipmentState");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalClassroomDsl.g:642:3: (otherlv_4= 'mode' ( (lv_initialMode_5_0= ruleHvacMode ) ) )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==22) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalClassroomDsl.g:643:4: otherlv_4= 'mode' ( (lv_initialMode_5_0= ruleHvacMode ) )
                    {
                    otherlv_4=(Token)match(input,22,FOLLOW_16); 

                    				newLeafNode(otherlv_4, grammarAccess.getHvacAccess().getModeKeyword_3_0());
                    			
                    // InternalClassroomDsl.g:647:4: ( (lv_initialMode_5_0= ruleHvacMode ) )
                    // InternalClassroomDsl.g:648:5: (lv_initialMode_5_0= ruleHvacMode )
                    {
                    // InternalClassroomDsl.g:648:5: (lv_initialMode_5_0= ruleHvacMode )
                    // InternalClassroomDsl.g:649:6: lv_initialMode_5_0= ruleHvacMode
                    {

                    						newCompositeNode(grammarAccess.getHvacAccess().getInitialModeHvacModeEnumRuleCall_3_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_initialMode_5_0=ruleHvacMode();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getHvacRule());
                    						}
                    						set(
                    							current,
                    							"initialMode",
                    							lv_initialMode_5_0,
                    							"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.HvacMode");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleHvac"


    // $ANTLR start "entryRuleSensor"
    // InternalClassroomDsl.g:671:1: entryRuleSensor returns [EObject current=null] : iv_ruleSensor= ruleSensor EOF ;
    public final EObject entryRuleSensor() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSensor = null;


        try {
            // InternalClassroomDsl.g:671:47: (iv_ruleSensor= ruleSensor EOF )
            // InternalClassroomDsl.g:672:2: iv_ruleSensor= ruleSensor EOF
            {
             newCompositeNode(grammarAccess.getSensorRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSensor=ruleSensor();

            state._fsp--;

             current =iv_ruleSensor; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSensor"


    // $ANTLR start "ruleSensor"
    // InternalClassroomDsl.g:678:1: ruleSensor returns [EObject current=null] : ( ( (lv_kind_0_0= ruleSensorType ) ) otherlv_1= 'sensor' ( (lv_identifier_2_0= ruleIdent ) ) otherlv_3= 'every' ( (lv_measurementIntervalMinutes_4_0= ruleDuration ) ) ) ;
    public final EObject ruleSensor() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_3=null;
        Enumerator lv_kind_0_0 = null;

        AntlrDatatypeRuleToken lv_identifier_2_0 = null;

        AntlrDatatypeRuleToken lv_measurementIntervalMinutes_4_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:684:2: ( ( ( (lv_kind_0_0= ruleSensorType ) ) otherlv_1= 'sensor' ( (lv_identifier_2_0= ruleIdent ) ) otherlv_3= 'every' ( (lv_measurementIntervalMinutes_4_0= ruleDuration ) ) ) )
            // InternalClassroomDsl.g:685:2: ( ( (lv_kind_0_0= ruleSensorType ) ) otherlv_1= 'sensor' ( (lv_identifier_2_0= ruleIdent ) ) otherlv_3= 'every' ( (lv_measurementIntervalMinutes_4_0= ruleDuration ) ) )
            {
            // InternalClassroomDsl.g:685:2: ( ( (lv_kind_0_0= ruleSensorType ) ) otherlv_1= 'sensor' ( (lv_identifier_2_0= ruleIdent ) ) otherlv_3= 'every' ( (lv_measurementIntervalMinutes_4_0= ruleDuration ) ) )
            // InternalClassroomDsl.g:686:3: ( (lv_kind_0_0= ruleSensorType ) ) otherlv_1= 'sensor' ( (lv_identifier_2_0= ruleIdent ) ) otherlv_3= 'every' ( (lv_measurementIntervalMinutes_4_0= ruleDuration ) )
            {
            // InternalClassroomDsl.g:686:3: ( (lv_kind_0_0= ruleSensorType ) )
            // InternalClassroomDsl.g:687:4: (lv_kind_0_0= ruleSensorType )
            {
            // InternalClassroomDsl.g:687:4: (lv_kind_0_0= ruleSensorType )
            // InternalClassroomDsl.g:688:5: lv_kind_0_0= ruleSensorType
            {

            					newCompositeNode(grammarAccess.getSensorAccess().getKindSensorTypeEnumRuleCall_0_0());
            				
            pushFollow(FOLLOW_17);
            lv_kind_0_0=ruleSensorType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSensorRule());
            					}
            					set(
            						current,
            						"kind",
            						lv_kind_0_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.SensorType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_1=(Token)match(input,23,FOLLOW_5); 

            			newLeafNode(otherlv_1, grammarAccess.getSensorAccess().getSensorKeyword_1());
            		
            // InternalClassroomDsl.g:709:3: ( (lv_identifier_2_0= ruleIdent ) )
            // InternalClassroomDsl.g:710:4: (lv_identifier_2_0= ruleIdent )
            {
            // InternalClassroomDsl.g:710:4: (lv_identifier_2_0= ruleIdent )
            // InternalClassroomDsl.g:711:5: lv_identifier_2_0= ruleIdent
            {

            					newCompositeNode(grammarAccess.getSensorAccess().getIdentifierIdentParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_18);
            lv_identifier_2_0=ruleIdent();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSensorRule());
            					}
            					set(
            						current,
            						"identifier",
            						lv_identifier_2_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Ident");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,24,FOLLOW_9); 

            			newLeafNode(otherlv_3, grammarAccess.getSensorAccess().getEveryKeyword_3());
            		
            // InternalClassroomDsl.g:732:3: ( (lv_measurementIntervalMinutes_4_0= ruleDuration ) )
            // InternalClassroomDsl.g:733:4: (lv_measurementIntervalMinutes_4_0= ruleDuration )
            {
            // InternalClassroomDsl.g:733:4: (lv_measurementIntervalMinutes_4_0= ruleDuration )
            // InternalClassroomDsl.g:734:5: lv_measurementIntervalMinutes_4_0= ruleDuration
            {

            					newCompositeNode(grammarAccess.getSensorAccess().getMeasurementIntervalMinutesDurationParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_2);
            lv_measurementIntervalMinutes_4_0=ruleDuration();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSensorRule());
            					}
            					set(
            						current,
            						"measurementIntervalMinutes",
            						lv_measurementIntervalMinutes_4_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Duration");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSensor"


    // $ANTLR start "entryRuleCourse"
    // InternalClassroomDsl.g:755:1: entryRuleCourse returns [EObject current=null] : iv_ruleCourse= ruleCourse EOF ;
    public final EObject entryRuleCourse() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCourse = null;


        try {
            // InternalClassroomDsl.g:755:47: (iv_ruleCourse= ruleCourse EOF )
            // InternalClassroomDsl.g:756:2: iv_ruleCourse= ruleCourse EOF
            {
             newCompositeNode(grammarAccess.getCourseRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCourse=ruleCourse();

            state._fsp--;

             current =iv_ruleCourse; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCourse"


    // $ANTLR start "ruleCourse"
    // InternalClassroomDsl.g:762:1: ruleCourse returns [EObject current=null] : (otherlv_0= 'course' ( (lv_code_1_0= ruleIdent ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'students' ( (lv_registeredStudents_4_0= ruleSignedInt ) ) ) ;
    public final EObject ruleCourse() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_2_0=null;
        Token otherlv_3=null;
        AntlrDatatypeRuleToken lv_code_1_0 = null;

        AntlrDatatypeRuleToken lv_registeredStudents_4_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:768:2: ( (otherlv_0= 'course' ( (lv_code_1_0= ruleIdent ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'students' ( (lv_registeredStudents_4_0= ruleSignedInt ) ) ) )
            // InternalClassroomDsl.g:769:2: (otherlv_0= 'course' ( (lv_code_1_0= ruleIdent ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'students' ( (lv_registeredStudents_4_0= ruleSignedInt ) ) )
            {
            // InternalClassroomDsl.g:769:2: (otherlv_0= 'course' ( (lv_code_1_0= ruleIdent ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'students' ( (lv_registeredStudents_4_0= ruleSignedInt ) ) )
            // InternalClassroomDsl.g:770:3: otherlv_0= 'course' ( (lv_code_1_0= ruleIdent ) ) ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'students' ( (lv_registeredStudents_4_0= ruleSignedInt ) )
            {
            otherlv_0=(Token)match(input,25,FOLLOW_5); 

            			newLeafNode(otherlv_0, grammarAccess.getCourseAccess().getCourseKeyword_0());
            		
            // InternalClassroomDsl.g:774:3: ( (lv_code_1_0= ruleIdent ) )
            // InternalClassroomDsl.g:775:4: (lv_code_1_0= ruleIdent )
            {
            // InternalClassroomDsl.g:775:4: (lv_code_1_0= ruleIdent )
            // InternalClassroomDsl.g:776:5: lv_code_1_0= ruleIdent
            {

            					newCompositeNode(grammarAccess.getCourseAccess().getCodeIdentParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_6);
            lv_code_1_0=ruleIdent();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getCourseRule());
            					}
            					set(
            						current,
            						"code",
            						lv_code_1_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Ident");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:793:3: ( (lv_name_2_0= RULE_STRING ) )
            // InternalClassroomDsl.g:794:4: (lv_name_2_0= RULE_STRING )
            {
            // InternalClassroomDsl.g:794:4: (lv_name_2_0= RULE_STRING )
            // InternalClassroomDsl.g:795:5: lv_name_2_0= RULE_STRING
            {
            lv_name_2_0=(Token)match(input,RULE_STRING,FOLLOW_19); 

            					newLeafNode(lv_name_2_0, grammarAccess.getCourseAccess().getNameSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCourseRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_3=(Token)match(input,26,FOLLOW_9); 

            			newLeafNode(otherlv_3, grammarAccess.getCourseAccess().getStudentsKeyword_3());
            		
            // InternalClassroomDsl.g:815:3: ( (lv_registeredStudents_4_0= ruleSignedInt ) )
            // InternalClassroomDsl.g:816:4: (lv_registeredStudents_4_0= ruleSignedInt )
            {
            // InternalClassroomDsl.g:816:4: (lv_registeredStudents_4_0= ruleSignedInt )
            // InternalClassroomDsl.g:817:5: lv_registeredStudents_4_0= ruleSignedInt
            {

            					newCompositeNode(grammarAccess.getCourseAccess().getRegisteredStudentsSignedIntParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_2);
            lv_registeredStudents_4_0=ruleSignedInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getCourseRule());
            					}
            					set(
            						current,
            						"registeredStudents",
            						lv_registeredStudents_4_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.SignedInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCourse"


    // $ANTLR start "entryRuleScheduleEntry"
    // InternalClassroomDsl.g:838:1: entryRuleScheduleEntry returns [EObject current=null] : iv_ruleScheduleEntry= ruleScheduleEntry EOF ;
    public final EObject entryRuleScheduleEntry() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleScheduleEntry = null;


        try {
            // InternalClassroomDsl.g:838:54: (iv_ruleScheduleEntry= ruleScheduleEntry EOF )
            // InternalClassroomDsl.g:839:2: iv_ruleScheduleEntry= ruleScheduleEntry EOF
            {
             newCompositeNode(grammarAccess.getScheduleEntryRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleScheduleEntry=ruleScheduleEntry();

            state._fsp--;

             current =iv_ruleScheduleEntry; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleScheduleEntry"


    // $ANTLR start "ruleScheduleEntry"
    // InternalClassroomDsl.g:845:1: ruleScheduleEntry returns [EObject current=null] : (otherlv_0= 'schedule' ( ( ruleIdent ) ) otherlv_2= 'on' ( (lv_day_3_0= ruleDay ) ) otherlv_4= 'from' ( (lv_startMinute_5_0= ruleTime ) ) otherlv_6= 'to' ( (lv_endMinute_7_0= ruleTime ) ) ) ;
    public final EObject ruleScheduleEntry() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        Enumerator lv_day_3_0 = null;

        AntlrDatatypeRuleToken lv_startMinute_5_0 = null;

        AntlrDatatypeRuleToken lv_endMinute_7_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:851:2: ( (otherlv_0= 'schedule' ( ( ruleIdent ) ) otherlv_2= 'on' ( (lv_day_3_0= ruleDay ) ) otherlv_4= 'from' ( (lv_startMinute_5_0= ruleTime ) ) otherlv_6= 'to' ( (lv_endMinute_7_0= ruleTime ) ) ) )
            // InternalClassroomDsl.g:852:2: (otherlv_0= 'schedule' ( ( ruleIdent ) ) otherlv_2= 'on' ( (lv_day_3_0= ruleDay ) ) otherlv_4= 'from' ( (lv_startMinute_5_0= ruleTime ) ) otherlv_6= 'to' ( (lv_endMinute_7_0= ruleTime ) ) )
            {
            // InternalClassroomDsl.g:852:2: (otherlv_0= 'schedule' ( ( ruleIdent ) ) otherlv_2= 'on' ( (lv_day_3_0= ruleDay ) ) otherlv_4= 'from' ( (lv_startMinute_5_0= ruleTime ) ) otherlv_6= 'to' ( (lv_endMinute_7_0= ruleTime ) ) )
            // InternalClassroomDsl.g:853:3: otherlv_0= 'schedule' ( ( ruleIdent ) ) otherlv_2= 'on' ( (lv_day_3_0= ruleDay ) ) otherlv_4= 'from' ( (lv_startMinute_5_0= ruleTime ) ) otherlv_6= 'to' ( (lv_endMinute_7_0= ruleTime ) )
            {
            otherlv_0=(Token)match(input,27,FOLLOW_5); 

            			newLeafNode(otherlv_0, grammarAccess.getScheduleEntryAccess().getScheduleKeyword_0());
            		
            // InternalClassroomDsl.g:857:3: ( ( ruleIdent ) )
            // InternalClassroomDsl.g:858:4: ( ruleIdent )
            {
            // InternalClassroomDsl.g:858:4: ( ruleIdent )
            // InternalClassroomDsl.g:859:5: ruleIdent
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getScheduleEntryRule());
            					}
            				

            					newCompositeNode(grammarAccess.getScheduleEntryAccess().getCourseCourseCrossReference_1_0());
            				
            pushFollow(FOLLOW_20);
            ruleIdent();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,28,FOLLOW_21); 

            			newLeafNode(otherlv_2, grammarAccess.getScheduleEntryAccess().getOnKeyword_2());
            		
            // InternalClassroomDsl.g:877:3: ( (lv_day_3_0= ruleDay ) )
            // InternalClassroomDsl.g:878:4: (lv_day_3_0= ruleDay )
            {
            // InternalClassroomDsl.g:878:4: (lv_day_3_0= ruleDay )
            // InternalClassroomDsl.g:879:5: lv_day_3_0= ruleDay
            {

            					newCompositeNode(grammarAccess.getScheduleEntryAccess().getDayDayEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_22);
            lv_day_3_0=ruleDay();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getScheduleEntryRule());
            					}
            					set(
            						current,
            						"day",
            						lv_day_3_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Day");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,29,FOLLOW_23); 

            			newLeafNode(otherlv_4, grammarAccess.getScheduleEntryAccess().getFromKeyword_4());
            		
            // InternalClassroomDsl.g:900:3: ( (lv_startMinute_5_0= ruleTime ) )
            // InternalClassroomDsl.g:901:4: (lv_startMinute_5_0= ruleTime )
            {
            // InternalClassroomDsl.g:901:4: (lv_startMinute_5_0= ruleTime )
            // InternalClassroomDsl.g:902:5: lv_startMinute_5_0= ruleTime
            {

            					newCompositeNode(grammarAccess.getScheduleEntryAccess().getStartMinuteTimeParserRuleCall_5_0());
            				
            pushFollow(FOLLOW_24);
            lv_startMinute_5_0=ruleTime();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getScheduleEntryRule());
            					}
            					set(
            						current,
            						"startMinute",
            						lv_startMinute_5_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Time");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_6=(Token)match(input,30,FOLLOW_23); 

            			newLeafNode(otherlv_6, grammarAccess.getScheduleEntryAccess().getToKeyword_6());
            		
            // InternalClassroomDsl.g:923:3: ( (lv_endMinute_7_0= ruleTime ) )
            // InternalClassroomDsl.g:924:4: (lv_endMinute_7_0= ruleTime )
            {
            // InternalClassroomDsl.g:924:4: (lv_endMinute_7_0= ruleTime )
            // InternalClassroomDsl.g:925:5: lv_endMinute_7_0= ruleTime
            {

            					newCompositeNode(grammarAccess.getScheduleEntryAccess().getEndMinuteTimeParserRuleCall_7_0());
            				
            pushFollow(FOLLOW_2);
            lv_endMinute_7_0=ruleTime();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getScheduleEntryRule());
            					}
            					set(
            						current,
            						"endMinute",
            						lv_endMinute_7_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Time");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleScheduleEntry"


    // $ANTLR start "entryRuleAutomationRule"
    // InternalClassroomDsl.g:946:1: entryRuleAutomationRule returns [EObject current=null] : iv_ruleAutomationRule= ruleAutomationRule EOF ;
    public final EObject entryRuleAutomationRule() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAutomationRule = null;


        try {
            // InternalClassroomDsl.g:946:55: (iv_ruleAutomationRule= ruleAutomationRule EOF )
            // InternalClassroomDsl.g:947:2: iv_ruleAutomationRule= ruleAutomationRule EOF
            {
             newCompositeNode(grammarAccess.getAutomationRuleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAutomationRule=ruleAutomationRule();

            state._fsp--;

             current =iv_ruleAutomationRule; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAutomationRule"


    // $ANTLR start "ruleAutomationRule"
    // InternalClassroomDsl.g:953:1: ruleAutomationRule returns [EObject current=null] : (otherlv_0= 'rule' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= 'in' ( ( ruleIdent ) ) otherlv_4= '{' (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) )* (otherlv_7= 'then' ( (lv_actions_8_0= ruleAction ) ) )* otherlv_9= '}' ) ;
    public final EObject ruleAutomationRule() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        EObject lv_conditions_6_0 = null;

        EObject lv_actions_8_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:959:2: ( (otherlv_0= 'rule' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= 'in' ( ( ruleIdent ) ) otherlv_4= '{' (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) )* (otherlv_7= 'then' ( (lv_actions_8_0= ruleAction ) ) )* otherlv_9= '}' ) )
            // InternalClassroomDsl.g:960:2: (otherlv_0= 'rule' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= 'in' ( ( ruleIdent ) ) otherlv_4= '{' (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) )* (otherlv_7= 'then' ( (lv_actions_8_0= ruleAction ) ) )* otherlv_9= '}' )
            {
            // InternalClassroomDsl.g:960:2: (otherlv_0= 'rule' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= 'in' ( ( ruleIdent ) ) otherlv_4= '{' (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) )* (otherlv_7= 'then' ( (lv_actions_8_0= ruleAction ) ) )* otherlv_9= '}' )
            // InternalClassroomDsl.g:961:3: otherlv_0= 'rule' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= 'in' ( ( ruleIdent ) ) otherlv_4= '{' (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) )* (otherlv_7= 'then' ( (lv_actions_8_0= ruleAction ) ) )* otherlv_9= '}'
            {
            otherlv_0=(Token)match(input,31,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getAutomationRuleAccess().getRuleKeyword_0());
            		
            // InternalClassroomDsl.g:965:3: ( (lv_name_1_0= RULE_STRING ) )
            // InternalClassroomDsl.g:966:4: (lv_name_1_0= RULE_STRING )
            {
            // InternalClassroomDsl.g:966:4: (lv_name_1_0= RULE_STRING )
            // InternalClassroomDsl.g:967:5: lv_name_1_0= RULE_STRING
            {
            lv_name_1_0=(Token)match(input,RULE_STRING,FOLLOW_25); 

            					newLeafNode(lv_name_1_0, grammarAccess.getAutomationRuleAccess().getNameSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getAutomationRuleRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,32,FOLLOW_5); 

            			newLeafNode(otherlv_2, grammarAccess.getAutomationRuleAccess().getInKeyword_2());
            		
            // InternalClassroomDsl.g:987:3: ( ( ruleIdent ) )
            // InternalClassroomDsl.g:988:4: ( ruleIdent )
            {
            // InternalClassroomDsl.g:988:4: ( ruleIdent )
            // InternalClassroomDsl.g:989:5: ruleIdent
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getAutomationRuleRule());
            					}
            				

            					newCompositeNode(grammarAccess.getAutomationRuleAccess().getClassroomClassroomCrossReference_3_0());
            				
            pushFollow(FOLLOW_7);
            ruleIdent();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,14,FOLLOW_26); 

            			newLeafNode(otherlv_4, grammarAccess.getAutomationRuleAccess().getLeftCurlyBracketKeyword_4());
            		
            // InternalClassroomDsl.g:1007:3: (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) )*
            loop9:
            do {
                int alt9=2;
                int LA9_0 = input.LA(1);

                if ( (LA9_0==33) ) {
                    alt9=1;
                }


                switch (alt9) {
            	case 1 :
            	    // InternalClassroomDsl.g:1008:4: otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) )
            	    {
            	    otherlv_5=(Token)match(input,33,FOLLOW_27); 

            	    				newLeafNode(otherlv_5, grammarAccess.getAutomationRuleAccess().getWhenKeyword_5_0());
            	    			
            	    // InternalClassroomDsl.g:1012:4: ( (lv_conditions_6_0= ruleCondition ) )
            	    // InternalClassroomDsl.g:1013:5: (lv_conditions_6_0= ruleCondition )
            	    {
            	    // InternalClassroomDsl.g:1013:5: (lv_conditions_6_0= ruleCondition )
            	    // InternalClassroomDsl.g:1014:6: lv_conditions_6_0= ruleCondition
            	    {

            	    						newCompositeNode(grammarAccess.getAutomationRuleAccess().getConditionsConditionParserRuleCall_5_1_0());
            	    					
            	    pushFollow(FOLLOW_26);
            	    lv_conditions_6_0=ruleCondition();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getAutomationRuleRule());
            	    						}
            	    						add(
            	    							current,
            	    							"conditions",
            	    							lv_conditions_6_0,
            	    							"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Condition");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop9;
                }
            } while (true);

            // InternalClassroomDsl.g:1032:3: (otherlv_7= 'then' ( (lv_actions_8_0= ruleAction ) ) )*
            loop10:
            do {
                int alt10=2;
                int LA10_0 = input.LA(1);

                if ( (LA10_0==34) ) {
                    alt10=1;
                }


                switch (alt10) {
            	case 1 :
            	    // InternalClassroomDsl.g:1033:4: otherlv_7= 'then' ( (lv_actions_8_0= ruleAction ) )
            	    {
            	    otherlv_7=(Token)match(input,34,FOLLOW_28); 

            	    				newLeafNode(otherlv_7, grammarAccess.getAutomationRuleAccess().getThenKeyword_6_0());
            	    			
            	    // InternalClassroomDsl.g:1037:4: ( (lv_actions_8_0= ruleAction ) )
            	    // InternalClassroomDsl.g:1038:5: (lv_actions_8_0= ruleAction )
            	    {
            	    // InternalClassroomDsl.g:1038:5: (lv_actions_8_0= ruleAction )
            	    // InternalClassroomDsl.g:1039:6: lv_actions_8_0= ruleAction
            	    {

            	    						newCompositeNode(grammarAccess.getAutomationRuleAccess().getActionsActionParserRuleCall_6_1_0());
            	    					
            	    pushFollow(FOLLOW_29);
            	    lv_actions_8_0=ruleAction();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getAutomationRuleRule());
            	    						}
            	    						add(
            	    							current,
            	    							"actions",
            	    							lv_actions_8_0,
            	    							"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Action");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop10;
                }
            } while (true);

            otherlv_9=(Token)match(input,17,FOLLOW_2); 

            			newLeafNode(otherlv_9, grammarAccess.getAutomationRuleAccess().getRightCurlyBracketKeyword_7());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAutomationRule"


    // $ANTLR start "entryRuleCondition"
    // InternalClassroomDsl.g:1065:1: entryRuleCondition returns [EObject current=null] : iv_ruleCondition= ruleCondition EOF ;
    public final EObject entryRuleCondition() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCondition = null;


        try {
            // InternalClassroomDsl.g:1065:50: (iv_ruleCondition= ruleCondition EOF )
            // InternalClassroomDsl.g:1066:2: iv_ruleCondition= ruleCondition EOF
            {
             newCompositeNode(grammarAccess.getConditionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCondition=ruleCondition();

            state._fsp--;

             current =iv_ruleCondition; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCondition"


    // $ANTLR start "ruleCondition"
    // InternalClassroomDsl.g:1072:1: ruleCondition returns [EObject current=null] : this_Conjunction_0= ruleConjunction ;
    public final EObject ruleCondition() throws RecognitionException {
        EObject current = null;

        EObject this_Conjunction_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1078:2: (this_Conjunction_0= ruleConjunction )
            // InternalClassroomDsl.g:1079:2: this_Conjunction_0= ruleConjunction
            {

            		newCompositeNode(grammarAccess.getConditionAccess().getConjunctionParserRuleCall());
            	
            pushFollow(FOLLOW_2);
            this_Conjunction_0=ruleConjunction();

            state._fsp--;


            		current = this_Conjunction_0;
            		afterParserOrEnumRuleCall();
            	

            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCondition"


    // $ANTLR start "entryRuleConjunction"
    // InternalClassroomDsl.g:1090:1: entryRuleConjunction returns [EObject current=null] : iv_ruleConjunction= ruleConjunction EOF ;
    public final EObject entryRuleConjunction() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleConjunction = null;


        try {
            // InternalClassroomDsl.g:1090:52: (iv_ruleConjunction= ruleConjunction EOF )
            // InternalClassroomDsl.g:1091:2: iv_ruleConjunction= ruleConjunction EOF
            {
             newCompositeNode(grammarAccess.getConjunctionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleConjunction=ruleConjunction();

            state._fsp--;

             current =iv_ruleConjunction; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleConjunction"


    // $ANTLR start "ruleConjunction"
    // InternalClassroomDsl.g:1097:1: ruleConjunction returns [EObject current=null] : (this_Temporal_0= ruleTemporal ( () (otherlv_2= 'and' ( (lv_operands_3_0= ruleTemporal ) ) )+ )? ) ;
    public final EObject ruleConjunction() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        EObject this_Temporal_0 = null;

        EObject lv_operands_3_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1103:2: ( (this_Temporal_0= ruleTemporal ( () (otherlv_2= 'and' ( (lv_operands_3_0= ruleTemporal ) ) )+ )? ) )
            // InternalClassroomDsl.g:1104:2: (this_Temporal_0= ruleTemporal ( () (otherlv_2= 'and' ( (lv_operands_3_0= ruleTemporal ) ) )+ )? )
            {
            // InternalClassroomDsl.g:1104:2: (this_Temporal_0= ruleTemporal ( () (otherlv_2= 'and' ( (lv_operands_3_0= ruleTemporal ) ) )+ )? )
            // InternalClassroomDsl.g:1105:3: this_Temporal_0= ruleTemporal ( () (otherlv_2= 'and' ( (lv_operands_3_0= ruleTemporal ) ) )+ )?
            {

            			newCompositeNode(grammarAccess.getConjunctionAccess().getTemporalParserRuleCall_0());
            		
            pushFollow(FOLLOW_30);
            this_Temporal_0=ruleTemporal();

            state._fsp--;


            			current = this_Temporal_0;
            			afterParserOrEnumRuleCall();
            		
            // InternalClassroomDsl.g:1113:3: ( () (otherlv_2= 'and' ( (lv_operands_3_0= ruleTemporal ) ) )+ )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==35) ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // InternalClassroomDsl.g:1114:4: () (otherlv_2= 'and' ( (lv_operands_3_0= ruleTemporal ) ) )+
                    {
                    // InternalClassroomDsl.g:1114:4: ()
                    // InternalClassroomDsl.g:1115:5: 
                    {

                    					current = forceCreateModelElementAndAdd(
                    						grammarAccess.getConjunctionAccess().getAndConditionOperandsAction_1_0(),
                    						current);
                    				

                    }

                    // InternalClassroomDsl.g:1121:4: (otherlv_2= 'and' ( (lv_operands_3_0= ruleTemporal ) ) )+
                    int cnt11=0;
                    loop11:
                    do {
                        int alt11=2;
                        int LA11_0 = input.LA(1);

                        if ( (LA11_0==35) ) {
                            alt11=1;
                        }


                        switch (alt11) {
                    	case 1 :
                    	    // InternalClassroomDsl.g:1122:5: otherlv_2= 'and' ( (lv_operands_3_0= ruleTemporal ) )
                    	    {
                    	    otherlv_2=(Token)match(input,35,FOLLOW_27); 

                    	    					newLeafNode(otherlv_2, grammarAccess.getConjunctionAccess().getAndKeyword_1_1_0());
                    	    				
                    	    // InternalClassroomDsl.g:1126:5: ( (lv_operands_3_0= ruleTemporal ) )
                    	    // InternalClassroomDsl.g:1127:6: (lv_operands_3_0= ruleTemporal )
                    	    {
                    	    // InternalClassroomDsl.g:1127:6: (lv_operands_3_0= ruleTemporal )
                    	    // InternalClassroomDsl.g:1128:7: lv_operands_3_0= ruleTemporal
                    	    {

                    	    							newCompositeNode(grammarAccess.getConjunctionAccess().getOperandsTemporalParserRuleCall_1_1_1_0());
                    	    						
                    	    pushFollow(FOLLOW_30);
                    	    lv_operands_3_0=ruleTemporal();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getConjunctionRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"operands",
                    	    								lv_operands_3_0,
                    	    								"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Temporal");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    if ( cnt11 >= 1 ) break loop11;
                                EarlyExitException eee =
                                    new EarlyExitException(11, input);
                                throw eee;
                        }
                        cnt11++;
                    } while (true);


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleConjunction"


    // $ANTLR start "entryRuleTemporal"
    // InternalClassroomDsl.g:1151:1: entryRuleTemporal returns [EObject current=null] : iv_ruleTemporal= ruleTemporal EOF ;
    public final EObject entryRuleTemporal() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTemporal = null;


        try {
            // InternalClassroomDsl.g:1151:49: (iv_ruleTemporal= ruleTemporal EOF )
            // InternalClassroomDsl.g:1152:2: iv_ruleTemporal= ruleTemporal EOF
            {
             newCompositeNode(grammarAccess.getTemporalRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTemporal=ruleTemporal();

            state._fsp--;

             current =iv_ruleTemporal; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleTemporal"


    // $ANTLR start "ruleTemporal"
    // InternalClassroomDsl.g:1158:1: ruleTemporal returns [EObject current=null] : (this_Atom_0= ruleAtom ( () otherlv_2= 'for' ( (lv_durationMinutes_3_0= ruleDuration ) ) )? ) ;
    public final EObject ruleTemporal() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        EObject this_Atom_0 = null;

        AntlrDatatypeRuleToken lv_durationMinutes_3_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1164:2: ( (this_Atom_0= ruleAtom ( () otherlv_2= 'for' ( (lv_durationMinutes_3_0= ruleDuration ) ) )? ) )
            // InternalClassroomDsl.g:1165:2: (this_Atom_0= ruleAtom ( () otherlv_2= 'for' ( (lv_durationMinutes_3_0= ruleDuration ) ) )? )
            {
            // InternalClassroomDsl.g:1165:2: (this_Atom_0= ruleAtom ( () otherlv_2= 'for' ( (lv_durationMinutes_3_0= ruleDuration ) ) )? )
            // InternalClassroomDsl.g:1166:3: this_Atom_0= ruleAtom ( () otherlv_2= 'for' ( (lv_durationMinutes_3_0= ruleDuration ) ) )?
            {

            			newCompositeNode(grammarAccess.getTemporalAccess().getAtomParserRuleCall_0());
            		
            pushFollow(FOLLOW_31);
            this_Atom_0=ruleAtom();

            state._fsp--;


            			current = this_Atom_0;
            			afterParserOrEnumRuleCall();
            		
            // InternalClassroomDsl.g:1174:3: ( () otherlv_2= 'for' ( (lv_durationMinutes_3_0= ruleDuration ) ) )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==36) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalClassroomDsl.g:1175:4: () otherlv_2= 'for' ( (lv_durationMinutes_3_0= ruleDuration ) )
                    {
                    // InternalClassroomDsl.g:1175:4: ()
                    // InternalClassroomDsl.g:1176:5: 
                    {

                    					current = forceCreateModelElementAndSet(
                    						grammarAccess.getTemporalAccess().getTemporalConditionConditionAction_1_0(),
                    						current);
                    				

                    }

                    otherlv_2=(Token)match(input,36,FOLLOW_9); 

                    				newLeafNode(otherlv_2, grammarAccess.getTemporalAccess().getForKeyword_1_1());
                    			
                    // InternalClassroomDsl.g:1186:4: ( (lv_durationMinutes_3_0= ruleDuration ) )
                    // InternalClassroomDsl.g:1187:5: (lv_durationMinutes_3_0= ruleDuration )
                    {
                    // InternalClassroomDsl.g:1187:5: (lv_durationMinutes_3_0= ruleDuration )
                    // InternalClassroomDsl.g:1188:6: lv_durationMinutes_3_0= ruleDuration
                    {

                    						newCompositeNode(grammarAccess.getTemporalAccess().getDurationMinutesDurationParserRuleCall_1_2_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_durationMinutes_3_0=ruleDuration();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getTemporalRule());
                    						}
                    						set(
                    							current,
                    							"durationMinutes",
                    							lv_durationMinutes_3_0,
                    							"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Duration");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTemporal"


    // $ANTLR start "entryRuleAtom"
    // InternalClassroomDsl.g:1210:1: entryRuleAtom returns [EObject current=null] : iv_ruleAtom= ruleAtom EOF ;
    public final EObject entryRuleAtom() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAtom = null;


        try {
            // InternalClassroomDsl.g:1210:45: (iv_ruleAtom= ruleAtom EOF )
            // InternalClassroomDsl.g:1211:2: iv_ruleAtom= ruleAtom EOF
            {
             newCompositeNode(grammarAccess.getAtomRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAtom=ruleAtom();

            state._fsp--;

             current =iv_ruleAtom; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAtom"


    // $ANTLR start "ruleAtom"
    // InternalClassroomDsl.g:1217:1: ruleAtom returns [EObject current=null] : (this_Comparison_0= ruleComparison | this_AllOf_1= ruleAllOf | (otherlv_2= '(' this_Condition_3= ruleCondition otherlv_4= ')' ) ) ;
    public final EObject ruleAtom() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject this_Comparison_0 = null;

        EObject this_AllOf_1 = null;

        EObject this_Condition_3 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1223:2: ( (this_Comparison_0= ruleComparison | this_AllOf_1= ruleAllOf | (otherlv_2= '(' this_Condition_3= ruleCondition otherlv_4= ')' ) ) )
            // InternalClassroomDsl.g:1224:2: (this_Comparison_0= ruleComparison | this_AllOf_1= ruleAllOf | (otherlv_2= '(' this_Condition_3= ruleCondition otherlv_4= ')' ) )
            {
            // InternalClassroomDsl.g:1224:2: (this_Comparison_0= ruleComparison | this_AllOf_1= ruleAllOf | (otherlv_2= '(' this_Condition_3= ruleCondition otherlv_4= ')' ) )
            int alt14=3;
            switch ( input.LA(1) ) {
            case 59:
            case 60:
            case 61:
                {
                alt14=1;
                }
                break;
            case 39:
                {
                alt14=2;
                }
                break;
            case 37:
                {
                alt14=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 14, 0, input);

                throw nvae;
            }

            switch (alt14) {
                case 1 :
                    // InternalClassroomDsl.g:1225:3: this_Comparison_0= ruleComparison
                    {

                    			newCompositeNode(grammarAccess.getAtomAccess().getComparisonParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_Comparison_0=ruleComparison();

                    state._fsp--;


                    			current = this_Comparison_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:1234:3: this_AllOf_1= ruleAllOf
                    {

                    			newCompositeNode(grammarAccess.getAtomAccess().getAllOfParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_AllOf_1=ruleAllOf();

                    state._fsp--;


                    			current = this_AllOf_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:1243:3: (otherlv_2= '(' this_Condition_3= ruleCondition otherlv_4= ')' )
                    {
                    // InternalClassroomDsl.g:1243:3: (otherlv_2= '(' this_Condition_3= ruleCondition otherlv_4= ')' )
                    // InternalClassroomDsl.g:1244:4: otherlv_2= '(' this_Condition_3= ruleCondition otherlv_4= ')'
                    {
                    otherlv_2=(Token)match(input,37,FOLLOW_27); 

                    				newLeafNode(otherlv_2, grammarAccess.getAtomAccess().getLeftParenthesisKeyword_2_0());
                    			

                    				newCompositeNode(grammarAccess.getAtomAccess().getConditionParserRuleCall_2_1());
                    			
                    pushFollow(FOLLOW_32);
                    this_Condition_3=ruleCondition();

                    state._fsp--;


                    				current = this_Condition_3;
                    				afterParserOrEnumRuleCall();
                    			
                    otherlv_4=(Token)match(input,38,FOLLOW_2); 

                    				newLeafNode(otherlv_4, grammarAccess.getAtomAccess().getRightParenthesisKeyword_2_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAtom"


    // $ANTLR start "entryRuleAllOf"
    // InternalClassroomDsl.g:1265:1: entryRuleAllOf returns [EObject current=null] : iv_ruleAllOf= ruleAllOf EOF ;
    public final EObject entryRuleAllOf() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAllOf = null;


        try {
            // InternalClassroomDsl.g:1265:46: (iv_ruleAllOf= ruleAllOf EOF )
            // InternalClassroomDsl.g:1266:2: iv_ruleAllOf= ruleAllOf EOF
            {
             newCompositeNode(grammarAccess.getAllOfRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAllOf=ruleAllOf();

            state._fsp--;

             current =iv_ruleAllOf; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAllOf"


    // $ANTLR start "ruleAllOf"
    // InternalClassroomDsl.g:1272:1: ruleAllOf returns [EObject current=null] : ( () otherlv_1= 'all' otherlv_2= '(' ( ( (lv_operands_3_0= ruleCondition ) ) (otherlv_4= ',' ( (lv_operands_5_0= ruleCondition ) ) )* )? otherlv_6= ')' ) ;
    public final EObject ruleAllOf() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        EObject lv_operands_3_0 = null;

        EObject lv_operands_5_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1278:2: ( ( () otherlv_1= 'all' otherlv_2= '(' ( ( (lv_operands_3_0= ruleCondition ) ) (otherlv_4= ',' ( (lv_operands_5_0= ruleCondition ) ) )* )? otherlv_6= ')' ) )
            // InternalClassroomDsl.g:1279:2: ( () otherlv_1= 'all' otherlv_2= '(' ( ( (lv_operands_3_0= ruleCondition ) ) (otherlv_4= ',' ( (lv_operands_5_0= ruleCondition ) ) )* )? otherlv_6= ')' )
            {
            // InternalClassroomDsl.g:1279:2: ( () otherlv_1= 'all' otherlv_2= '(' ( ( (lv_operands_3_0= ruleCondition ) ) (otherlv_4= ',' ( (lv_operands_5_0= ruleCondition ) ) )* )? otherlv_6= ')' )
            // InternalClassroomDsl.g:1280:3: () otherlv_1= 'all' otherlv_2= '(' ( ( (lv_operands_3_0= ruleCondition ) ) (otherlv_4= ',' ( (lv_operands_5_0= ruleCondition ) ) )* )? otherlv_6= ')'
            {
            // InternalClassroomDsl.g:1280:3: ()
            // InternalClassroomDsl.g:1281:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getAllOfAccess().getAndConditionAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,39,FOLLOW_33); 

            			newLeafNode(otherlv_1, grammarAccess.getAllOfAccess().getAllKeyword_1());
            		
            otherlv_2=(Token)match(input,37,FOLLOW_34); 

            			newLeafNode(otherlv_2, grammarAccess.getAllOfAccess().getLeftParenthesisKeyword_2());
            		
            // InternalClassroomDsl.g:1295:3: ( ( (lv_operands_3_0= ruleCondition ) ) (otherlv_4= ',' ( (lv_operands_5_0= ruleCondition ) ) )* )?
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==37||LA16_0==39||(LA16_0>=59 && LA16_0<=61)) ) {
                alt16=1;
            }
            switch (alt16) {
                case 1 :
                    // InternalClassroomDsl.g:1296:4: ( (lv_operands_3_0= ruleCondition ) ) (otherlv_4= ',' ( (lv_operands_5_0= ruleCondition ) ) )*
                    {
                    // InternalClassroomDsl.g:1296:4: ( (lv_operands_3_0= ruleCondition ) )
                    // InternalClassroomDsl.g:1297:5: (lv_operands_3_0= ruleCondition )
                    {
                    // InternalClassroomDsl.g:1297:5: (lv_operands_3_0= ruleCondition )
                    // InternalClassroomDsl.g:1298:6: lv_operands_3_0= ruleCondition
                    {

                    						newCompositeNode(grammarAccess.getAllOfAccess().getOperandsConditionParserRuleCall_3_0_0());
                    					
                    pushFollow(FOLLOW_35);
                    lv_operands_3_0=ruleCondition();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getAllOfRule());
                    						}
                    						add(
                    							current,
                    							"operands",
                    							lv_operands_3_0,
                    							"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Condition");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalClassroomDsl.g:1315:4: (otherlv_4= ',' ( (lv_operands_5_0= ruleCondition ) ) )*
                    loop15:
                    do {
                        int alt15=2;
                        int LA15_0 = input.LA(1);

                        if ( (LA15_0==40) ) {
                            alt15=1;
                        }


                        switch (alt15) {
                    	case 1 :
                    	    // InternalClassroomDsl.g:1316:5: otherlv_4= ',' ( (lv_operands_5_0= ruleCondition ) )
                    	    {
                    	    otherlv_4=(Token)match(input,40,FOLLOW_27); 

                    	    					newLeafNode(otherlv_4, grammarAccess.getAllOfAccess().getCommaKeyword_3_1_0());
                    	    				
                    	    // InternalClassroomDsl.g:1320:5: ( (lv_operands_5_0= ruleCondition ) )
                    	    // InternalClassroomDsl.g:1321:6: (lv_operands_5_0= ruleCondition )
                    	    {
                    	    // InternalClassroomDsl.g:1321:6: (lv_operands_5_0= ruleCondition )
                    	    // InternalClassroomDsl.g:1322:7: lv_operands_5_0= ruleCondition
                    	    {

                    	    							newCompositeNode(grammarAccess.getAllOfAccess().getOperandsConditionParserRuleCall_3_1_1_0());
                    	    						
                    	    pushFollow(FOLLOW_35);
                    	    lv_operands_5_0=ruleCondition();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getAllOfRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"operands",
                    	    								lv_operands_5_0,
                    	    								"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Condition");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop15;
                        }
                    } while (true);


                    }
                    break;

            }

            otherlv_6=(Token)match(input,38,FOLLOW_2); 

            			newLeafNode(otherlv_6, grammarAccess.getAllOfAccess().getRightParenthesisKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAllOf"


    // $ANTLR start "entryRuleComparison"
    // InternalClassroomDsl.g:1349:1: entryRuleComparison returns [EObject current=null] : iv_ruleComparison= ruleComparison EOF ;
    public final EObject entryRuleComparison() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleComparison = null;


        try {
            // InternalClassroomDsl.g:1349:51: (iv_ruleComparison= ruleComparison EOF )
            // InternalClassroomDsl.g:1350:2: iv_ruleComparison= ruleComparison EOF
            {
             newCompositeNode(grammarAccess.getComparisonRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleComparison=ruleComparison();

            state._fsp--;

             current =iv_ruleComparison; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleComparison"


    // $ANTLR start "ruleComparison"
    // InternalClassroomDsl.g:1356:1: ruleComparison returns [EObject current=null] : ( ( (lv_measurement_0_0= ruleSensorType ) ) ( (lv_operator_1_0= ruleOperator ) ) ( (lv_threshold_2_0= ruleThreshold ) ) ) ;
    public final EObject ruleComparison() throws RecognitionException {
        EObject current = null;

        Enumerator lv_measurement_0_0 = null;

        Enumerator lv_operator_1_0 = null;

        EObject lv_threshold_2_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1362:2: ( ( ( (lv_measurement_0_0= ruleSensorType ) ) ( (lv_operator_1_0= ruleOperator ) ) ( (lv_threshold_2_0= ruleThreshold ) ) ) )
            // InternalClassroomDsl.g:1363:2: ( ( (lv_measurement_0_0= ruleSensorType ) ) ( (lv_operator_1_0= ruleOperator ) ) ( (lv_threshold_2_0= ruleThreshold ) ) )
            {
            // InternalClassroomDsl.g:1363:2: ( ( (lv_measurement_0_0= ruleSensorType ) ) ( (lv_operator_1_0= ruleOperator ) ) ( (lv_threshold_2_0= ruleThreshold ) ) )
            // InternalClassroomDsl.g:1364:3: ( (lv_measurement_0_0= ruleSensorType ) ) ( (lv_operator_1_0= ruleOperator ) ) ( (lv_threshold_2_0= ruleThreshold ) )
            {
            // InternalClassroomDsl.g:1364:3: ( (lv_measurement_0_0= ruleSensorType ) )
            // InternalClassroomDsl.g:1365:4: (lv_measurement_0_0= ruleSensorType )
            {
            // InternalClassroomDsl.g:1365:4: (lv_measurement_0_0= ruleSensorType )
            // InternalClassroomDsl.g:1366:5: lv_measurement_0_0= ruleSensorType
            {

            					newCompositeNode(grammarAccess.getComparisonAccess().getMeasurementSensorTypeEnumRuleCall_0_0());
            				
            pushFollow(FOLLOW_36);
            lv_measurement_0_0=ruleSensorType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getComparisonRule());
            					}
            					set(
            						current,
            						"measurement",
            						lv_measurement_0_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.SensorType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:1383:3: ( (lv_operator_1_0= ruleOperator ) )
            // InternalClassroomDsl.g:1384:4: (lv_operator_1_0= ruleOperator )
            {
            // InternalClassroomDsl.g:1384:4: (lv_operator_1_0= ruleOperator )
            // InternalClassroomDsl.g:1385:5: lv_operator_1_0= ruleOperator
            {

            					newCompositeNode(grammarAccess.getComparisonAccess().getOperatorOperatorEnumRuleCall_1_0());
            				
            pushFollow(FOLLOW_9);
            lv_operator_1_0=ruleOperator();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getComparisonRule());
            					}
            					set(
            						current,
            						"operator",
            						lv_operator_1_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Operator");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:1402:3: ( (lv_threshold_2_0= ruleThreshold ) )
            // InternalClassroomDsl.g:1403:4: (lv_threshold_2_0= ruleThreshold )
            {
            // InternalClassroomDsl.g:1403:4: (lv_threshold_2_0= ruleThreshold )
            // InternalClassroomDsl.g:1404:5: lv_threshold_2_0= ruleThreshold
            {

            					newCompositeNode(grammarAccess.getComparisonAccess().getThresholdThresholdParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_2);
            lv_threshold_2_0=ruleThreshold();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getComparisonRule());
            					}
            					set(
            						current,
            						"threshold",
            						lv_threshold_2_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Threshold");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleComparison"


    // $ANTLR start "entryRuleThreshold"
    // InternalClassroomDsl.g:1425:1: entryRuleThreshold returns [EObject current=null] : iv_ruleThreshold= ruleThreshold EOF ;
    public final EObject entryRuleThreshold() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleThreshold = null;


        try {
            // InternalClassroomDsl.g:1425:50: (iv_ruleThreshold= ruleThreshold EOF )
            // InternalClassroomDsl.g:1426:2: iv_ruleThreshold= ruleThreshold EOF
            {
             newCompositeNode(grammarAccess.getThresholdRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleThreshold=ruleThreshold();

            state._fsp--;

             current =iv_ruleThreshold; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleThreshold"


    // $ANTLR start "ruleThreshold"
    // InternalClassroomDsl.g:1432:1: ruleThreshold returns [EObject current=null] : (this_CapacityFraction_0= ruleCapacityFraction | this_Absolute_1= ruleAbsolute ) ;
    public final EObject ruleThreshold() throws RecognitionException {
        EObject current = null;

        EObject this_CapacityFraction_0 = null;

        EObject this_Absolute_1 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1438:2: ( (this_CapacityFraction_0= ruleCapacityFraction | this_Absolute_1= ruleAbsolute ) )
            // InternalClassroomDsl.g:1439:2: (this_CapacityFraction_0= ruleCapacityFraction | this_Absolute_1= ruleAbsolute )
            {
            // InternalClassroomDsl.g:1439:2: (this_CapacityFraction_0= ruleCapacityFraction | this_Absolute_1= ruleAbsolute )
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==47) ) {
                int LA17_1 = input.LA(2);

                if ( (LA17_1==RULE_INT) ) {
                    switch ( input.LA(3) ) {
                    case 48:
                        {
                        int LA17_3 = input.LA(4);

                        if ( (LA17_3==RULE_INT) ) {
                            int LA17_6 = input.LA(5);

                            if ( (LA17_6==EOF||LA17_6==17||(LA17_6>=33 && LA17_6<=36)||LA17_6==38||LA17_6==40) ) {
                                alt17=2;
                            }
                            else if ( (LA17_6==41||LA17_6==49) ) {
                                alt17=1;
                            }
                            else {
                                NoViableAltException nvae =
                                    new NoViableAltException("", 17, 6, input);

                                throw nvae;
                            }
                        }
                        else {
                            NoViableAltException nvae =
                                new NoViableAltException("", 17, 3, input);

                            throw nvae;
                        }
                        }
                        break;
                    case EOF:
                    case 17:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 38:
                    case 40:
                        {
                        alt17=2;
                        }
                        break;
                    case 41:
                    case 49:
                        {
                        alt17=1;
                        }
                        break;
                    default:
                        NoViableAltException nvae =
                            new NoViableAltException("", 17, 2, input);

                        throw nvae;
                    }

                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 17, 1, input);

                    throw nvae;
                }
            }
            else if ( (LA17_0==RULE_INT) ) {
                switch ( input.LA(2) ) {
                case 48:
                    {
                    int LA17_3 = input.LA(3);

                    if ( (LA17_3==RULE_INT) ) {
                        int LA17_6 = input.LA(4);

                        if ( (LA17_6==EOF||LA17_6==17||(LA17_6>=33 && LA17_6<=36)||LA17_6==38||LA17_6==40) ) {
                            alt17=2;
                        }
                        else if ( (LA17_6==41||LA17_6==49) ) {
                            alt17=1;
                        }
                        else {
                            NoViableAltException nvae =
                                new NoViableAltException("", 17, 6, input);

                            throw nvae;
                        }
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 17, 3, input);

                        throw nvae;
                    }
                    }
                    break;
                case EOF:
                case 17:
                case 33:
                case 34:
                case 35:
                case 36:
                case 38:
                case 40:
                    {
                    alt17=2;
                    }
                    break;
                case 41:
                case 49:
                    {
                    alt17=1;
                    }
                    break;
                default:
                    NoViableAltException nvae =
                        new NoViableAltException("", 17, 2, input);

                    throw nvae;
                }

            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 17, 0, input);

                throw nvae;
            }
            switch (alt17) {
                case 1 :
                    // InternalClassroomDsl.g:1440:3: this_CapacityFraction_0= ruleCapacityFraction
                    {

                    			newCompositeNode(grammarAccess.getThresholdAccess().getCapacityFractionParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_CapacityFraction_0=ruleCapacityFraction();

                    state._fsp--;


                    			current = this_CapacityFraction_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:1449:3: this_Absolute_1= ruleAbsolute
                    {

                    			newCompositeNode(grammarAccess.getThresholdAccess().getAbsoluteParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_Absolute_1=ruleAbsolute();

                    state._fsp--;


                    			current = this_Absolute_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleThreshold"


    // $ANTLR start "entryRuleCapacityFraction"
    // InternalClassroomDsl.g:1461:1: entryRuleCapacityFraction returns [EObject current=null] : iv_ruleCapacityFraction= ruleCapacityFraction EOF ;
    public final EObject entryRuleCapacityFraction() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCapacityFraction = null;


        try {
            // InternalClassroomDsl.g:1461:57: (iv_ruleCapacityFraction= ruleCapacityFraction EOF )
            // InternalClassroomDsl.g:1462:2: iv_ruleCapacityFraction= ruleCapacityFraction EOF
            {
             newCompositeNode(grammarAccess.getCapacityFractionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCapacityFraction=ruleCapacityFraction();

            state._fsp--;

             current =iv_ruleCapacityFraction; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCapacityFraction"


    // $ANTLR start "ruleCapacityFraction"
    // InternalClassroomDsl.g:1468:1: ruleCapacityFraction returns [EObject current=null] : ( ( (lv_fraction_0_0= ruleFraction ) ) otherlv_1= 'of' otherlv_2= 'capacity' ) ;
    public final EObject ruleCapacityFraction() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_2=null;
        AntlrDatatypeRuleToken lv_fraction_0_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1474:2: ( ( ( (lv_fraction_0_0= ruleFraction ) ) otherlv_1= 'of' otherlv_2= 'capacity' ) )
            // InternalClassroomDsl.g:1475:2: ( ( (lv_fraction_0_0= ruleFraction ) ) otherlv_1= 'of' otherlv_2= 'capacity' )
            {
            // InternalClassroomDsl.g:1475:2: ( ( (lv_fraction_0_0= ruleFraction ) ) otherlv_1= 'of' otherlv_2= 'capacity' )
            // InternalClassroomDsl.g:1476:3: ( (lv_fraction_0_0= ruleFraction ) ) otherlv_1= 'of' otherlv_2= 'capacity'
            {
            // InternalClassroomDsl.g:1476:3: ( (lv_fraction_0_0= ruleFraction ) )
            // InternalClassroomDsl.g:1477:4: (lv_fraction_0_0= ruleFraction )
            {
            // InternalClassroomDsl.g:1477:4: (lv_fraction_0_0= ruleFraction )
            // InternalClassroomDsl.g:1478:5: lv_fraction_0_0= ruleFraction
            {

            					newCompositeNode(grammarAccess.getCapacityFractionAccess().getFractionFractionParserRuleCall_0_0());
            				
            pushFollow(FOLLOW_37);
            lv_fraction_0_0=ruleFraction();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getCapacityFractionRule());
            					}
            					set(
            						current,
            						"fraction",
            						lv_fraction_0_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Fraction");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_1=(Token)match(input,41,FOLLOW_8); 

            			newLeafNode(otherlv_1, grammarAccess.getCapacityFractionAccess().getOfKeyword_1());
            		
            otherlv_2=(Token)match(input,15,FOLLOW_2); 

            			newLeafNode(otherlv_2, grammarAccess.getCapacityFractionAccess().getCapacityKeyword_2());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCapacityFraction"


    // $ANTLR start "entryRuleAbsolute"
    // InternalClassroomDsl.g:1507:1: entryRuleAbsolute returns [EObject current=null] : iv_ruleAbsolute= ruleAbsolute EOF ;
    public final EObject entryRuleAbsolute() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAbsolute = null;


        try {
            // InternalClassroomDsl.g:1507:49: (iv_ruleAbsolute= ruleAbsolute EOF )
            // InternalClassroomDsl.g:1508:2: iv_ruleAbsolute= ruleAbsolute EOF
            {
             newCompositeNode(grammarAccess.getAbsoluteRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAbsolute=ruleAbsolute();

            state._fsp--;

             current =iv_ruleAbsolute; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAbsolute"


    // $ANTLR start "ruleAbsolute"
    // InternalClassroomDsl.g:1514:1: ruleAbsolute returns [EObject current=null] : ( (lv_value_0_0= ruleDecimal ) ) ;
    public final EObject ruleAbsolute() throws RecognitionException {
        EObject current = null;

        AntlrDatatypeRuleToken lv_value_0_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1520:2: ( ( (lv_value_0_0= ruleDecimal ) ) )
            // InternalClassroomDsl.g:1521:2: ( (lv_value_0_0= ruleDecimal ) )
            {
            // InternalClassroomDsl.g:1521:2: ( (lv_value_0_0= ruleDecimal ) )
            // InternalClassroomDsl.g:1522:3: (lv_value_0_0= ruleDecimal )
            {
            // InternalClassroomDsl.g:1522:3: (lv_value_0_0= ruleDecimal )
            // InternalClassroomDsl.g:1523:4: lv_value_0_0= ruleDecimal
            {

            				newCompositeNode(grammarAccess.getAbsoluteAccess().getValueDecimalParserRuleCall_0());
            			
            pushFollow(FOLLOW_2);
            lv_value_0_0=ruleDecimal();

            state._fsp--;


            				if (current==null) {
            					current = createModelElementForParent(grammarAccess.getAbsoluteRule());
            				}
            				set(
            					current,
            					"value",
            					lv_value_0_0,
            					"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Decimal");
            				afterParserOrEnumRuleCall();
            			

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAbsolute"


    // $ANTLR start "entryRuleAction"
    // InternalClassroomDsl.g:1543:1: entryRuleAction returns [EObject current=null] : iv_ruleAction= ruleAction EOF ;
    public final EObject entryRuleAction() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAction = null;


        try {
            // InternalClassroomDsl.g:1543:47: (iv_ruleAction= ruleAction EOF )
            // InternalClassroomDsl.g:1544:2: iv_ruleAction= ruleAction EOF
            {
             newCompositeNode(grammarAccess.getActionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAction=ruleAction();

            state._fsp--;

             current =iv_ruleAction; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAction"


    // $ANTLR start "ruleAction"
    // InternalClassroomDsl.g:1550:1: ruleAction returns [EObject current=null] : (this_TurnOn_0= ruleTurnOn | this_TurnOff_1= ruleTurnOff | this_SetMode_2= ruleSetMode | this_Notify_3= ruleNotify ) ;
    public final EObject ruleAction() throws RecognitionException {
        EObject current = null;

        EObject this_TurnOn_0 = null;

        EObject this_TurnOff_1 = null;

        EObject this_SetMode_2 = null;

        EObject this_Notify_3 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1556:2: ( (this_TurnOn_0= ruleTurnOn | this_TurnOff_1= ruleTurnOff | this_SetMode_2= ruleSetMode | this_Notify_3= ruleNotify ) )
            // InternalClassroomDsl.g:1557:2: (this_TurnOn_0= ruleTurnOn | this_TurnOff_1= ruleTurnOff | this_SetMode_2= ruleSetMode | this_Notify_3= ruleNotify )
            {
            // InternalClassroomDsl.g:1557:2: (this_TurnOn_0= ruleTurnOn | this_TurnOff_1= ruleTurnOff | this_SetMode_2= ruleSetMode | this_Notify_3= ruleNotify )
            int alt18=4;
            switch ( input.LA(1) ) {
            case 42:
                {
                int LA18_1 = input.LA(2);

                if ( (LA18_1==28) ) {
                    alt18=1;
                }
                else if ( (LA18_1==43) ) {
                    alt18=2;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 18, 1, input);

                    throw nvae;
                }
                }
                break;
            case 44:
                {
                alt18=3;
                }
                break;
            case 45:
                {
                alt18=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 18, 0, input);

                throw nvae;
            }

            switch (alt18) {
                case 1 :
                    // InternalClassroomDsl.g:1558:3: this_TurnOn_0= ruleTurnOn
                    {

                    			newCompositeNode(grammarAccess.getActionAccess().getTurnOnParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_TurnOn_0=ruleTurnOn();

                    state._fsp--;


                    			current = this_TurnOn_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:1567:3: this_TurnOff_1= ruleTurnOff
                    {

                    			newCompositeNode(grammarAccess.getActionAccess().getTurnOffParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_TurnOff_1=ruleTurnOff();

                    state._fsp--;


                    			current = this_TurnOff_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:1576:3: this_SetMode_2= ruleSetMode
                    {

                    			newCompositeNode(grammarAccess.getActionAccess().getSetModeParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_SetMode_2=ruleSetMode();

                    state._fsp--;


                    			current = this_SetMode_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalClassroomDsl.g:1585:3: this_Notify_3= ruleNotify
                    {

                    			newCompositeNode(grammarAccess.getActionAccess().getNotifyParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_Notify_3=ruleNotify();

                    state._fsp--;


                    			current = this_Notify_3;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAction"


    // $ANTLR start "entryRuleTurnOn"
    // InternalClassroomDsl.g:1597:1: entryRuleTurnOn returns [EObject current=null] : iv_ruleTurnOn= ruleTurnOn EOF ;
    public final EObject entryRuleTurnOn() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTurnOn = null;


        try {
            // InternalClassroomDsl.g:1597:47: (iv_ruleTurnOn= ruleTurnOn EOF )
            // InternalClassroomDsl.g:1598:2: iv_ruleTurnOn= ruleTurnOn EOF
            {
             newCompositeNode(grammarAccess.getTurnOnRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTurnOn=ruleTurnOn();

            state._fsp--;

             current =iv_ruleTurnOn; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleTurnOn"


    // $ANTLR start "ruleTurnOn"
    // InternalClassroomDsl.g:1604:1: ruleTurnOn returns [EObject current=null] : (otherlv_0= 'turn' otherlv_1= 'on' ( ( ruleDeviceRef ) ) ) ;
    public final EObject ruleTurnOn() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1610:2: ( (otherlv_0= 'turn' otherlv_1= 'on' ( ( ruleDeviceRef ) ) ) )
            // InternalClassroomDsl.g:1611:2: (otherlv_0= 'turn' otherlv_1= 'on' ( ( ruleDeviceRef ) ) )
            {
            // InternalClassroomDsl.g:1611:2: (otherlv_0= 'turn' otherlv_1= 'on' ( ( ruleDeviceRef ) ) )
            // InternalClassroomDsl.g:1612:3: otherlv_0= 'turn' otherlv_1= 'on' ( ( ruleDeviceRef ) )
            {
            otherlv_0=(Token)match(input,42,FOLLOW_20); 

            			newLeafNode(otherlv_0, grammarAccess.getTurnOnAccess().getTurnKeyword_0());
            		
            otherlv_1=(Token)match(input,28,FOLLOW_5); 

            			newLeafNode(otherlv_1, grammarAccess.getTurnOnAccess().getOnKeyword_1());
            		
            // InternalClassroomDsl.g:1620:3: ( ( ruleDeviceRef ) )
            // InternalClassroomDsl.g:1621:4: ( ruleDeviceRef )
            {
            // InternalClassroomDsl.g:1621:4: ( ruleDeviceRef )
            // InternalClassroomDsl.g:1622:5: ruleDeviceRef
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTurnOnRule());
            					}
            				

            					newCompositeNode(grammarAccess.getTurnOnAccess().getTargetEquipmentCrossReference_2_0());
            				
            pushFollow(FOLLOW_2);
            ruleDeviceRef();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTurnOn"


    // $ANTLR start "entryRuleTurnOff"
    // InternalClassroomDsl.g:1640:1: entryRuleTurnOff returns [EObject current=null] : iv_ruleTurnOff= ruleTurnOff EOF ;
    public final EObject entryRuleTurnOff() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTurnOff = null;


        try {
            // InternalClassroomDsl.g:1640:48: (iv_ruleTurnOff= ruleTurnOff EOF )
            // InternalClassroomDsl.g:1641:2: iv_ruleTurnOff= ruleTurnOff EOF
            {
             newCompositeNode(grammarAccess.getTurnOffRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTurnOff=ruleTurnOff();

            state._fsp--;

             current =iv_ruleTurnOff; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleTurnOff"


    // $ANTLR start "ruleTurnOff"
    // InternalClassroomDsl.g:1647:1: ruleTurnOff returns [EObject current=null] : (otherlv_0= 'turn' otherlv_1= 'off' ( ( ruleDeviceRef ) ) ) ;
    public final EObject ruleTurnOff() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1653:2: ( (otherlv_0= 'turn' otherlv_1= 'off' ( ( ruleDeviceRef ) ) ) )
            // InternalClassroomDsl.g:1654:2: (otherlv_0= 'turn' otherlv_1= 'off' ( ( ruleDeviceRef ) ) )
            {
            // InternalClassroomDsl.g:1654:2: (otherlv_0= 'turn' otherlv_1= 'off' ( ( ruleDeviceRef ) ) )
            // InternalClassroomDsl.g:1655:3: otherlv_0= 'turn' otherlv_1= 'off' ( ( ruleDeviceRef ) )
            {
            otherlv_0=(Token)match(input,42,FOLLOW_38); 

            			newLeafNode(otherlv_0, grammarAccess.getTurnOffAccess().getTurnKeyword_0());
            		
            otherlv_1=(Token)match(input,43,FOLLOW_5); 

            			newLeafNode(otherlv_1, grammarAccess.getTurnOffAccess().getOffKeyword_1());
            		
            // InternalClassroomDsl.g:1663:3: ( ( ruleDeviceRef ) )
            // InternalClassroomDsl.g:1664:4: ( ruleDeviceRef )
            {
            // InternalClassroomDsl.g:1664:4: ( ruleDeviceRef )
            // InternalClassroomDsl.g:1665:5: ruleDeviceRef
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTurnOffRule());
            					}
            				

            					newCompositeNode(grammarAccess.getTurnOffAccess().getTargetEquipmentCrossReference_2_0());
            				
            pushFollow(FOLLOW_2);
            ruleDeviceRef();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTurnOff"


    // $ANTLR start "entryRuleSetMode"
    // InternalClassroomDsl.g:1683:1: entryRuleSetMode returns [EObject current=null] : iv_ruleSetMode= ruleSetMode EOF ;
    public final EObject entryRuleSetMode() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSetMode = null;


        try {
            // InternalClassroomDsl.g:1683:48: (iv_ruleSetMode= ruleSetMode EOF )
            // InternalClassroomDsl.g:1684:2: iv_ruleSetMode= ruleSetMode EOF
            {
             newCompositeNode(grammarAccess.getSetModeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSetMode=ruleSetMode();

            state._fsp--;

             current =iv_ruleSetMode; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSetMode"


    // $ANTLR start "ruleSetMode"
    // InternalClassroomDsl.g:1690:1: ruleSetMode returns [EObject current=null] : (otherlv_0= 'set' ( ( ruleDeviceRef ) ) otherlv_2= 'mode' ( (lv_mode_3_0= ruleHvacMode ) ) ) ;
    public final EObject ruleSetMode() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Enumerator lv_mode_3_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1696:2: ( (otherlv_0= 'set' ( ( ruleDeviceRef ) ) otherlv_2= 'mode' ( (lv_mode_3_0= ruleHvacMode ) ) ) )
            // InternalClassroomDsl.g:1697:2: (otherlv_0= 'set' ( ( ruleDeviceRef ) ) otherlv_2= 'mode' ( (lv_mode_3_0= ruleHvacMode ) ) )
            {
            // InternalClassroomDsl.g:1697:2: (otherlv_0= 'set' ( ( ruleDeviceRef ) ) otherlv_2= 'mode' ( (lv_mode_3_0= ruleHvacMode ) ) )
            // InternalClassroomDsl.g:1698:3: otherlv_0= 'set' ( ( ruleDeviceRef ) ) otherlv_2= 'mode' ( (lv_mode_3_0= ruleHvacMode ) )
            {
            otherlv_0=(Token)match(input,44,FOLLOW_5); 

            			newLeafNode(otherlv_0, grammarAccess.getSetModeAccess().getSetKeyword_0());
            		
            // InternalClassroomDsl.g:1702:3: ( ( ruleDeviceRef ) )
            // InternalClassroomDsl.g:1703:4: ( ruleDeviceRef )
            {
            // InternalClassroomDsl.g:1703:4: ( ruleDeviceRef )
            // InternalClassroomDsl.g:1704:5: ruleDeviceRef
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSetModeRule());
            					}
            				

            					newCompositeNode(grammarAccess.getSetModeAccess().getTargetHvacCrossReference_1_0());
            				
            pushFollow(FOLLOW_39);
            ruleDeviceRef();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,22,FOLLOW_16); 

            			newLeafNode(otherlv_2, grammarAccess.getSetModeAccess().getModeKeyword_2());
            		
            // InternalClassroomDsl.g:1722:3: ( (lv_mode_3_0= ruleHvacMode ) )
            // InternalClassroomDsl.g:1723:4: (lv_mode_3_0= ruleHvacMode )
            {
            // InternalClassroomDsl.g:1723:4: (lv_mode_3_0= ruleHvacMode )
            // InternalClassroomDsl.g:1724:5: lv_mode_3_0= ruleHvacMode
            {

            					newCompositeNode(grammarAccess.getSetModeAccess().getModeHvacModeEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_2);
            lv_mode_3_0=ruleHvacMode();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSetModeRule());
            					}
            					set(
            						current,
            						"mode",
            						lv_mode_3_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.HvacMode");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSetMode"


    // $ANTLR start "entryRuleNotify"
    // InternalClassroomDsl.g:1745:1: entryRuleNotify returns [EObject current=null] : iv_ruleNotify= ruleNotify EOF ;
    public final EObject entryRuleNotify() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleNotify = null;


        try {
            // InternalClassroomDsl.g:1745:47: (iv_ruleNotify= ruleNotify EOF )
            // InternalClassroomDsl.g:1746:2: iv_ruleNotify= ruleNotify EOF
            {
             newCompositeNode(grammarAccess.getNotifyRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleNotify=ruleNotify();

            state._fsp--;

             current =iv_ruleNotify; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleNotify"


    // $ANTLR start "ruleNotify"
    // InternalClassroomDsl.g:1752:1: ruleNotify returns [EObject current=null] : (otherlv_0= 'notify' ( ( ruleServiceRef ) ) ( (lv_message_2_0= RULE_STRING ) ) ) ;
    public final EObject ruleNotify() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_message_2_0=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1758:2: ( (otherlv_0= 'notify' ( ( ruleServiceRef ) ) ( (lv_message_2_0= RULE_STRING ) ) ) )
            // InternalClassroomDsl.g:1759:2: (otherlv_0= 'notify' ( ( ruleServiceRef ) ) ( (lv_message_2_0= RULE_STRING ) ) )
            {
            // InternalClassroomDsl.g:1759:2: (otherlv_0= 'notify' ( ( ruleServiceRef ) ) ( (lv_message_2_0= RULE_STRING ) ) )
            // InternalClassroomDsl.g:1760:3: otherlv_0= 'notify' ( ( ruleServiceRef ) ) ( (lv_message_2_0= RULE_STRING ) )
            {
            otherlv_0=(Token)match(input,45,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getNotifyAccess().getNotifyKeyword_0());
            		
            // InternalClassroomDsl.g:1764:3: ( ( ruleServiceRef ) )
            // InternalClassroomDsl.g:1765:4: ( ruleServiceRef )
            {
            // InternalClassroomDsl.g:1765:4: ( ruleServiceRef )
            // InternalClassroomDsl.g:1766:5: ruleServiceRef
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getNotifyRule());
            					}
            				

            					newCompositeNode(grammarAccess.getNotifyAccess().getTargetNotificationServiceCrossReference_1_0());
            				
            pushFollow(FOLLOW_6);
            ruleServiceRef();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:1780:3: ( (lv_message_2_0= RULE_STRING ) )
            // InternalClassroomDsl.g:1781:4: (lv_message_2_0= RULE_STRING )
            {
            // InternalClassroomDsl.g:1781:4: (lv_message_2_0= RULE_STRING )
            // InternalClassroomDsl.g:1782:5: lv_message_2_0= RULE_STRING
            {
            lv_message_2_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_message_2_0, grammarAccess.getNotifyAccess().getMessageSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getNotifyRule());
            					}
            					setWithLastConsumed(
            						current,
            						"message",
            						lv_message_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleNotify"


    // $ANTLR start "entryRuleSimulation"
    // InternalClassroomDsl.g:1802:1: entryRuleSimulation returns [EObject current=null] : iv_ruleSimulation= ruleSimulation EOF ;
    public final EObject entryRuleSimulation() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSimulation = null;


        try {
            // InternalClassroomDsl.g:1802:51: (iv_ruleSimulation= ruleSimulation EOF )
            // InternalClassroomDsl.g:1803:2: iv_ruleSimulation= ruleSimulation EOF
            {
             newCompositeNode(grammarAccess.getSimulationRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSimulation=ruleSimulation();

            state._fsp--;

             current =iv_ruleSimulation; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSimulation"


    // $ANTLR start "ruleSimulation"
    // InternalClassroomDsl.g:1809:1: ruleSimulation returns [EObject current=null] : (otherlv_0= 'simulate' ( ( ruleIdent ) ) otherlv_2= 'from' ( (lv_startDay_3_0= ruleDay ) ) ( (lv_startMinute_4_0= ruleTime ) ) otherlv_5= 'for' ( (lv_durationMinutes_6_0= ruleDuration ) ) (otherlv_7= 'every' ( (lv_intervalMinutes_8_0= ruleDuration ) ) )? ) ;
    public final EObject ruleSimulation() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Enumerator lv_startDay_3_0 = null;

        AntlrDatatypeRuleToken lv_startMinute_4_0 = null;

        AntlrDatatypeRuleToken lv_durationMinutes_6_0 = null;

        AntlrDatatypeRuleToken lv_intervalMinutes_8_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1815:2: ( (otherlv_0= 'simulate' ( ( ruleIdent ) ) otherlv_2= 'from' ( (lv_startDay_3_0= ruleDay ) ) ( (lv_startMinute_4_0= ruleTime ) ) otherlv_5= 'for' ( (lv_durationMinutes_6_0= ruleDuration ) ) (otherlv_7= 'every' ( (lv_intervalMinutes_8_0= ruleDuration ) ) )? ) )
            // InternalClassroomDsl.g:1816:2: (otherlv_0= 'simulate' ( ( ruleIdent ) ) otherlv_2= 'from' ( (lv_startDay_3_0= ruleDay ) ) ( (lv_startMinute_4_0= ruleTime ) ) otherlv_5= 'for' ( (lv_durationMinutes_6_0= ruleDuration ) ) (otherlv_7= 'every' ( (lv_intervalMinutes_8_0= ruleDuration ) ) )? )
            {
            // InternalClassroomDsl.g:1816:2: (otherlv_0= 'simulate' ( ( ruleIdent ) ) otherlv_2= 'from' ( (lv_startDay_3_0= ruleDay ) ) ( (lv_startMinute_4_0= ruleTime ) ) otherlv_5= 'for' ( (lv_durationMinutes_6_0= ruleDuration ) ) (otherlv_7= 'every' ( (lv_intervalMinutes_8_0= ruleDuration ) ) )? )
            // InternalClassroomDsl.g:1817:3: otherlv_0= 'simulate' ( ( ruleIdent ) ) otherlv_2= 'from' ( (lv_startDay_3_0= ruleDay ) ) ( (lv_startMinute_4_0= ruleTime ) ) otherlv_5= 'for' ( (lv_durationMinutes_6_0= ruleDuration ) ) (otherlv_7= 'every' ( (lv_intervalMinutes_8_0= ruleDuration ) ) )?
            {
            otherlv_0=(Token)match(input,46,FOLLOW_5); 

            			newLeafNode(otherlv_0, grammarAccess.getSimulationAccess().getSimulateKeyword_0());
            		
            // InternalClassroomDsl.g:1821:3: ( ( ruleIdent ) )
            // InternalClassroomDsl.g:1822:4: ( ruleIdent )
            {
            // InternalClassroomDsl.g:1822:4: ( ruleIdent )
            // InternalClassroomDsl.g:1823:5: ruleIdent
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSimulationRule());
            					}
            				

            					newCompositeNode(grammarAccess.getSimulationAccess().getClassroomClassroomCrossReference_1_0());
            				
            pushFollow(FOLLOW_22);
            ruleIdent();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,29,FOLLOW_21); 

            			newLeafNode(otherlv_2, grammarAccess.getSimulationAccess().getFromKeyword_2());
            		
            // InternalClassroomDsl.g:1841:3: ( (lv_startDay_3_0= ruleDay ) )
            // InternalClassroomDsl.g:1842:4: (lv_startDay_3_0= ruleDay )
            {
            // InternalClassroomDsl.g:1842:4: (lv_startDay_3_0= ruleDay )
            // InternalClassroomDsl.g:1843:5: lv_startDay_3_0= ruleDay
            {

            					newCompositeNode(grammarAccess.getSimulationAccess().getStartDayDayEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_23);
            lv_startDay_3_0=ruleDay();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSimulationRule());
            					}
            					set(
            						current,
            						"startDay",
            						lv_startDay_3_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Day");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:1860:3: ( (lv_startMinute_4_0= ruleTime ) )
            // InternalClassroomDsl.g:1861:4: (lv_startMinute_4_0= ruleTime )
            {
            // InternalClassroomDsl.g:1861:4: (lv_startMinute_4_0= ruleTime )
            // InternalClassroomDsl.g:1862:5: lv_startMinute_4_0= ruleTime
            {

            					newCompositeNode(grammarAccess.getSimulationAccess().getStartMinuteTimeParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_40);
            lv_startMinute_4_0=ruleTime();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSimulationRule());
            					}
            					set(
            						current,
            						"startMinute",
            						lv_startMinute_4_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Time");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_5=(Token)match(input,36,FOLLOW_9); 

            			newLeafNode(otherlv_5, grammarAccess.getSimulationAccess().getForKeyword_5());
            		
            // InternalClassroomDsl.g:1883:3: ( (lv_durationMinutes_6_0= ruleDuration ) )
            // InternalClassroomDsl.g:1884:4: (lv_durationMinutes_6_0= ruleDuration )
            {
            // InternalClassroomDsl.g:1884:4: (lv_durationMinutes_6_0= ruleDuration )
            // InternalClassroomDsl.g:1885:5: lv_durationMinutes_6_0= ruleDuration
            {

            					newCompositeNode(grammarAccess.getSimulationAccess().getDurationMinutesDurationParserRuleCall_6_0());
            				
            pushFollow(FOLLOW_41);
            lv_durationMinutes_6_0=ruleDuration();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSimulationRule());
            					}
            					set(
            						current,
            						"durationMinutes",
            						lv_durationMinutes_6_0,
            						"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Duration");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:1902:3: (otherlv_7= 'every' ( (lv_intervalMinutes_8_0= ruleDuration ) ) )?
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( (LA19_0==24) ) {
                alt19=1;
            }
            switch (alt19) {
                case 1 :
                    // InternalClassroomDsl.g:1903:4: otherlv_7= 'every' ( (lv_intervalMinutes_8_0= ruleDuration ) )
                    {
                    otherlv_7=(Token)match(input,24,FOLLOW_9); 

                    				newLeafNode(otherlv_7, grammarAccess.getSimulationAccess().getEveryKeyword_7_0());
                    			
                    // InternalClassroomDsl.g:1907:4: ( (lv_intervalMinutes_8_0= ruleDuration ) )
                    // InternalClassroomDsl.g:1908:5: (lv_intervalMinutes_8_0= ruleDuration )
                    {
                    // InternalClassroomDsl.g:1908:5: (lv_intervalMinutes_8_0= ruleDuration )
                    // InternalClassroomDsl.g:1909:6: lv_intervalMinutes_8_0= ruleDuration
                    {

                    						newCompositeNode(grammarAccess.getSimulationAccess().getIntervalMinutesDurationParserRuleCall_7_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_intervalMinutes_8_0=ruleDuration();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getSimulationRule());
                    						}
                    						set(
                    							current,
                    							"intervalMinutes",
                    							lv_intervalMinutes_8_0,
                    							"edu.hacettepe.cmp453.group16.dsl.ClassroomDsl.Duration");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSimulation"


    // $ANTLR start "entryRuleIdent"
    // InternalClassroomDsl.g:1931:1: entryRuleIdent returns [String current=null] : iv_ruleIdent= ruleIdent EOF ;
    public final String entryRuleIdent() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleIdent = null;



        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens();

        try {
            // InternalClassroomDsl.g:1933:2: (iv_ruleIdent= ruleIdent EOF )
            // InternalClassroomDsl.g:1934:2: iv_ruleIdent= ruleIdent EOF
            {
             newCompositeNode(grammarAccess.getIdentRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleIdent=ruleIdent();

            state._fsp--;

             current =iv_ruleIdent.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "entryRuleIdent"


    // $ANTLR start "ruleIdent"
    // InternalClassroomDsl.g:1943:1: ruleIdent returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : ( ( (this_ID_0= RULE_ID | this_INT_1= RULE_INT )+ (kw= '-' (this_ID_3= RULE_ID | this_INT_4= RULE_INT )+ )* ) | this_STRING_5= RULE_STRING ) ;
    public final AntlrDatatypeRuleToken ruleIdent() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_ID_0=null;
        Token this_INT_1=null;
        Token kw=null;
        Token this_ID_3=null;
        Token this_INT_4=null;
        Token this_STRING_5=null;


        	enterRule();
        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens();

        try {
            // InternalClassroomDsl.g:1950:2: ( ( ( (this_ID_0= RULE_ID | this_INT_1= RULE_INT )+ (kw= '-' (this_ID_3= RULE_ID | this_INT_4= RULE_INT )+ )* ) | this_STRING_5= RULE_STRING ) )
            // InternalClassroomDsl.g:1951:2: ( ( (this_ID_0= RULE_ID | this_INT_1= RULE_INT )+ (kw= '-' (this_ID_3= RULE_ID | this_INT_4= RULE_INT )+ )* ) | this_STRING_5= RULE_STRING )
            {
            // InternalClassroomDsl.g:1951:2: ( ( (this_ID_0= RULE_ID | this_INT_1= RULE_INT )+ (kw= '-' (this_ID_3= RULE_ID | this_INT_4= RULE_INT )+ )* ) | this_STRING_5= RULE_STRING )
            int alt23=2;
            int LA23_0 = input.LA(1);

            if ( ((LA23_0>=RULE_ID && LA23_0<=RULE_INT)) ) {
                alt23=1;
            }
            else if ( (LA23_0==RULE_STRING) ) {
                alt23=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 23, 0, input);

                throw nvae;
            }
            switch (alt23) {
                case 1 :
                    // InternalClassroomDsl.g:1952:3: ( (this_ID_0= RULE_ID | this_INT_1= RULE_INT )+ (kw= '-' (this_ID_3= RULE_ID | this_INT_4= RULE_INT )+ )* )
                    {
                    // InternalClassroomDsl.g:1952:3: ( (this_ID_0= RULE_ID | this_INT_1= RULE_INT )+ (kw= '-' (this_ID_3= RULE_ID | this_INT_4= RULE_INT )+ )* )
                    // InternalClassroomDsl.g:1953:4: (this_ID_0= RULE_ID | this_INT_1= RULE_INT )+ (kw= '-' (this_ID_3= RULE_ID | this_INT_4= RULE_INT )+ )*
                    {
                    // InternalClassroomDsl.g:1953:4: (this_ID_0= RULE_ID | this_INT_1= RULE_INT )+
                    int cnt20=0;
                    loop20:
                    do {
                        int alt20=3;
                        int LA20_0 = input.LA(1);

                        if ( (LA20_0==RULE_ID) ) {
                            alt20=1;
                        }
                        else if ( (LA20_0==RULE_INT) ) {
                            alt20=2;
                        }


                        switch (alt20) {
                    	case 1 :
                    	    // InternalClassroomDsl.g:1954:5: this_ID_0= RULE_ID
                    	    {
                    	    this_ID_0=(Token)match(input,RULE_ID,FOLLOW_42); 

                    	    					current.merge(this_ID_0);
                    	    				

                    	    					newLeafNode(this_ID_0, grammarAccess.getIdentAccess().getIDTerminalRuleCall_0_0_0());
                    	    				

                    	    }
                    	    break;
                    	case 2 :
                    	    // InternalClassroomDsl.g:1962:5: this_INT_1= RULE_INT
                    	    {
                    	    this_INT_1=(Token)match(input,RULE_INT,FOLLOW_42); 

                    	    					current.merge(this_INT_1);
                    	    				

                    	    					newLeafNode(this_INT_1, grammarAccess.getIdentAccess().getINTTerminalRuleCall_0_0_1());
                    	    				

                    	    }
                    	    break;

                    	default :
                    	    if ( cnt20 >= 1 ) break loop20;
                                EarlyExitException eee =
                                    new EarlyExitException(20, input);
                                throw eee;
                        }
                        cnt20++;
                    } while (true);

                    // InternalClassroomDsl.g:1970:4: (kw= '-' (this_ID_3= RULE_ID | this_INT_4= RULE_INT )+ )*
                    loop22:
                    do {
                        int alt22=2;
                        int LA22_0 = input.LA(1);

                        if ( (LA22_0==47) ) {
                            alt22=1;
                        }


                        switch (alt22) {
                    	case 1 :
                    	    // InternalClassroomDsl.g:1971:5: kw= '-' (this_ID_3= RULE_ID | this_INT_4= RULE_INT )+
                    	    {
                    	    kw=(Token)match(input,47,FOLLOW_43); 

                    	    					current.merge(kw);
                    	    					newLeafNode(kw, grammarAccess.getIdentAccess().getHyphenMinusKeyword_0_1_0());
                    	    				
                    	    // InternalClassroomDsl.g:1976:5: (this_ID_3= RULE_ID | this_INT_4= RULE_INT )+
                    	    int cnt21=0;
                    	    loop21:
                    	    do {
                    	        int alt21=3;
                    	        int LA21_0 = input.LA(1);

                    	        if ( (LA21_0==RULE_ID) ) {
                    	            alt21=1;
                    	        }
                    	        else if ( (LA21_0==RULE_INT) ) {
                    	            alt21=2;
                    	        }


                    	        switch (alt21) {
                    	    	case 1 :
                    	    	    // InternalClassroomDsl.g:1977:6: this_ID_3= RULE_ID
                    	    	    {
                    	    	    this_ID_3=(Token)match(input,RULE_ID,FOLLOW_42); 

                    	    	    						current.merge(this_ID_3);
                    	    	    					

                    	    	    						newLeafNode(this_ID_3, grammarAccess.getIdentAccess().getIDTerminalRuleCall_0_1_1_0());
                    	    	    					

                    	    	    }
                    	    	    break;
                    	    	case 2 :
                    	    	    // InternalClassroomDsl.g:1985:6: this_INT_4= RULE_INT
                    	    	    {
                    	    	    this_INT_4=(Token)match(input,RULE_INT,FOLLOW_42); 

                    	    	    						current.merge(this_INT_4);
                    	    	    					

                    	    	    						newLeafNode(this_INT_4, grammarAccess.getIdentAccess().getINTTerminalRuleCall_0_1_1_1());
                    	    	    					

                    	    	    }
                    	    	    break;

                    	    	default :
                    	    	    if ( cnt21 >= 1 ) break loop21;
                    	                EarlyExitException eee =
                    	                    new EarlyExitException(21, input);
                    	                throw eee;
                    	        }
                    	        cnt21++;
                    	    } while (true);


                    	    }
                    	    break;

                    	default :
                    	    break loop22;
                        }
                    } while (true);


                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:1996:3: this_STRING_5= RULE_STRING
                    {
                    this_STRING_5=(Token)match(input,RULE_STRING,FOLLOW_2); 

                    			current.merge(this_STRING_5);
                    		

                    			newLeafNode(this_STRING_5, grammarAccess.getIdentAccess().getSTRINGTerminalRuleCall_1());
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "ruleIdent"


    // $ANTLR start "entryRuleDeviceRef"
    // InternalClassroomDsl.g:2010:1: entryRuleDeviceRef returns [String current=null] : iv_ruleDeviceRef= ruleDeviceRef EOF ;
    public final String entryRuleDeviceRef() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleDeviceRef = null;



        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens();

        try {
            // InternalClassroomDsl.g:2012:2: (iv_ruleDeviceRef= ruleDeviceRef EOF )
            // InternalClassroomDsl.g:2013:2: iv_ruleDeviceRef= ruleDeviceRef EOF
            {
             newCompositeNode(grammarAccess.getDeviceRefRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDeviceRef=ruleDeviceRef();

            state._fsp--;

             current =iv_ruleDeviceRef.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "entryRuleDeviceRef"


    // $ANTLR start "ruleDeviceRef"
    // InternalClassroomDsl.g:2022:1: ruleDeviceRef returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_Ident_0= ruleIdent (kw= '.' this_Ident_2= ruleIdent )? ) ;
    public final AntlrDatatypeRuleToken ruleDeviceRef() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        AntlrDatatypeRuleToken this_Ident_0 = null;

        AntlrDatatypeRuleToken this_Ident_2 = null;



        	enterRule();
        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens();

        try {
            // InternalClassroomDsl.g:2029:2: ( (this_Ident_0= ruleIdent (kw= '.' this_Ident_2= ruleIdent )? ) )
            // InternalClassroomDsl.g:2030:2: (this_Ident_0= ruleIdent (kw= '.' this_Ident_2= ruleIdent )? )
            {
            // InternalClassroomDsl.g:2030:2: (this_Ident_0= ruleIdent (kw= '.' this_Ident_2= ruleIdent )? )
            // InternalClassroomDsl.g:2031:3: this_Ident_0= ruleIdent (kw= '.' this_Ident_2= ruleIdent )?
            {

            			newCompositeNode(grammarAccess.getDeviceRefAccess().getIdentParserRuleCall_0());
            		
            pushFollow(FOLLOW_44);
            this_Ident_0=ruleIdent();

            state._fsp--;


            			current.merge(this_Ident_0);
            		

            			afterParserOrEnumRuleCall();
            		
            // InternalClassroomDsl.g:2041:3: (kw= '.' this_Ident_2= ruleIdent )?
            int alt24=2;
            int LA24_0 = input.LA(1);

            if ( (LA24_0==48) ) {
                alt24=1;
            }
            switch (alt24) {
                case 1 :
                    // InternalClassroomDsl.g:2042:4: kw= '.' this_Ident_2= ruleIdent
                    {
                    kw=(Token)match(input,48,FOLLOW_5); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getDeviceRefAccess().getFullStopKeyword_1_0());
                    			

                    				newCompositeNode(grammarAccess.getDeviceRefAccess().getIdentParserRuleCall_1_1());
                    			
                    pushFollow(FOLLOW_2);
                    this_Ident_2=ruleIdent();

                    state._fsp--;


                    				current.merge(this_Ident_2);
                    			

                    				afterParserOrEnumRuleCall();
                    			

                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "ruleDeviceRef"


    // $ANTLR start "entryRuleServiceRef"
    // InternalClassroomDsl.g:2065:1: entryRuleServiceRef returns [String current=null] : iv_ruleServiceRef= ruleServiceRef EOF ;
    public final String entryRuleServiceRef() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleServiceRef = null;


        try {
            // InternalClassroomDsl.g:2065:50: (iv_ruleServiceRef= ruleServiceRef EOF )
            // InternalClassroomDsl.g:2066:2: iv_ruleServiceRef= ruleServiceRef EOF
            {
             newCompositeNode(grammarAccess.getServiceRefRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleServiceRef=ruleServiceRef();

            state._fsp--;

             current =iv_ruleServiceRef.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleServiceRef"


    // $ANTLR start "ruleServiceRef"
    // InternalClassroomDsl.g:2072:1: ruleServiceRef returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : kw= 'service' ;
    public final AntlrDatatypeRuleToken ruleServiceRef() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:2078:2: (kw= 'service' )
            // InternalClassroomDsl.g:2079:2: kw= 'service'
            {
            kw=(Token)match(input,12,FOLLOW_2); 

            		current.merge(kw);
            		newLeafNode(kw, grammarAccess.getServiceRefAccess().getServiceKeyword());
            	

            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleServiceRef"


    // $ANTLR start "entryRuleSignedInt"
    // InternalClassroomDsl.g:2087:1: entryRuleSignedInt returns [String current=null] : iv_ruleSignedInt= ruleSignedInt EOF ;
    public final String entryRuleSignedInt() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleSignedInt = null;



        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens();

        try {
            // InternalClassroomDsl.g:2089:2: (iv_ruleSignedInt= ruleSignedInt EOF )
            // InternalClassroomDsl.g:2090:2: iv_ruleSignedInt= ruleSignedInt EOF
            {
             newCompositeNode(grammarAccess.getSignedIntRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSignedInt=ruleSignedInt();

            state._fsp--;

             current =iv_ruleSignedInt.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "entryRuleSignedInt"


    // $ANTLR start "ruleSignedInt"
    // InternalClassroomDsl.g:2099:1: ruleSignedInt returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : ( (kw= '-' )? this_INT_1= RULE_INT ) ;
    public final AntlrDatatypeRuleToken ruleSignedInt() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        Token this_INT_1=null;


        	enterRule();
        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens();

        try {
            // InternalClassroomDsl.g:2106:2: ( ( (kw= '-' )? this_INT_1= RULE_INT ) )
            // InternalClassroomDsl.g:2107:2: ( (kw= '-' )? this_INT_1= RULE_INT )
            {
            // InternalClassroomDsl.g:2107:2: ( (kw= '-' )? this_INT_1= RULE_INT )
            // InternalClassroomDsl.g:2108:3: (kw= '-' )? this_INT_1= RULE_INT
            {
            // InternalClassroomDsl.g:2108:3: (kw= '-' )?
            int alt25=2;
            int LA25_0 = input.LA(1);

            if ( (LA25_0==47) ) {
                alt25=1;
            }
            switch (alt25) {
                case 1 :
                    // InternalClassroomDsl.g:2109:4: kw= '-'
                    {
                    kw=(Token)match(input,47,FOLLOW_23); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getSignedIntAccess().getHyphenMinusKeyword_0());
                    			

                    }
                    break;

            }

            this_INT_1=(Token)match(input,RULE_INT,FOLLOW_2); 

            			current.merge(this_INT_1);
            		

            			newLeafNode(this_INT_1, grammarAccess.getSignedIntAccess().getINTTerminalRuleCall_1());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "ruleSignedInt"


    // $ANTLR start "entryRuleDecimal"
    // InternalClassroomDsl.g:2129:1: entryRuleDecimal returns [String current=null] : iv_ruleDecimal= ruleDecimal EOF ;
    public final String entryRuleDecimal() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleDecimal = null;



        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens();

        try {
            // InternalClassroomDsl.g:2131:2: (iv_ruleDecimal= ruleDecimal EOF )
            // InternalClassroomDsl.g:2132:2: iv_ruleDecimal= ruleDecimal EOF
            {
             newCompositeNode(grammarAccess.getDecimalRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDecimal=ruleDecimal();

            state._fsp--;

             current =iv_ruleDecimal.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "entryRuleDecimal"


    // $ANTLR start "ruleDecimal"
    // InternalClassroomDsl.g:2141:1: ruleDecimal returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? ) ;
    public final AntlrDatatypeRuleToken ruleDecimal() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        Token this_INT_1=null;
        Token this_INT_3=null;


        	enterRule();
        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens();

        try {
            // InternalClassroomDsl.g:2148:2: ( ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? ) )
            // InternalClassroomDsl.g:2149:2: ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? )
            {
            // InternalClassroomDsl.g:2149:2: ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? )
            // InternalClassroomDsl.g:2150:3: (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )?
            {
            // InternalClassroomDsl.g:2150:3: (kw= '-' )?
            int alt26=2;
            int LA26_0 = input.LA(1);

            if ( (LA26_0==47) ) {
                alt26=1;
            }
            switch (alt26) {
                case 1 :
                    // InternalClassroomDsl.g:2151:4: kw= '-'
                    {
                    kw=(Token)match(input,47,FOLLOW_23); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getDecimalAccess().getHyphenMinusKeyword_0());
                    			

                    }
                    break;

            }

            this_INT_1=(Token)match(input,RULE_INT,FOLLOW_44); 

            			current.merge(this_INT_1);
            		

            			newLeafNode(this_INT_1, grammarAccess.getDecimalAccess().getINTTerminalRuleCall_1());
            		
            // InternalClassroomDsl.g:2164:3: (kw= '.' this_INT_3= RULE_INT )?
            int alt27=2;
            int LA27_0 = input.LA(1);

            if ( (LA27_0==48) ) {
                alt27=1;
            }
            switch (alt27) {
                case 1 :
                    // InternalClassroomDsl.g:2165:4: kw= '.' this_INT_3= RULE_INT
                    {
                    kw=(Token)match(input,48,FOLLOW_23); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getDecimalAccess().getFullStopKeyword_2_0());
                    			
                    this_INT_3=(Token)match(input,RULE_INT,FOLLOW_2); 

                    				current.merge(this_INT_3);
                    			

                    				newLeafNode(this_INT_3, grammarAccess.getDecimalAccess().getINTTerminalRuleCall_2_1());
                    			

                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "ruleDecimal"


    // $ANTLR start "entryRuleFraction"
    // InternalClassroomDsl.g:2185:1: entryRuleFraction returns [String current=null] : iv_ruleFraction= ruleFraction EOF ;
    public final String entryRuleFraction() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleFraction = null;



        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens();

        try {
            // InternalClassroomDsl.g:2187:2: (iv_ruleFraction= ruleFraction EOF )
            // InternalClassroomDsl.g:2188:2: iv_ruleFraction= ruleFraction EOF
            {
             newCompositeNode(grammarAccess.getFractionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleFraction=ruleFraction();

            state._fsp--;

             current =iv_ruleFraction.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "entryRuleFraction"


    // $ANTLR start "ruleFraction"
    // InternalClassroomDsl.g:2197:1: ruleFraction returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? (kw= '%' )? ) ;
    public final AntlrDatatypeRuleToken ruleFraction() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        Token this_INT_1=null;
        Token this_INT_3=null;


        	enterRule();
        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens();

        try {
            // InternalClassroomDsl.g:2204:2: ( ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? (kw= '%' )? ) )
            // InternalClassroomDsl.g:2205:2: ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? (kw= '%' )? )
            {
            // InternalClassroomDsl.g:2205:2: ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? (kw= '%' )? )
            // InternalClassroomDsl.g:2206:3: (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? (kw= '%' )?
            {
            // InternalClassroomDsl.g:2206:3: (kw= '-' )?
            int alt28=2;
            int LA28_0 = input.LA(1);

            if ( (LA28_0==47) ) {
                alt28=1;
            }
            switch (alt28) {
                case 1 :
                    // InternalClassroomDsl.g:2207:4: kw= '-'
                    {
                    kw=(Token)match(input,47,FOLLOW_23); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getFractionAccess().getHyphenMinusKeyword_0());
                    			

                    }
                    break;

            }

            this_INT_1=(Token)match(input,RULE_INT,FOLLOW_45); 

            			current.merge(this_INT_1);
            		

            			newLeafNode(this_INT_1, grammarAccess.getFractionAccess().getINTTerminalRuleCall_1());
            		
            // InternalClassroomDsl.g:2220:3: (kw= '.' this_INT_3= RULE_INT )?
            int alt29=2;
            int LA29_0 = input.LA(1);

            if ( (LA29_0==48) ) {
                alt29=1;
            }
            switch (alt29) {
                case 1 :
                    // InternalClassroomDsl.g:2221:4: kw= '.' this_INT_3= RULE_INT
                    {
                    kw=(Token)match(input,48,FOLLOW_23); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getFractionAccess().getFullStopKeyword_2_0());
                    			
                    this_INT_3=(Token)match(input,RULE_INT,FOLLOW_46); 

                    				current.merge(this_INT_3);
                    			

                    				newLeafNode(this_INT_3, grammarAccess.getFractionAccess().getINTTerminalRuleCall_2_1());
                    			

                    }
                    break;

            }

            // InternalClassroomDsl.g:2234:3: (kw= '%' )?
            int alt30=2;
            int LA30_0 = input.LA(1);

            if ( (LA30_0==49) ) {
                alt30=1;
            }
            switch (alt30) {
                case 1 :
                    // InternalClassroomDsl.g:2235:4: kw= '%'
                    {
                    kw=(Token)match(input,49,FOLLOW_2); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getFractionAccess().getPercentSignKeyword_3());
                    			

                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "ruleFraction"


    // $ANTLR start "entryRuleTime"
    // InternalClassroomDsl.g:2248:1: entryRuleTime returns [String current=null] : iv_ruleTime= ruleTime EOF ;
    public final String entryRuleTime() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleTime = null;



        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens();

        try {
            // InternalClassroomDsl.g:2250:2: (iv_ruleTime= ruleTime EOF )
            // InternalClassroomDsl.g:2251:2: iv_ruleTime= ruleTime EOF
            {
             newCompositeNode(grammarAccess.getTimeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTime=ruleTime();

            state._fsp--;

             current =iv_ruleTime.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "entryRuleTime"


    // $ANTLR start "ruleTime"
    // InternalClassroomDsl.g:2260:1: ruleTime returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_INT_0= RULE_INT kw= ':' this_INT_2= RULE_INT ) ;
    public final AntlrDatatypeRuleToken ruleTime() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_INT_0=null;
        Token kw=null;
        Token this_INT_2=null;


        	enterRule();
        	HiddenTokens myHiddenTokenState = ((XtextTokenStream)input).setHiddenTokens();

        try {
            // InternalClassroomDsl.g:2267:2: ( (this_INT_0= RULE_INT kw= ':' this_INT_2= RULE_INT ) )
            // InternalClassroomDsl.g:2268:2: (this_INT_0= RULE_INT kw= ':' this_INT_2= RULE_INT )
            {
            // InternalClassroomDsl.g:2268:2: (this_INT_0= RULE_INT kw= ':' this_INT_2= RULE_INT )
            // InternalClassroomDsl.g:2269:3: this_INT_0= RULE_INT kw= ':' this_INT_2= RULE_INT
            {
            this_INT_0=(Token)match(input,RULE_INT,FOLLOW_47); 

            			current.merge(this_INT_0);
            		

            			newLeafNode(this_INT_0, grammarAccess.getTimeAccess().getINTTerminalRuleCall_0());
            		
            kw=(Token)match(input,50,FOLLOW_23); 

            			current.merge(kw);
            			newLeafNode(kw, grammarAccess.getTimeAccess().getColonKeyword_1());
            		
            this_INT_2=(Token)match(input,RULE_INT,FOLLOW_2); 

            			current.merge(this_INT_2);
            		

            			newLeafNode(this_INT_2, grammarAccess.getTimeAccess().getINTTerminalRuleCall_2());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {

            	myHiddenTokenState.restore();

        }
        return current;
    }
    // $ANTLR end "ruleTime"


    // $ANTLR start "entryRuleDuration"
    // InternalClassroomDsl.g:2295:1: entryRuleDuration returns [String current=null] : iv_ruleDuration= ruleDuration EOF ;
    public final String entryRuleDuration() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleDuration = null;


        try {
            // InternalClassroomDsl.g:2295:48: (iv_ruleDuration= ruleDuration EOF )
            // InternalClassroomDsl.g:2296:2: iv_ruleDuration= ruleDuration EOF
            {
             newCompositeNode(grammarAccess.getDurationRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDuration=ruleDuration();

            state._fsp--;

             current =iv_ruleDuration.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleDuration"


    // $ANTLR start "ruleDuration"
    // InternalClassroomDsl.g:2302:1: ruleDuration returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_SignedInt_0= ruleSignedInt (kw= 'min' | kw= 'minute' | kw= 'minutes' | kw= 'hour' | kw= 'hours' )? ) ;
    public final AntlrDatatypeRuleToken ruleDuration() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        AntlrDatatypeRuleToken this_SignedInt_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:2308:2: ( (this_SignedInt_0= ruleSignedInt (kw= 'min' | kw= 'minute' | kw= 'minutes' | kw= 'hour' | kw= 'hours' )? ) )
            // InternalClassroomDsl.g:2309:2: (this_SignedInt_0= ruleSignedInt (kw= 'min' | kw= 'minute' | kw= 'minutes' | kw= 'hour' | kw= 'hours' )? )
            {
            // InternalClassroomDsl.g:2309:2: (this_SignedInt_0= ruleSignedInt (kw= 'min' | kw= 'minute' | kw= 'minutes' | kw= 'hour' | kw= 'hours' )? )
            // InternalClassroomDsl.g:2310:3: this_SignedInt_0= ruleSignedInt (kw= 'min' | kw= 'minute' | kw= 'minutes' | kw= 'hour' | kw= 'hours' )?
            {

            			newCompositeNode(grammarAccess.getDurationAccess().getSignedIntParserRuleCall_0());
            		
            pushFollow(FOLLOW_48);
            this_SignedInt_0=ruleSignedInt();

            state._fsp--;


            			current.merge(this_SignedInt_0);
            		

            			afterParserOrEnumRuleCall();
            		
            // InternalClassroomDsl.g:2320:3: (kw= 'min' | kw= 'minute' | kw= 'minutes' | kw= 'hour' | kw= 'hours' )?
            int alt31=6;
            switch ( input.LA(1) ) {
                case 51:
                    {
                    alt31=1;
                    }
                    break;
                case 52:
                    {
                    alt31=2;
                    }
                    break;
                case 53:
                    {
                    alt31=3;
                    }
                    break;
                case 54:
                    {
                    alt31=4;
                    }
                    break;
                case 55:
                    {
                    alt31=5;
                    }
                    break;
            }

            switch (alt31) {
                case 1 :
                    // InternalClassroomDsl.g:2321:4: kw= 'min'
                    {
                    kw=(Token)match(input,51,FOLLOW_2); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getDurationAccess().getMinKeyword_1_0());
                    			

                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:2327:4: kw= 'minute'
                    {
                    kw=(Token)match(input,52,FOLLOW_2); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getDurationAccess().getMinuteKeyword_1_1());
                    			

                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:2333:4: kw= 'minutes'
                    {
                    kw=(Token)match(input,53,FOLLOW_2); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getDurationAccess().getMinutesKeyword_1_2());
                    			

                    }
                    break;
                case 4 :
                    // InternalClassroomDsl.g:2339:4: kw= 'hour'
                    {
                    kw=(Token)match(input,54,FOLLOW_2); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getDurationAccess().getHourKeyword_1_3());
                    			

                    }
                    break;
                case 5 :
                    // InternalClassroomDsl.g:2345:4: kw= 'hours'
                    {
                    kw=(Token)match(input,55,FOLLOW_2); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getDurationAccess().getHoursKeyword_1_4());
                    			

                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDuration"


    // $ANTLR start "ruleEquipmentState"
    // InternalClassroomDsl.g:2355:1: ruleEquipmentState returns [Enumerator current=null] : ( (enumLiteral_0= 'on' ) | (enumLiteral_1= 'off' ) ) ;
    public final Enumerator ruleEquipmentState() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:2361:2: ( ( (enumLiteral_0= 'on' ) | (enumLiteral_1= 'off' ) ) )
            // InternalClassroomDsl.g:2362:2: ( (enumLiteral_0= 'on' ) | (enumLiteral_1= 'off' ) )
            {
            // InternalClassroomDsl.g:2362:2: ( (enumLiteral_0= 'on' ) | (enumLiteral_1= 'off' ) )
            int alt32=2;
            int LA32_0 = input.LA(1);

            if ( (LA32_0==28) ) {
                alt32=1;
            }
            else if ( (LA32_0==43) ) {
                alt32=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 32, 0, input);

                throw nvae;
            }
            switch (alt32) {
                case 1 :
                    // InternalClassroomDsl.g:2363:3: (enumLiteral_0= 'on' )
                    {
                    // InternalClassroomDsl.g:2363:3: (enumLiteral_0= 'on' )
                    // InternalClassroomDsl.g:2364:4: enumLiteral_0= 'on'
                    {
                    enumLiteral_0=(Token)match(input,28,FOLLOW_2); 

                    				current = grammarAccess.getEquipmentStateAccess().getACTIVEEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getEquipmentStateAccess().getACTIVEEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:2371:3: (enumLiteral_1= 'off' )
                    {
                    // InternalClassroomDsl.g:2371:3: (enumLiteral_1= 'off' )
                    // InternalClassroomDsl.g:2372:4: enumLiteral_1= 'off'
                    {
                    enumLiteral_1=(Token)match(input,43,FOLLOW_2); 

                    				current = grammarAccess.getEquipmentStateAccess().getINACTIVEEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getEquipmentStateAccess().getINACTIVEEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEquipmentState"


    // $ANTLR start "ruleHvacMode"
    // InternalClassroomDsl.g:2382:1: ruleHvacMode returns [Enumerator current=null] : ( (enumLiteral_0= 'off' ) | (enumLiteral_1= 'heating' ) | (enumLiteral_2= 'cooling' ) | (enumLiteral_3= 'automatic' ) ) ;
    public final Enumerator ruleHvacMode() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:2388:2: ( ( (enumLiteral_0= 'off' ) | (enumLiteral_1= 'heating' ) | (enumLiteral_2= 'cooling' ) | (enumLiteral_3= 'automatic' ) ) )
            // InternalClassroomDsl.g:2389:2: ( (enumLiteral_0= 'off' ) | (enumLiteral_1= 'heating' ) | (enumLiteral_2= 'cooling' ) | (enumLiteral_3= 'automatic' ) )
            {
            // InternalClassroomDsl.g:2389:2: ( (enumLiteral_0= 'off' ) | (enumLiteral_1= 'heating' ) | (enumLiteral_2= 'cooling' ) | (enumLiteral_3= 'automatic' ) )
            int alt33=4;
            switch ( input.LA(1) ) {
            case 43:
                {
                alt33=1;
                }
                break;
            case 56:
                {
                alt33=2;
                }
                break;
            case 57:
                {
                alt33=3;
                }
                break;
            case 58:
                {
                alt33=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 33, 0, input);

                throw nvae;
            }

            switch (alt33) {
                case 1 :
                    // InternalClassroomDsl.g:2390:3: (enumLiteral_0= 'off' )
                    {
                    // InternalClassroomDsl.g:2390:3: (enumLiteral_0= 'off' )
                    // InternalClassroomDsl.g:2391:4: enumLiteral_0= 'off'
                    {
                    enumLiteral_0=(Token)match(input,43,FOLLOW_2); 

                    				current = grammarAccess.getHvacModeAccess().getOFFEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getHvacModeAccess().getOFFEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:2398:3: (enumLiteral_1= 'heating' )
                    {
                    // InternalClassroomDsl.g:2398:3: (enumLiteral_1= 'heating' )
                    // InternalClassroomDsl.g:2399:4: enumLiteral_1= 'heating'
                    {
                    enumLiteral_1=(Token)match(input,56,FOLLOW_2); 

                    				current = grammarAccess.getHvacModeAccess().getHEATINGEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getHvacModeAccess().getHEATINGEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:2406:3: (enumLiteral_2= 'cooling' )
                    {
                    // InternalClassroomDsl.g:2406:3: (enumLiteral_2= 'cooling' )
                    // InternalClassroomDsl.g:2407:4: enumLiteral_2= 'cooling'
                    {
                    enumLiteral_2=(Token)match(input,57,FOLLOW_2); 

                    				current = grammarAccess.getHvacModeAccess().getCOOLINGEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getHvacModeAccess().getCOOLINGEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalClassroomDsl.g:2414:3: (enumLiteral_3= 'automatic' )
                    {
                    // InternalClassroomDsl.g:2414:3: (enumLiteral_3= 'automatic' )
                    // InternalClassroomDsl.g:2415:4: enumLiteral_3= 'automatic'
                    {
                    enumLiteral_3=(Token)match(input,58,FOLLOW_2); 

                    				current = grammarAccess.getHvacModeAccess().getAUTOMATICEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getHvacModeAccess().getAUTOMATICEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleHvacMode"


    // $ANTLR start "ruleSensorType"
    // InternalClassroomDsl.g:2425:1: ruleSensorType returns [Enumerator current=null] : ( (enumLiteral_0= 'occupancy' ) | (enumLiteral_1= 'temperature' ) | (enumLiteral_2= 'illuminance' ) ) ;
    public final Enumerator ruleSensorType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:2431:2: ( ( (enumLiteral_0= 'occupancy' ) | (enumLiteral_1= 'temperature' ) | (enumLiteral_2= 'illuminance' ) ) )
            // InternalClassroomDsl.g:2432:2: ( (enumLiteral_0= 'occupancy' ) | (enumLiteral_1= 'temperature' ) | (enumLiteral_2= 'illuminance' ) )
            {
            // InternalClassroomDsl.g:2432:2: ( (enumLiteral_0= 'occupancy' ) | (enumLiteral_1= 'temperature' ) | (enumLiteral_2= 'illuminance' ) )
            int alt34=3;
            switch ( input.LA(1) ) {
            case 59:
                {
                alt34=1;
                }
                break;
            case 60:
                {
                alt34=2;
                }
                break;
            case 61:
                {
                alt34=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 34, 0, input);

                throw nvae;
            }

            switch (alt34) {
                case 1 :
                    // InternalClassroomDsl.g:2433:3: (enumLiteral_0= 'occupancy' )
                    {
                    // InternalClassroomDsl.g:2433:3: (enumLiteral_0= 'occupancy' )
                    // InternalClassroomDsl.g:2434:4: enumLiteral_0= 'occupancy'
                    {
                    enumLiteral_0=(Token)match(input,59,FOLLOW_2); 

                    				current = grammarAccess.getSensorTypeAccess().getOCCUPANCYEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getSensorTypeAccess().getOCCUPANCYEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:2441:3: (enumLiteral_1= 'temperature' )
                    {
                    // InternalClassroomDsl.g:2441:3: (enumLiteral_1= 'temperature' )
                    // InternalClassroomDsl.g:2442:4: enumLiteral_1= 'temperature'
                    {
                    enumLiteral_1=(Token)match(input,60,FOLLOW_2); 

                    				current = grammarAccess.getSensorTypeAccess().getTEMPERATUREEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getSensorTypeAccess().getTEMPERATUREEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:2449:3: (enumLiteral_2= 'illuminance' )
                    {
                    // InternalClassroomDsl.g:2449:3: (enumLiteral_2= 'illuminance' )
                    // InternalClassroomDsl.g:2450:4: enumLiteral_2= 'illuminance'
                    {
                    enumLiteral_2=(Token)match(input,61,FOLLOW_2); 

                    				current = grammarAccess.getSensorTypeAccess().getILLUMINANCEEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getSensorTypeAccess().getILLUMINANCEEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSensorType"


    // $ANTLR start "ruleDay"
    // InternalClassroomDsl.g:2460:1: ruleDay returns [Enumerator current=null] : ( (enumLiteral_0= 'Monday' ) | (enumLiteral_1= 'Tuesday' ) | (enumLiteral_2= 'Wednesday' ) | (enumLiteral_3= 'Thursday' ) | (enumLiteral_4= 'Friday' ) | (enumLiteral_5= 'Saturday' ) | (enumLiteral_6= 'Sunday' ) ) ;
    public final Enumerator ruleDay() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;
        Token enumLiteral_5=null;
        Token enumLiteral_6=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:2466:2: ( ( (enumLiteral_0= 'Monday' ) | (enumLiteral_1= 'Tuesday' ) | (enumLiteral_2= 'Wednesday' ) | (enumLiteral_3= 'Thursday' ) | (enumLiteral_4= 'Friday' ) | (enumLiteral_5= 'Saturday' ) | (enumLiteral_6= 'Sunday' ) ) )
            // InternalClassroomDsl.g:2467:2: ( (enumLiteral_0= 'Monday' ) | (enumLiteral_1= 'Tuesday' ) | (enumLiteral_2= 'Wednesday' ) | (enumLiteral_3= 'Thursday' ) | (enumLiteral_4= 'Friday' ) | (enumLiteral_5= 'Saturday' ) | (enumLiteral_6= 'Sunday' ) )
            {
            // InternalClassroomDsl.g:2467:2: ( (enumLiteral_0= 'Monday' ) | (enumLiteral_1= 'Tuesday' ) | (enumLiteral_2= 'Wednesday' ) | (enumLiteral_3= 'Thursday' ) | (enumLiteral_4= 'Friday' ) | (enumLiteral_5= 'Saturday' ) | (enumLiteral_6= 'Sunday' ) )
            int alt35=7;
            switch ( input.LA(1) ) {
            case 62:
                {
                alt35=1;
                }
                break;
            case 63:
                {
                alt35=2;
                }
                break;
            case 64:
                {
                alt35=3;
                }
                break;
            case 65:
                {
                alt35=4;
                }
                break;
            case 66:
                {
                alt35=5;
                }
                break;
            case 67:
                {
                alt35=6;
                }
                break;
            case 68:
                {
                alt35=7;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 35, 0, input);

                throw nvae;
            }

            switch (alt35) {
                case 1 :
                    // InternalClassroomDsl.g:2468:3: (enumLiteral_0= 'Monday' )
                    {
                    // InternalClassroomDsl.g:2468:3: (enumLiteral_0= 'Monday' )
                    // InternalClassroomDsl.g:2469:4: enumLiteral_0= 'Monday'
                    {
                    enumLiteral_0=(Token)match(input,62,FOLLOW_2); 

                    				current = grammarAccess.getDayAccess().getMONDAYEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getDayAccess().getMONDAYEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:2476:3: (enumLiteral_1= 'Tuesday' )
                    {
                    // InternalClassroomDsl.g:2476:3: (enumLiteral_1= 'Tuesday' )
                    // InternalClassroomDsl.g:2477:4: enumLiteral_1= 'Tuesday'
                    {
                    enumLiteral_1=(Token)match(input,63,FOLLOW_2); 

                    				current = grammarAccess.getDayAccess().getTUESDAYEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getDayAccess().getTUESDAYEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:2484:3: (enumLiteral_2= 'Wednesday' )
                    {
                    // InternalClassroomDsl.g:2484:3: (enumLiteral_2= 'Wednesday' )
                    // InternalClassroomDsl.g:2485:4: enumLiteral_2= 'Wednesday'
                    {
                    enumLiteral_2=(Token)match(input,64,FOLLOW_2); 

                    				current = grammarAccess.getDayAccess().getWEDNESDAYEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getDayAccess().getWEDNESDAYEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalClassroomDsl.g:2492:3: (enumLiteral_3= 'Thursday' )
                    {
                    // InternalClassroomDsl.g:2492:3: (enumLiteral_3= 'Thursday' )
                    // InternalClassroomDsl.g:2493:4: enumLiteral_3= 'Thursday'
                    {
                    enumLiteral_3=(Token)match(input,65,FOLLOW_2); 

                    				current = grammarAccess.getDayAccess().getTHURSDAYEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getDayAccess().getTHURSDAYEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;
                case 5 :
                    // InternalClassroomDsl.g:2500:3: (enumLiteral_4= 'Friday' )
                    {
                    // InternalClassroomDsl.g:2500:3: (enumLiteral_4= 'Friday' )
                    // InternalClassroomDsl.g:2501:4: enumLiteral_4= 'Friday'
                    {
                    enumLiteral_4=(Token)match(input,66,FOLLOW_2); 

                    				current = grammarAccess.getDayAccess().getFRIDAYEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_4, grammarAccess.getDayAccess().getFRIDAYEnumLiteralDeclaration_4());
                    			

                    }


                    }
                    break;
                case 6 :
                    // InternalClassroomDsl.g:2508:3: (enumLiteral_5= 'Saturday' )
                    {
                    // InternalClassroomDsl.g:2508:3: (enumLiteral_5= 'Saturday' )
                    // InternalClassroomDsl.g:2509:4: enumLiteral_5= 'Saturday'
                    {
                    enumLiteral_5=(Token)match(input,67,FOLLOW_2); 

                    				current = grammarAccess.getDayAccess().getSATURDAYEnumLiteralDeclaration_5().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_5, grammarAccess.getDayAccess().getSATURDAYEnumLiteralDeclaration_5());
                    			

                    }


                    }
                    break;
                case 7 :
                    // InternalClassroomDsl.g:2516:3: (enumLiteral_6= 'Sunday' )
                    {
                    // InternalClassroomDsl.g:2516:3: (enumLiteral_6= 'Sunday' )
                    // InternalClassroomDsl.g:2517:4: enumLiteral_6= 'Sunday'
                    {
                    enumLiteral_6=(Token)match(input,68,FOLLOW_2); 

                    				current = grammarAccess.getDayAccess().getSUNDAYEnumLiteralDeclaration_6().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_6, grammarAccess.getDayAccess().getSUNDAYEnumLiteralDeclaration_6());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDay"


    // $ANTLR start "ruleOperator"
    // InternalClassroomDsl.g:2527:1: ruleOperator returns [Enumerator current=null] : ( (enumLiteral_0= '=' ) | (enumLiteral_1= '>' ) | (enumLiteral_2= '<' ) ) ;
    public final Enumerator ruleOperator() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:2533:2: ( ( (enumLiteral_0= '=' ) | (enumLiteral_1= '>' ) | (enumLiteral_2= '<' ) ) )
            // InternalClassroomDsl.g:2534:2: ( (enumLiteral_0= '=' ) | (enumLiteral_1= '>' ) | (enumLiteral_2= '<' ) )
            {
            // InternalClassroomDsl.g:2534:2: ( (enumLiteral_0= '=' ) | (enumLiteral_1= '>' ) | (enumLiteral_2= '<' ) )
            int alt36=3;
            switch ( input.LA(1) ) {
            case 69:
                {
                alt36=1;
                }
                break;
            case 70:
                {
                alt36=2;
                }
                break;
            case 71:
                {
                alt36=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 36, 0, input);

                throw nvae;
            }

            switch (alt36) {
                case 1 :
                    // InternalClassroomDsl.g:2535:3: (enumLiteral_0= '=' )
                    {
                    // InternalClassroomDsl.g:2535:3: (enumLiteral_0= '=' )
                    // InternalClassroomDsl.g:2536:4: enumLiteral_0= '='
                    {
                    enumLiteral_0=(Token)match(input,69,FOLLOW_2); 

                    				current = grammarAccess.getOperatorAccess().getEQUALEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getOperatorAccess().getEQUALEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:2543:3: (enumLiteral_1= '>' )
                    {
                    // InternalClassroomDsl.g:2543:3: (enumLiteral_1= '>' )
                    // InternalClassroomDsl.g:2544:4: enumLiteral_1= '>'
                    {
                    enumLiteral_1=(Token)match(input,70,FOLLOW_2); 

                    				current = grammarAccess.getOperatorAccess().getGREATER_THANEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getOperatorAccess().getGREATER_THANEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:2551:3: (enumLiteral_2= '<' )
                    {
                    // InternalClassroomDsl.g:2551:3: (enumLiteral_2= '<' )
                    // InternalClassroomDsl.g:2552:4: enumLiteral_2= '<'
                    {
                    enumLiteral_2=(Token)match(input,71,FOLLOW_2); 

                    				current = grammarAccess.getOperatorAccess().getLESS_THANEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getOperatorAccess().getLESS_THANEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleOperator"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000400082002002L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000000070L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000800000000040L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x3800000008360000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000080002L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000080010000000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000480002L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000400002L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0700080000000000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0xC000000000000000L,0x000000000000001FL});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000600020000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x380000A000000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000340000000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000400020000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000000800000002L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000001000000002L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000004000000000L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x0000002000000000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x380000E000000000L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x0000014000000000L});
    public static final BitSet FOLLOW_36 = new BitSet(new long[]{0x0000000000000000L,0x00000000000000E0L});
    public static final BitSet FOLLOW_37 = new BitSet(new long[]{0x0000020000000000L});
    public static final BitSet FOLLOW_38 = new BitSet(new long[]{0x0000080000000000L});
    public static final BitSet FOLLOW_39 = new BitSet(new long[]{0x0000000000400000L});
    public static final BitSet FOLLOW_40 = new BitSet(new long[]{0x0000001000000000L});
    public static final BitSet FOLLOW_41 = new BitSet(new long[]{0x0000000001000002L});
    public static final BitSet FOLLOW_42 = new BitSet(new long[]{0x0000800000000062L});
    public static final BitSet FOLLOW_43 = new BitSet(new long[]{0x0000000000000060L});
    public static final BitSet FOLLOW_44 = new BitSet(new long[]{0x0001000000000002L});
    public static final BitSet FOLLOW_45 = new BitSet(new long[]{0x0003000000000002L});
    public static final BitSet FOLLOW_46 = new BitSet(new long[]{0x0002000000000002L});
    public static final BitSet FOLLOW_47 = new BitSet(new long[]{0x0004000000000000L});
    public static final BitSet FOLLOW_48 = new BitSet(new long[]{0x00F8000000000002L});

}
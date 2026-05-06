// Generated from WeirdCalc1.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class WeirdCalc1Parser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		PRINT=1, SEMI=2, EQUALS=3, LPAREN=4, RPAREN=5, HASH=6, AT=7, TILDE=8, 
		DOLLAR=9, MINUS=10, DIGITS=11, IDENTIFIER=12, WHITE_SPACE=13, LINE_COMMENT=14;
	public static final int
		RULE_program = 0, RULE_line = 1, RULE_assignment = 2, RULE_print = 3, 
		RULE_exp = 4, RULE_item = 5, RULE_operand = 6, RULE_data = 7, RULE_number = 8;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "line", "assignment", "print", "exp", "item", "operand", "data", 
			"number"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'print'", "';'", "'='", "'('", "')'", "'#'", "'@'", "'~'", "'$'", 
			"'-'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "PRINT", "SEMI", "EQUALS", "LPAREN", "RPAREN", "HASH", "AT", "TILDE", 
			"DOLLAR", "MINUS", "DIGITS", "IDENTIFIER", "WHITE_SPACE", "LINE_COMMENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "WeirdCalc1.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public WeirdCalc1Parser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public ProgramContext program() {
			return getRuleContext(ProgramContext.class,0);
		}
		public LineContext line() {
			return getRuleContext(LineContext.class,0);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).exitProgram(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		return program(0);
	}

	private ProgramContext program(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ProgramContext _localctx = new ProgramContext(_ctx, _parentState);
		ProgramContext _prevctx = _localctx;
		int _startState = 0;
		enterRecursionRule(_localctx, 0, RULE_program, _p);
		WeirdCalc.env = new java.util.HashMap<>();
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			}
			_ctx.stop = _input.LT(-1);
			setState(23);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new ProgramContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_program);
					setState(19);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(20);
					line();
					}
					} 
				}
				setState(25);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LineContext extends ParserRuleContext {
		public AssignmentContext assignment() {
			return getRuleContext(AssignmentContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(WeirdCalc1Parser.SEMI, 0); }
		public PrintContext print() {
			return getRuleContext(PrintContext.class,0);
		}
		public LineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_line; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).enterLine(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).exitLine(this);
		}
	}

	public final LineContext line() throws RecognitionException {
		LineContext _localctx = new LineContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_line);
		try {
			setState(32);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(26);
				assignment();
				setState(27);
				match(SEMI);
				}
				break;
			case PRINT:
				enterOuterAlt(_localctx, 2);
				{
				setState(29);
				print();
				setState(30);
				match(SEMI);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentContext extends ParserRuleContext {
		public Token IDENTIFIER;
		public ExpContext exp;
		public TerminalNode IDENTIFIER() { return getToken(WeirdCalc1Parser.IDENTIFIER, 0); }
		public TerminalNode EQUALS() { return getToken(WeirdCalc1Parser.EQUALS, 0); }
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public AssignmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).enterAssignment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).exitAssignment(this);
		}
	}

	public final AssignmentContext assignment() throws RecognitionException {
		AssignmentContext _localctx = new AssignmentContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_assignment);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(34);
			((AssignmentContext)_localctx).IDENTIFIER = match(IDENTIFIER);
			setState(35);
			match(EQUALS);
			setState(36);
			((AssignmentContext)_localctx).exp = exp(0);
			 WeirdCalc.env.put((((AssignmentContext)_localctx).IDENTIFIER!=null?((AssignmentContext)_localctx).IDENTIFIER.getText():null), ((AssignmentContext)_localctx).exp.value); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrintContext extends ParserRuleContext {
		public ExpContext exp;
		public TerminalNode PRINT() { return getToken(WeirdCalc1Parser.PRINT, 0); }
		public TerminalNode LPAREN() { return getToken(WeirdCalc1Parser.LPAREN, 0); }
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(WeirdCalc1Parser.RPAREN, 0); }
		public PrintContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_print; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).enterPrint(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).exitPrint(this);
		}
	}

	public final PrintContext print() throws RecognitionException {
		PrintContext _localctx = new PrintContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_print);
		try {
			setState(49);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(39);
				match(PRINT);
				setState(40);
				match(LPAREN);
				setState(41);
				((PrintContext)_localctx).exp = exp(0);
				setState(42);
				match(RPAREN);
				 System.out.println(((PrintContext)_localctx).exp.value); 
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(45);
				match(PRINT);
				setState(46);
				match(LPAREN);
				setState(47);
				match(RPAREN);
				 System.out.println(); 
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpContext extends ParserRuleContext {
		public int value;
		public ExpContext e;
		public ItemContext item;
		public ItemContext i;
		public ItemContext item() {
			return getRuleContext(ItemContext.class,0);
		}
		public TerminalNode HASH() { return getToken(WeirdCalc1Parser.HASH, 0); }
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public ExpContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exp; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).enterExp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).exitExp(this);
		}
	}

	public final ExpContext exp() throws RecognitionException {
		return exp(0);
	}

	private ExpContext exp(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpContext _localctx = new ExpContext(_ctx, _parentState);
		ExpContext _prevctx = _localctx;
		int _startState = 8;
		enterRecursionRule(_localctx, 8, RULE_exp, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(52);
			((ExpContext)_localctx).item = item();
			 ((ExpContext)_localctx).value =  ((ExpContext)_localctx).item.value; 
			}
			_ctx.stop = _input.LT(-1);
			setState(62);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new ExpContext(_parentctx, _parentState);
					_localctx.e = _prevctx;
					pushNewRecursionContext(_localctx, _startState, RULE_exp);
					setState(55);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(56);
					match(HASH);
					setState(57);
					((ExpContext)_localctx).i = ((ExpContext)_localctx).item = item();

					                  if (((ExpContext)_localctx).e.value % ((ExpContext)_localctx).i.value == 0) {
					                      ((ExpContext)_localctx).value =  0;
					                  }
					                  else {
					                      ((ExpContext)_localctx).value =  1;
					                  }
					              
					}
					} 
				}
				setState(64);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ItemContext extends ParserRuleContext {
		public int value;
		public OperandContext operand;
		public ItemContext item;
		public OperandContext operand() {
			return getRuleContext(OperandContext.class,0);
		}
		public TerminalNode AT() { return getToken(WeirdCalc1Parser.AT, 0); }
		public ItemContext item() {
			return getRuleContext(ItemContext.class,0);
		}
		public TerminalNode TILDE() { return getToken(WeirdCalc1Parser.TILDE, 0); }
		public ItemContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_item; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).enterItem(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).exitItem(this);
		}
	}

	public final ItemContext item() throws RecognitionException {
		ItemContext _localctx = new ItemContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_item);
		try {
			setState(78);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(65);
				((ItemContext)_localctx).operand = operand();
				setState(66);
				match(AT);
				setState(67);
				((ItemContext)_localctx).item = item();
				 ((ItemContext)_localctx).value =  Math.abs(((ItemContext)_localctx).operand.value + ((ItemContext)_localctx).item.value); 
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(70);
				((ItemContext)_localctx).operand = operand();
				setState(71);
				match(TILDE);
				setState(72);
				((ItemContext)_localctx).item = item();
				 ((ItemContext)_localctx).value =  ((ItemContext)_localctx).operand.value * ((ItemContext)_localctx).operand.value + ((ItemContext)_localctx).item.value * ((ItemContext)_localctx).item.value; 
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(75);
				((ItemContext)_localctx).operand = operand();
				 ((ItemContext)_localctx).value =  ((ItemContext)_localctx).operand.value; 
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OperandContext extends ParserRuleContext {
		public int value;
		public OperandContext o;
		public DataContext data;
		public TerminalNode DOLLAR() { return getToken(WeirdCalc1Parser.DOLLAR, 0); }
		public OperandContext operand() {
			return getRuleContext(OperandContext.class,0);
		}
		public DataContext data() {
			return getRuleContext(DataContext.class,0);
		}
		public OperandContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_operand; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).enterOperand(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).exitOperand(this);
		}
	}

	public final OperandContext operand() throws RecognitionException {
		OperandContext _localctx = new OperandContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_operand);
		try {
			setState(87);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DOLLAR:
				enterOuterAlt(_localctx, 1);
				{
				setState(80);
				match(DOLLAR);
				setState(81);
				((OperandContext)_localctx).o = operand();

				        if (((OperandContext)_localctx).o.value < 0) {
				            ((OperandContext)_localctx).value =  -1;
				        }
				        else if (((OperandContext)_localctx).o.value > 0) {
				            ((OperandContext)_localctx).value =  1;
				        }
				        else {
				            ((OperandContext)_localctx).value =  0;
				        }
				      
				}
				break;
			case MINUS:
			case DIGITS:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 2);
				{
				setState(84);
				((OperandContext)_localctx).data = data();
				((OperandContext)_localctx).value =  ((OperandContext)_localctx).data.value;
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DataContext extends ParserRuleContext {
		public int value;
		public NumberContext number;
		public Token IDENTIFIER;
		public NumberContext number() {
			return getRuleContext(NumberContext.class,0);
		}
		public TerminalNode IDENTIFIER() { return getToken(WeirdCalc1Parser.IDENTIFIER, 0); }
		public DataContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_data; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).enterData(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).exitData(this);
		}
	}

	public final DataContext data() throws RecognitionException {
		DataContext _localctx = new DataContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_data);
		try {
			setState(94);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MINUS:
			case DIGITS:
				enterOuterAlt(_localctx, 1);
				{
				setState(89);
				((DataContext)_localctx).number = number();
				((DataContext)_localctx).value =  ((DataContext)_localctx).number.value;
				}
				break;
			case IDENTIFIER:
				enterOuterAlt(_localctx, 2);
				{
				setState(92);
				((DataContext)_localctx).IDENTIFIER = match(IDENTIFIER);
				 // checks whether IDENTIFIER is a key in the dictionary
				        if (WeirdCalc.env.containsKey((((DataContext)_localctx).IDENTIFIER!=null?((DataContext)_localctx).IDENTIFIER.getText():null))) {
				             ((DataContext)_localctx).value =  WeirdCalc.env.get((((DataContext)_localctx).IDENTIFIER!=null?((DataContext)_localctx).IDENTIFIER.getText():null));
				        }
				        else {
				            System.err.println((((DataContext)_localctx).IDENTIFIER!=null?((DataContext)_localctx).IDENTIFIER.getText():null) + " has not yet been initialized!");
				            ((DataContext)_localctx).value =  0;
				        }
				      
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NumberContext extends ParserRuleContext {
		public int value;
		public Token DIGITS;
		public TerminalNode MINUS() { return getToken(WeirdCalc1Parser.MINUS, 0); }
		public TerminalNode DIGITS() { return getToken(WeirdCalc1Parser.DIGITS, 0); }
		public NumberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_number; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).enterNumber(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WeirdCalc1Listener ) ((WeirdCalc1Listener)listener).exitNumber(this);
		}
	}

	public final NumberContext number() throws RecognitionException {
		NumberContext _localctx = new NumberContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_number);
		try {
			setState(101);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MINUS:
				enterOuterAlt(_localctx, 1);
				{
				setState(96);
				match(MINUS);
				setState(97);
				((NumberContext)_localctx).DIGITS = match(DIGITS);
				 ((NumberContext)_localctx).value =  -1 * Integer.parseInt((((NumberContext)_localctx).DIGITS!=null?((NumberContext)_localctx).DIGITS.getText():null)); 
				}
				break;
			case DIGITS:
				enterOuterAlt(_localctx, 2);
				{
				setState(99);
				((NumberContext)_localctx).DIGITS = match(DIGITS);
				 ((NumberContext)_localctx).value =   Integer.parseInt((((NumberContext)_localctx).DIGITS!=null?((NumberContext)_localctx).DIGITS.getText():null)); 
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 0:
			return program_sempred((ProgramContext)_localctx, predIndex);
		case 4:
			return exp_sempred((ExpContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean program_sempred(ProgramContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean exp_sempred(ExpContext _localctx, int predIndex) {
		switch (predIndex) {
		case 1:
			return precpred(_ctx, 2);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u000eh\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0001\u0000\u0001\u0000\u0001\u0000\u0005\u0000\u0016\b\u0000"+
		"\n\u0000\f\u0000\u0019\t\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0003\u0001!\b\u0001\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0003\u00032\b\u0003\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0005\u0004=\b\u0004\n\u0004\f\u0004@\t\u0004\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003"+
		"\u0005O\b\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0003\u0006X\b\u0006\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007_\b\u0007\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0003\bf\b\b\u0001\b\u0000\u0002\u0000"+
		"\b\t\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0000\u0000g\u0000\u0012"+
		"\u0001\u0000\u0000\u0000\u0002 \u0001\u0000\u0000\u0000\u0004\"\u0001"+
		"\u0000\u0000\u0000\u00061\u0001\u0000\u0000\u0000\b3\u0001\u0000\u0000"+
		"\u0000\nN\u0001\u0000\u0000\u0000\fW\u0001\u0000\u0000\u0000\u000e^\u0001"+
		"\u0000\u0000\u0000\u0010e\u0001\u0000\u0000\u0000\u0012\u0017\u0006\u0000"+
		"\uffff\uffff\u0000\u0013\u0014\n\u0002\u0000\u0000\u0014\u0016\u0003\u0002"+
		"\u0001\u0000\u0015\u0013\u0001\u0000\u0000\u0000\u0016\u0019\u0001\u0000"+
		"\u0000\u0000\u0017\u0015\u0001\u0000\u0000\u0000\u0017\u0018\u0001\u0000"+
		"\u0000\u0000\u0018\u0001\u0001\u0000\u0000\u0000\u0019\u0017\u0001\u0000"+
		"\u0000\u0000\u001a\u001b\u0003\u0004\u0002\u0000\u001b\u001c\u0005\u0002"+
		"\u0000\u0000\u001c!\u0001\u0000\u0000\u0000\u001d\u001e\u0003\u0006\u0003"+
		"\u0000\u001e\u001f\u0005\u0002\u0000\u0000\u001f!\u0001\u0000\u0000\u0000"+
		" \u001a\u0001\u0000\u0000\u0000 \u001d\u0001\u0000\u0000\u0000!\u0003"+
		"\u0001\u0000\u0000\u0000\"#\u0005\f\u0000\u0000#$\u0005\u0003\u0000\u0000"+
		"$%\u0003\b\u0004\u0000%&\u0006\u0002\uffff\uffff\u0000&\u0005\u0001\u0000"+
		"\u0000\u0000\'(\u0005\u0001\u0000\u0000()\u0005\u0004\u0000\u0000)*\u0003"+
		"\b\u0004\u0000*+\u0005\u0005\u0000\u0000+,\u0006\u0003\uffff\uffff\u0000"+
		",2\u0001\u0000\u0000\u0000-.\u0005\u0001\u0000\u0000./\u0005\u0004\u0000"+
		"\u0000/0\u0005\u0005\u0000\u000002\u0006\u0003\uffff\uffff\u00001\'\u0001"+
		"\u0000\u0000\u00001-\u0001\u0000\u0000\u00002\u0007\u0001\u0000\u0000"+
		"\u000034\u0006\u0004\uffff\uffff\u000045\u0003\n\u0005\u000056\u0006\u0004"+
		"\uffff\uffff\u00006>\u0001\u0000\u0000\u000078\n\u0002\u0000\u000089\u0005"+
		"\u0006\u0000\u00009:\u0003\n\u0005\u0000:;\u0006\u0004\uffff\uffff\u0000"+
		";=\u0001\u0000\u0000\u0000<7\u0001\u0000\u0000\u0000=@\u0001\u0000\u0000"+
		"\u0000><\u0001\u0000\u0000\u0000>?\u0001\u0000\u0000\u0000?\t\u0001\u0000"+
		"\u0000\u0000@>\u0001\u0000\u0000\u0000AB\u0003\f\u0006\u0000BC\u0005\u0007"+
		"\u0000\u0000CD\u0003\n\u0005\u0000DE\u0006\u0005\uffff\uffff\u0000EO\u0001"+
		"\u0000\u0000\u0000FG\u0003\f\u0006\u0000GH\u0005\b\u0000\u0000HI\u0003"+
		"\n\u0005\u0000IJ\u0006\u0005\uffff\uffff\u0000JO\u0001\u0000\u0000\u0000"+
		"KL\u0003\f\u0006\u0000LM\u0006\u0005\uffff\uffff\u0000MO\u0001\u0000\u0000"+
		"\u0000NA\u0001\u0000\u0000\u0000NF\u0001\u0000\u0000\u0000NK\u0001\u0000"+
		"\u0000\u0000O\u000b\u0001\u0000\u0000\u0000PQ\u0005\t\u0000\u0000QR\u0003"+
		"\f\u0006\u0000RS\u0006\u0006\uffff\uffff\u0000SX\u0001\u0000\u0000\u0000"+
		"TU\u0003\u000e\u0007\u0000UV\u0006\u0006\uffff\uffff\u0000VX\u0001\u0000"+
		"\u0000\u0000WP\u0001\u0000\u0000\u0000WT\u0001\u0000\u0000\u0000X\r\u0001"+
		"\u0000\u0000\u0000YZ\u0003\u0010\b\u0000Z[\u0006\u0007\uffff\uffff\u0000"+
		"[_\u0001\u0000\u0000\u0000\\]\u0005\f\u0000\u0000]_\u0006\u0007\uffff"+
		"\uffff\u0000^Y\u0001\u0000\u0000\u0000^\\\u0001\u0000\u0000\u0000_\u000f"+
		"\u0001\u0000\u0000\u0000`a\u0005\n\u0000\u0000ab\u0005\u000b\u0000\u0000"+
		"bf\u0006\b\uffff\uffff\u0000cd\u0005\u000b\u0000\u0000df\u0006\b\uffff"+
		"\uffff\u0000e`\u0001\u0000\u0000\u0000ec\u0001\u0000\u0000\u0000f\u0011"+
		"\u0001\u0000\u0000\u0000\b\u0017 1>NW^e";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}
// Generated from WeirdCalc(1).g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class WeirdCalcLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		PRINT=1, SEMI=2, EQUALS=3, LPAREN=4, RPAREN=5, HASH=6, AT=7, TILDE=8, 
		DOLLAR=9, MINUS=10, DIGITS=11, IDENTIFIER=12, WHITE_SPACE=13, LINE_COMMENT=14;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"PRINT", "SEMI", "EQUALS", "LPAREN", "RPAREN", "HASH", "AT", "TILDE", 
			"DOLLAR", "MINUS", "DIGITS", "DIGIT", "IDENTIFIER", "IDENTIFIER_REST", 
			"WHITE_SPACE", "LINE_COMMENT"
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


	public WeirdCalcLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "WeirdCalc(1).g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\u000eZ\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007"+
		"\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b"+
		"\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002"+
		"\u000f\u0007\u000f\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001"+
		"\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001"+
		"\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\t\u0001"+
		"\t\u0001\n\u0004\n;\b\n\u000b\n\f\n<\u0001\u000b\u0001\u000b\u0001\f\u0001"+
		"\f\u0001\f\u0001\r\u0001\r\u0001\r\u0003\rG\b\r\u0001\u000e\u0004\u000e"+
		"J\b\u000e\u000b\u000e\f\u000eK\u0001\u000e\u0001\u000e\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0005\u000fT\b\u000f\n\u000f\f\u000fW\t"+
		"\u000f\u0001\u000f\u0001\u000f\u0000\u0000\u0010\u0001\u0001\u0003\u0002"+
		"\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006\r\u0007\u000f\b\u0011\t\u0013"+
		"\n\u0015\u000b\u0017\u0000\u0019\f\u001b\u0000\u001d\r\u001f\u000e\u0001"+
		"\u0000\u0005\u0001\u000009\u0002\u0000AZaz\u0003\u000009AZaz\u0003\u0000"+
		"\t\n\f\r  \u0002\u0000\n\n\r\r[\u0000\u0001\u0001\u0000\u0000\u0000\u0000"+
		"\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000\u0000"+
		"\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b"+
		"\u0001\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001"+
		"\u0000\u0000\u0000\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013\u0001"+
		"\u0000\u0000\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0019\u0001"+
		"\u0000\u0000\u0000\u0000\u001d\u0001\u0000\u0000\u0000\u0000\u001f\u0001"+
		"\u0000\u0000\u0000\u0001!\u0001\u0000\u0000\u0000\u0003\'\u0001\u0000"+
		"\u0000\u0000\u0005)\u0001\u0000\u0000\u0000\u0007+\u0001\u0000\u0000\u0000"+
		"\t-\u0001\u0000\u0000\u0000\u000b/\u0001\u0000\u0000\u0000\r1\u0001\u0000"+
		"\u0000\u0000\u000f3\u0001\u0000\u0000\u0000\u00115\u0001\u0000\u0000\u0000"+
		"\u00137\u0001\u0000\u0000\u0000\u0015:\u0001\u0000\u0000\u0000\u0017>"+
		"\u0001\u0000\u0000\u0000\u0019@\u0001\u0000\u0000\u0000\u001bF\u0001\u0000"+
		"\u0000\u0000\u001dI\u0001\u0000\u0000\u0000\u001fO\u0001\u0000\u0000\u0000"+
		"!\"\u0005p\u0000\u0000\"#\u0005r\u0000\u0000#$\u0005i\u0000\u0000$%\u0005"+
		"n\u0000\u0000%&\u0005t\u0000\u0000&\u0002\u0001\u0000\u0000\u0000\'(\u0005"+
		";\u0000\u0000(\u0004\u0001\u0000\u0000\u0000)*\u0005=\u0000\u0000*\u0006"+
		"\u0001\u0000\u0000\u0000+,\u0005(\u0000\u0000,\b\u0001\u0000\u0000\u0000"+
		"-.\u0005)\u0000\u0000.\n\u0001\u0000\u0000\u0000/0\u0005#\u0000\u0000"+
		"0\f\u0001\u0000\u0000\u000012\u0005@\u0000\u00002\u000e\u0001\u0000\u0000"+
		"\u000034\u0005~\u0000\u00004\u0010\u0001\u0000\u0000\u000056\u0005$\u0000"+
		"\u00006\u0012\u0001\u0000\u0000\u000078\u0005-\u0000\u00008\u0014\u0001"+
		"\u0000\u0000\u00009;\u0003\u0017\u000b\u0000:9\u0001\u0000\u0000\u0000"+
		";<\u0001\u0000\u0000\u0000<:\u0001\u0000\u0000\u0000<=\u0001\u0000\u0000"+
		"\u0000=\u0016\u0001\u0000\u0000\u0000>?\u0007\u0000\u0000\u0000?\u0018"+
		"\u0001\u0000\u0000\u0000@A\u0007\u0001\u0000\u0000AB\u0003\u001b\r\u0000"+
		"B\u001a\u0001\u0000\u0000\u0000CD\u0007\u0002\u0000\u0000DG\u0003\u001b"+
		"\r\u0000EG\u0001\u0000\u0000\u0000FC\u0001\u0000\u0000\u0000FE\u0001\u0000"+
		"\u0000\u0000G\u001c\u0001\u0000\u0000\u0000HJ\u0007\u0003\u0000\u0000"+
		"IH\u0001\u0000\u0000\u0000JK\u0001\u0000\u0000\u0000KI\u0001\u0000\u0000"+
		"\u0000KL\u0001\u0000\u0000\u0000LM\u0001\u0000\u0000\u0000MN\u0006\u000e"+
		"\u0000\u0000N\u001e\u0001\u0000\u0000\u0000OP\u0005/\u0000\u0000PQ\u0005"+
		"/\u0000\u0000QU\u0001\u0000\u0000\u0000RT\b\u0004\u0000\u0000SR\u0001"+
		"\u0000\u0000\u0000TW\u0001\u0000\u0000\u0000US\u0001\u0000\u0000\u0000"+
		"UV\u0001\u0000\u0000\u0000VX\u0001\u0000\u0000\u0000WU\u0001\u0000\u0000"+
		"\u0000XY\u0006\u000f\u0000\u0000Y \u0001\u0000\u0000\u0000\u0005\u0000"+
		"<FKU\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}
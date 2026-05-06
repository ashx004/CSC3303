// Generated from WeirdCalc1.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link WeirdCalc1Parser}.
 */
public interface WeirdCalc1Listener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link WeirdCalc1Parser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(WeirdCalc1Parser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link WeirdCalc1Parser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(WeirdCalc1Parser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link WeirdCalc1Parser#line}.
	 * @param ctx the parse tree
	 */
	void enterLine(WeirdCalc1Parser.LineContext ctx);
	/**
	 * Exit a parse tree produced by {@link WeirdCalc1Parser#line}.
	 * @param ctx the parse tree
	 */
	void exitLine(WeirdCalc1Parser.LineContext ctx);
	/**
	 * Enter a parse tree produced by {@link WeirdCalc1Parser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(WeirdCalc1Parser.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link WeirdCalc1Parser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(WeirdCalc1Parser.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link WeirdCalc1Parser#print}.
	 * @param ctx the parse tree
	 */
	void enterPrint(WeirdCalc1Parser.PrintContext ctx);
	/**
	 * Exit a parse tree produced by {@link WeirdCalc1Parser#print}.
	 * @param ctx the parse tree
	 */
	void exitPrint(WeirdCalc1Parser.PrintContext ctx);
	/**
	 * Enter a parse tree produced by {@link WeirdCalc1Parser#exp}.
	 * @param ctx the parse tree
	 */
	void enterExp(WeirdCalc1Parser.ExpContext ctx);
	/**
	 * Exit a parse tree produced by {@link WeirdCalc1Parser#exp}.
	 * @param ctx the parse tree
	 */
	void exitExp(WeirdCalc1Parser.ExpContext ctx);
	/**
	 * Enter a parse tree produced by {@link WeirdCalc1Parser#item}.
	 * @param ctx the parse tree
	 */
	void enterItem(WeirdCalc1Parser.ItemContext ctx);
	/**
	 * Exit a parse tree produced by {@link WeirdCalc1Parser#item}.
	 * @param ctx the parse tree
	 */
	void exitItem(WeirdCalc1Parser.ItemContext ctx);
	/**
	 * Enter a parse tree produced by {@link WeirdCalc1Parser#operand}.
	 * @param ctx the parse tree
	 */
	void enterOperand(WeirdCalc1Parser.OperandContext ctx);
	/**
	 * Exit a parse tree produced by {@link WeirdCalc1Parser#operand}.
	 * @param ctx the parse tree
	 */
	void exitOperand(WeirdCalc1Parser.OperandContext ctx);
	/**
	 * Enter a parse tree produced by {@link WeirdCalc1Parser#data}.
	 * @param ctx the parse tree
	 */
	void enterData(WeirdCalc1Parser.DataContext ctx);
	/**
	 * Exit a parse tree produced by {@link WeirdCalc1Parser#data}.
	 * @param ctx the parse tree
	 */
	void exitData(WeirdCalc1Parser.DataContext ctx);
	/**
	 * Enter a parse tree produced by {@link WeirdCalc1Parser#number}.
	 * @param ctx the parse tree
	 */
	void enterNumber(WeirdCalc1Parser.NumberContext ctx);
	/**
	 * Exit a parse tree produced by {@link WeirdCalc1Parser#number}.
	 * @param ctx the parse tree
	 */
	void exitNumber(WeirdCalc1Parser.NumberContext ctx);
}
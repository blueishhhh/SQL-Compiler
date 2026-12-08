// Generated from SQLParser.g4 by ANTLR 4.13.0
package parser;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link SQLParser}.
 */
public interface SQLParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link SQLParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(SQLParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(SQLParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#comment}.
	 * @param ctx the parse tree
	 */
	void enterComment(SQLParser.CommentContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#comment}.
	 * @param ctx the parse tree
	 */
	void exitComment(SQLParser.CommentContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(SQLParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(SQLParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#blockStatement}.
	 * @param ctx the parse tree
	 */
	void enterBlockStatement(SQLParser.BlockStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#blockStatement}.
	 * @param ctx the parse tree
	 */
	void exitBlockStatement(SQLParser.BlockStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#useStatement}.
	 * @param ctx the parse tree
	 */
	void enterUseStatement(SQLParser.UseStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#useStatement}.
	 * @param ctx the parse tree
	 */
	void exitUseStatement(SQLParser.UseStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#dmlStatement}.
	 * @param ctx the parse tree
	 */
	void enterDmlStatement(SQLParser.DmlStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#dmlStatement}.
	 * @param ctx the parse tree
	 */
	void exitDmlStatement(SQLParser.DmlStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#selectStatement}.
	 * @param ctx the parse tree
	 */
	void enterSelectStatement(SQLParser.SelectStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#selectStatement}.
	 * @param ctx the parse tree
	 */
	void exitSelectStatement(SQLParser.SelectStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#selectList}.
	 * @param ctx the parse tree
	 */
	void enterSelectList(SQLParser.SelectListContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#selectList}.
	 * @param ctx the parse tree
	 */
	void exitSelectList(SQLParser.SelectListContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#selectItem}.
	 * @param ctx the parse tree
	 */
	void enterSelectItem(SQLParser.SelectItemContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#selectItem}.
	 * @param ctx the parse tree
	 */
	void exitSelectItem(SQLParser.SelectItemContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#joinClause}.
	 * @param ctx the parse tree
	 */
	void enterJoinClause(SQLParser.JoinClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#joinClause}.
	 * @param ctx the parse tree
	 */
	void exitJoinClause(SQLParser.JoinClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#joinType}.
	 * @param ctx the parse tree
	 */
	void enterJoinType(SQLParser.JoinTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#joinType}.
	 * @param ctx the parse tree
	 */
	void exitJoinType(SQLParser.JoinTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#orderByList}.
	 * @param ctx the parse tree
	 */
	void enterOrderByList(SQLParser.OrderByListContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#orderByList}.
	 * @param ctx the parse tree
	 */
	void exitOrderByList(SQLParser.OrderByListContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#orderByItem}.
	 * @param ctx the parse tree
	 */
	void enterOrderByItem(SQLParser.OrderByItemContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#orderByItem}.
	 * @param ctx the parse tree
	 */
	void exitOrderByItem(SQLParser.OrderByItemContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#groupByList}.
	 * @param ctx the parse tree
	 */
	void enterGroupByList(SQLParser.GroupByListContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#groupByList}.
	 * @param ctx the parse tree
	 */
	void exitGroupByList(SQLParser.GroupByListContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#updateStatement}.
	 * @param ctx the parse tree
	 */
	void enterUpdateStatement(SQLParser.UpdateStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#updateStatement}.
	 * @param ctx the parse tree
	 */
	void exitUpdateStatement(SQLParser.UpdateStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#insertStatement}.
	 * @param ctx the parse tree
	 */
	void enterInsertStatement(SQLParser.InsertStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#insertStatement}.
	 * @param ctx the parse tree
	 */
	void exitInsertStatement(SQLParser.InsertStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#valueList}.
	 * @param ctx the parse tree
	 */
	void enterValueList(SQLParser.ValueListContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#valueList}.
	 * @param ctx the parse tree
	 */
	void exitValueList(SQLParser.ValueListContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#deleteStatement}.
	 * @param ctx the parse tree
	 */
	void enterDeleteStatement(SQLParser.DeleteStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#deleteStatement}.
	 * @param ctx the parse tree
	 */
	void exitDeleteStatement(SQLParser.DeleteStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(SQLParser.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(SQLParser.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#ddlStatement}.
	 * @param ctx the parse tree
	 */
	void enterDdlStatement(SQLParser.DdlStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#ddlStatement}.
	 * @param ctx the parse tree
	 */
	void exitDdlStatement(SQLParser.DdlStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#columnDefinition}.
	 * @param ctx the parse tree
	 */
	void enterColumnDefinition(SQLParser.ColumnDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#columnDefinition}.
	 * @param ctx the parse tree
	 */
	void exitColumnDefinition(SQLParser.ColumnDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#dataType}.
	 * @param ctx the parse tree
	 */
	void enterDataType(SQLParser.DataTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#dataType}.
	 * @param ctx the parse tree
	 */
	void exitDataType(SQLParser.DataTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#controlFlowStatement}.
	 * @param ctx the parse tree
	 */
	void enterControlFlowStatement(SQLParser.ControlFlowStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#controlFlowStatement}.
	 * @param ctx the parse tree
	 */
	void exitControlFlowStatement(SQLParser.ControlFlowStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#declareStatement}.
	 * @param ctx the parse tree
	 */
	void enterDeclareStatement(SQLParser.DeclareStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#declareStatement}.
	 * @param ctx the parse tree
	 */
	void exitDeclareStatement(SQLParser.DeclareStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#declareItem}.
	 * @param ctx the parse tree
	 */
	void enterDeclareItem(SQLParser.DeclareItemContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#declareItem}.
	 * @param ctx the parse tree
	 */
	void exitDeclareItem(SQLParser.DeclareItemContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#execStatement}.
	 * @param ctx the parse tree
	 */
	void enterExecStatement(SQLParser.ExecStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#execStatement}.
	 * @param ctx the parse tree
	 */
	void exitExecStatement(SQLParser.ExecStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#execArguments}.
	 * @param ctx the parse tree
	 */
	void enterExecArguments(SQLParser.ExecArgumentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#execArguments}.
	 * @param ctx the parse tree
	 */
	void exitExecArguments(SQLParser.ExecArgumentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(SQLParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(SQLParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#caseExpression}.
	 * @param ctx the parse tree
	 */
	void enterCaseExpression(SQLParser.CaseExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#caseExpression}.
	 * @param ctx the parse tree
	 */
	void exitCaseExpression(SQLParser.CaseExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#whenClause}.
	 * @param ctx the parse tree
	 */
	void enterWhenClause(SQLParser.WhenClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#whenClause}.
	 * @param ctx the parse tree
	 */
	void exitWhenClause(SQLParser.WhenClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#elseClause}.
	 * @param ctx the parse tree
	 */
	void enterElseClause(SQLParser.ElseClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#elseClause}.
	 * @param ctx the parse tree
	 */
	void exitElseClause(SQLParser.ElseClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#primary}.
	 * @param ctx the parse tree
	 */
	void enterPrimary(SQLParser.PrimaryContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#primary}.
	 * @param ctx the parse tree
	 */
	void exitPrimary(SQLParser.PrimaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#functionCall}.
	 * @param ctx the parse tree
	 */
	void enterFunctionCall(SQLParser.FunctionCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#functionCall}.
	 * @param ctx the parse tree
	 */
	void exitFunctionCall(SQLParser.FunctionCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#aggregateFunction}.
	 * @param ctx the parse tree
	 */
	void enterAggregateFunction(SQLParser.AggregateFunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#aggregateFunction}.
	 * @param ctx the parse tree
	 */
	void exitAggregateFunction(SQLParser.AggregateFunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#scalarFunction}.
	 * @param ctx the parse tree
	 */
	void enterScalarFunction(SQLParser.ScalarFunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#scalarFunction}.
	 * @param ctx the parse tree
	 */
	void exitScalarFunction(SQLParser.ScalarFunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#tableSource}.
	 * @param ctx the parse tree
	 */
	void enterTableSource(SQLParser.TableSourceContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#tableSource}.
	 * @param ctx the parse tree
	 */
	void exitTableSource(SQLParser.TableSourceContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#objectName}.
	 * @param ctx the parse tree
	 */
	void enterObjectName(SQLParser.ObjectNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#objectName}.
	 * @param ctx the parse tree
	 */
	void exitObjectName(SQLParser.ObjectNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#anyName}.
	 * @param ctx the parse tree
	 */
	void enterAnyName(SQLParser.AnyNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#anyName}.
	 * @param ctx the parse tree
	 */
	void exitAnyName(SQLParser.AnyNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#keywordAsIdentifier}.
	 * @param ctx the parse tree
	 */
	void enterKeywordAsIdentifier(SQLParser.KeywordAsIdentifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#keywordAsIdentifier}.
	 * @param ctx the parse tree
	 */
	void exitKeywordAsIdentifier(SQLParser.KeywordAsIdentifierContext ctx);
}
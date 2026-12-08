// Generated from SQLParser.g4 by ANTLR 4.13.0
package parser;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link SQLParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface SQLParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link SQLParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(SQLParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#comment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComment(SQLParser.CommentContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(SQLParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#blockStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlockStatement(SQLParser.BlockStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#useStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUseStatement(SQLParser.UseStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#dmlStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDmlStatement(SQLParser.DmlStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#selectStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectStatement(SQLParser.SelectStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#selectList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectList(SQLParser.SelectListContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#selectItem}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectItem(SQLParser.SelectItemContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#joinClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJoinClause(SQLParser.JoinClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#joinType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJoinType(SQLParser.JoinTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#orderByList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrderByList(SQLParser.OrderByListContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#orderByItem}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrderByItem(SQLParser.OrderByItemContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#groupByList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroupByList(SQLParser.GroupByListContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#updateStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUpdateStatement(SQLParser.UpdateStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#insertStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInsertStatement(SQLParser.InsertStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#valueList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValueList(SQLParser.ValueListContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#deleteStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeleteStatement(SQLParser.DeleteStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(SQLParser.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#ddlStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDdlStatement(SQLParser.DdlStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#columnDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColumnDefinition(SQLParser.ColumnDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#dataType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDataType(SQLParser.DataTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#controlFlowStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitControlFlowStatement(SQLParser.ControlFlowStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#declareStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclareStatement(SQLParser.DeclareStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#declareItem}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclareItem(SQLParser.DeclareItemContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#execStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExecStatement(SQLParser.ExecStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#execArguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExecArguments(SQLParser.ExecArgumentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(SQLParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#caseExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCaseExpression(SQLParser.CaseExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#whenClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhenClause(SQLParser.WhenClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#elseClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElseClause(SQLParser.ElseClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimary(SQLParser.PrimaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#functionCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCall(SQLParser.FunctionCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#aggregateFunction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAggregateFunction(SQLParser.AggregateFunctionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#scalarFunction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScalarFunction(SQLParser.ScalarFunctionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#tableSource}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTableSource(SQLParser.TableSourceContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#objectName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectName(SQLParser.ObjectNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#anyName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnyName(SQLParser.AnyNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link SQLParser#keywordAsIdentifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitKeywordAsIdentifier(SQLParser.KeywordAsIdentifierContext ctx);
}
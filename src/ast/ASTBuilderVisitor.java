package ast;

import parser.SQLParser;
import parser.SQLParserBaseVisitor;
import java.util.ArrayList;
import org.antlr.v4.runtime.tree.TerminalNode;


import java.util.List;
import org.antlr.v4.runtime.tree.ParseTree;
public class ASTBuilderVisitor extends SQLParserBaseVisitor<ASTNode> {

    @Override
    public ASTNode visitProgram(SQLParser.ProgramContext ctx) {
        ASTNode program = new ASTNode("program");
        ASTListNode statements = new ASTListNode("statements");

        for (int i = 0; i < ctx.getChildCount(); i++) {
            ParseTree child = ctx.getChild(i);

            if (child instanceof SQLParser.StatementContext) {
                ASTNode node = visit(child);
                if (node != null) {
                    statements.add(node);
                }
            }
        }

        program.put("statements", statements);
        return program;
    }

    @Override
    public ASTNode visitPrimary(SQLParser.PrimaryContext ctx) {

        if (ctx.INT_LITERAL() != null) {
            return new ASTLeafNode("number", ctx.INT_LITERAL().getText());
        }
        if (ctx.DECIMAL_LITERAL() != null) {
            return new ASTLeafNode("number", ctx.DECIMAL_LITERAL().getText());
        }

        if (ctx.STRING_LITERAL() != null) {
            return new ASTLeafNode("string", ctx.STRING_LITERAL().getText());
        }


        if (ctx.USER_VARIABLE() != null) {
            return new ASTLeafNode("variable", ctx.USER_VARIABLE().getText());
        }
        if (ctx.SYSTEM_VARIABLE() != null) {
            return new ASTLeafNode("system_variable", ctx.SYSTEM_VARIABLE().getText());
        }

        if (ctx.NULL() != null) {
            return new ASTLeafNode("keyword", "NULL");
        }

        if (ctx.functionCall() != null) {
            return visit(ctx.functionCall());
        }

        if (ctx.objectName() != null) {
            ASTNode colRef = new ASTNode("column_ref");
            colRef.put("identifier", visit(ctx.objectName()));
            return colRef;
        }

        return new ASTNode("unknown_primary");
    }
    @Override
    public ASTNode visitDdlStatement(SQLParser.DdlStatementContext ctx) {
        if (ctx.CREATE() != null) {
            ASTNode createNode = new ASTNode("create_table_stmt");
            createNode.put("tableName", visit(ctx.objectName()));

            ASTListNode columns = new ASTListNode("columns");
            for (var colCtx : ctx.columnDefinition()) {
                ASTNode col = new ASTNode("column_def");
                col.put("name", colCtx.anyName().getText());
                if (colCtx.dataType() != null) {
                    col.put("type", colCtx.dataType().getText());
                }
                columns.add(col);
            }
            createNode.put("definitions", columns);
            return createNode;
        }

        if (ctx.ALTER() != null) {
            ASTNode alterNode = new ASTNode("alter_table_stmt");
            alterNode.put("tableName", visit(ctx.objectName()));
            alterNode.put("new_column", ctx.anyName().getText());
            return alterNode;
        }

        return new ASTNode("unknown_ddl");
    }
    @Override
    public ASTNode visitUseStatement(SQLParser.UseStatementContext ctx) {
        ASTNode useNode = new ASTNode("use_stmt");
        useNode.put("database", ctx.anyName().getText());
        return useNode;
    }

    @Override
    public ASTNode visitInsertStatement(SQLParser.InsertStatementContext ctx) {
        ASTNode insert = new ASTNode("insert_stmt");
        insert.put("table", visit(ctx.tableSource()));
        if (ctx.anyName() != null && !ctx.anyName().isEmpty()) {
            ASTListNode cols = new ASTListNode("columns");
            for (var nameCtx : ctx.anyName()) {
                cols.add(new ASTLeafNode("identifier", nameCtx.getText()));
            }
            insert.put("target_columns", cols);
        }

        List<SQLParser.ValueListContext> valueRows = ctx.valueList();

        if (valueRows != null && !valueRows.isEmpty()) {
            ASTListNode dataRows = new ASTListNode("data_rows");
            for (SQLParser.ValueListContext rowCtx : valueRows) {
                dataRows.add(visit(rowCtx));
            }
            insert.put("values", dataRows);
        }

        else if (ctx.selectStatement() != null) {
            insert.put("query", visit(ctx.selectStatement()));
        }

        return insert;
    }

    @Override
    public ASTNode visitValueList(SQLParser.ValueListContext ctx) {
        ASTListNode row = new ASTListNode("row_values");
        for (var exprCtx : ctx.expression()) {
            row.add(visit(exprCtx));
        }
        return row;
    }
    @Override
    public ASTNode visitBlockStatement(SQLParser.BlockStatementContext ctx) {
        ASTNode block = new ASTNode("block_stmt");

        ASTListNode statements = new ASTListNode("statements");

        for (ParseTree child : ctx.children) {
            if (child instanceof TerminalNode tn) {
                String text = tn.getText().toUpperCase();
                if (text.equals("BEGIN")) {
                    block.put("beginKw", new ASTLeafNode("keyword", "BEGIN"));
                } else if (text.equals("END")) {
                    block.put("endKw", new ASTLeafNode("keyword", "END"));
                }

            } else if (child instanceof SQLParser.StatementContext stmtCtx) {
                ASTNode stmtNode = visit(stmtCtx);
                if (stmtNode != null) {
                    statements.add(stmtNode);
                }
            }
        }

        block.put("statements", statements);

        return block;
    }

    @Override
    public ASTNode visitCaseExpression(SQLParser.CaseExpressionContext ctx) {
        ASTNode caseNode = new ASTNode("case_expr");

        ASTListNode whens = new ASTListNode("whens");

        for (SQLParser.WhenClauseContext whenCtx : ctx.whenClause()) {
            ASTNode whenNode = new ASTNode("when_clause");
            whenNode.put("condition", visit(whenCtx.expression(0)));
            whenNode.put("result", visit(whenCtx.expression(1)));
            whens.add(whenNode);
        }

        caseNode.put("whens", whens);

        if (ctx.elseClause() != null) {
            caseNode.put("else", visit(ctx.elseClause().expression()));
        }

        return caseNode;
    }

    @Override
    public ASTNode visitElseClause(SQLParser.ElseClauseContext ctx) {
        return visit(ctx.expression());
    }

    @Override
    public ASTNode visitControlFlowStatement(SQLParser.ControlFlowStatementContext ctx) {


        if (ctx.IF() != null) {
            ASTNode node = new ASTNode("if_stmt");

            node.put("ifKw", new ASTLeafNode("keyword", "IF"));

            if (ctx.NOT() != null) {
                node.put("notKw", new ASTLeafNode("keyword", "NOT"));
            }
            if (ctx.EXISTS() != null) {
                node.put("existsKw", new ASTLeafNode("keyword", "EXISTS"));
            }

            node.put("condition", visit(ctx.selectStatement()));

            node.put("thenBlock", visit(ctx.statement(0)));

            if (ctx.ELSE() != null && ctx.statement().size() > 1) {
                node.put("elseKw", new ASTLeafNode("keyword", "ELSE"));
                node.put("elseBlock", visit(ctx.statement(1)));
            }

            return node;
        }



        return new ASTNode("unknown_control_flow");
    }

    @Override
    public ASTNode visitDeclareStatement(SQLParser.DeclareStatementContext ctx) {
        ASTNode declareNode = new ASTNode("declare_stmt");

        ASTListNode variables = new ASTListNode("variables");

        for (SQLParser.DeclareItemContext itemCtx : ctx.declareItem()) {
            ASTNode var = new ASTNode("declare_item");

            var.put("name", new ASTLeafNode("identifier", itemCtx.USER_VARIABLE().getText()));

            if (itemCtx.dataType() != null) {
                var.put("type", new ASTLeafNode("datatype", itemCtx.dataType().getText()));
            }

            if (itemCtx.expression() != null) {
                var.put("value", visit(itemCtx.expression()));
            }

            variables.add(var);
        }

        declareNode.put("variables", variables);
        return declareNode;
    }

    @Override
    public ASTNode visitSelectStatement(SQLParser.SelectStatementContext ctx) {
        ASTNode stmt = new ASTNode("select_stmt");

        ASTNode selectClause = new ASTNode("select_clause");
        selectClause.put("selectKw", new ASTLeafNode("keyword", "SELECT"));

        ASTListNode columns = new ASTListNode("columns");
        if (ctx.selectList().STAR() != null) {
            columns.add(new ASTLeafNode("wildcard", "*"));
        } else {
            for (var item : ctx.selectList().selectItem()) {
                columns.add(visit(item));
            }
        }
        selectClause.put("columns", columns);
        stmt.put("select_clause", selectClause);

        if (ctx.FROM() != null) {
            ASTNode fromClause = new ASTNode("from_clause");
            fromClause.put("fromKw", new ASTLeafNode("keyword", "FROM"));

            ASTListNode sources = new ASTListNode("sources");
            if (ctx.tableSource() != null) {
                sources.add(visit(ctx.tableSource()));
            }

            if (ctx.joinClause() != null) {
                for (var joinCtx : ctx.joinClause()) {
                    sources.add(visit(joinCtx));
                }
            }
            fromClause.put("sources", sources);
            stmt.put("from_clause", fromClause);
        }


        if (ctx.whereCondition != null) {
            ASTNode whereNode = new ASTNode("where_clause");
            whereNode.put("whereKw", new ASTLeafNode("keyword", "WHERE"));
            whereNode.put("condition", visit(ctx.whereCondition));
            stmt.put("where_clause", whereNode);
        }

        if (ctx.ORDER() != null) {
            ASTNode orderNode = new ASTNode("order_clause");
            orderNode.put("orderKw", new ASTLeafNode("keyword", "ORDER BY"));

            ASTListNode items = new ASTListNode("items");
            for (var orderItem : ctx.orderByList().orderByItem()) {

                ASTNode item = new ASTNode("order_item");
                item.put("expr", visit(orderItem.expression()));
                if (orderItem.DESC() != null) {
                    item.put("dir", new ASTLeafNode("keyword", "DESC"));
                } else if (orderItem.ASC() != null) {
                    item.put("dir", new ASTLeafNode("keyword", "ASC"));
                }
                items.add(item);
            }
            orderNode.put("items", items);
            stmt.put("order_clause", orderNode);
        }

        if (ctx.GROUP() != null) {
            ASTNode groupNode = new ASTNode("group_clause");
            ASTListNode items = new ASTListNode("items");
            for (var expr : ctx.groupByList().expression()) {
                items.add(visit(expr));
            }
            groupNode.put("columns", items);
            stmt.put("group_by", groupNode);
        }

        if (ctx.havingCondition != null) {
            ASTNode havingNode = new ASTNode("having_clause");
            havingNode.put("havingKw", new ASTLeafNode("keyword", "HAVING"));
            havingNode.put("condition", visit(ctx.havingCondition));
            stmt.put("having_clause", havingNode);
        }


        return stmt;
    }

    @Override
    public ASTNode visitFunctionCall(SQLParser.FunctionCallContext ctx) {

        return visitChildren(ctx);
    }
    @Override
    public ASTNode visitAggregateFunction(SQLParser.AggregateFunctionContext ctx) {
        ASTNode func = new ASTNode("function_call");

        String name = ctx.getChild(0).getText();
        func.put("name", new ASTLeafNode("identifier", name));

        ASTListNode args = new ASTListNode("arguments");

        if (ctx.STAR() != null) {

            args.add(new ASTLeafNode("wildcard", "*"));
        } else if (ctx.expression() != null) {

            args.add(visit(ctx.expression()));
        }

        if (ctx.DISTINCT() != null) {
            func.put("modifier", new ASTLeafNode("keyword", "DISTINCT"));
        }

        func.put("args", args);
        return func;
    }

    @Override
    public ASTNode visitScalarFunction(SQLParser.ScalarFunctionContext ctx) {
        ASTNode func = new ASTNode("function_call");

        func.put("name", new ASTLeafNode("identifier", ctx.anyName().getText()));

        ASTListNode args = new ASTListNode("arguments");

        for (var exprCtx : ctx.expression()) {
            args.add(visit(exprCtx));
        }

        func.put("args", args);
        return func;
    }
    @Override


    public ASTNode visitJoinClause(SQLParser.JoinClauseContext ctx) {
        ASTNode join = new ASTNode("join_clause");

        String type = "INNER JOIN";
        if (ctx.joinType() != null) {
            type = ctx.joinType().getText().toUpperCase() + " JOIN";
        }
        join.put("type", new ASTLeafNode("keyword", type));
        join.put("table", visit(ctx.tableSource()));

        if (ctx.onCondition != null) {
            join.put("on", visit(ctx.onCondition));
        }

        return join;
    }
    @Override
    public ASTNode visitExecStatement(SQLParser.ExecStatementContext ctx) {
        ASTNode execNode = new ASTNode("exec_stmt");

        execNode.put("procedure", new ASTLeafNode("identifier", ctx.anyName().getText()));

        ASTListNode args = new ASTListNode("arguments");

        if (ctx.execArguments() != null) {
            for (SQLParser.ExpressionContext exprCtx : ctx.execArguments().expression()) {
                args.add(visit(exprCtx));
            }
        }

        execNode.put("arguments", args);
        return execNode;
    }

    @Override
    public ASTNode visitExpression(SQLParser.ExpressionContext ctx) {


            if (ctx.caseExpression() != null) {
                return visit(ctx.caseExpression());
            }

        if (ctx.primary() != null) {
            return visit(ctx.primary());
        }

        if (ctx.LPAREN() != null && ctx.RPAREN() != null && ctx.expression().size() == 1) {
            ASTNode paren = new ASTNode("paren_expr");
            paren.put("lparen", new ASTLeafNode("symbol", "("));
            paren.put("expr", visit(ctx.expression(0)));
            paren.put("rparen", new ASTLeafNode("symbol", ")"));
            return paren;
        }

        if (ctx.expression().size() == 2) {

            ASTNode binary = new ASTNode("binary_expr");

            binary.put("left", visit(ctx.expression(0)));
            binary.put("op", new ASTLeafNode("keyword", ctx.getChild(1).getText()));
            binary.put("right", visit(ctx.expression(1)));

            return binary;
        }

        if (ctx.IN() != null) {

            ASTNode inExpr = new ASTNode("in_expr");
            inExpr.put("expr", visit(ctx.expression(0)));
            inExpr.put("inKw", new ASTLeafNode("keyword", "IN"));

            ASTListNode values = new ASTListNode("values");

            if (ctx.selectStatement() != null) {
                ASTNode sub = new ASTNode("subquery");
                sub.put("select", visit(ctx.selectStatement()));
                values.add(sub);
            } else {
                for (int i = 1; i < ctx.expression().size(); i++) {
                    values.add(visit(ctx.expression(i)));
                }
            }

            inExpr.put("values", values);
            return inExpr;
        }

        if (ctx.IS() != null) {

            ASTNode isExpr = new ASTNode("is_expr");
            isExpr.put("expr", visit(ctx.expression(0)));
            isExpr.put("isKw", new ASTLeafNode("keyword", "IS"));

            if (ctx.NOT() != null) {
                isExpr.put("notKw", new ASTLeafNode("keyword", "NOT"));
            }

            isExpr.put("nullKw", new ASTLeafNode("keyword", "NULL"));
            return isExpr;
        }

        if (ctx.BETWEEN() != null) {

            ASTNode between = new ASTNode("between_expr");
            between.put("expr", visit(ctx.expression(0)));
            between.put("betweenKw", new ASTLeafNode("keyword", "BETWEEN"));
            between.put("lower", visit(ctx.expression(1)));
            between.put("andKw", new ASTLeafNode("keyword", "AND"));
            between.put("upper", visit(ctx.expression(2)));

            return between;
        }

        if (ctx.EXISTS() != null) {

            ASTNode exists = new ASTNode("exists_expr");
            exists.put("existsKw", new ASTLeafNode("keyword", "EXISTS"));

            ASTNode sub = new ASTNode("subquery");
            sub.put("select", visit(ctx.selectStatement()));

            exists.put("subquery", sub);
            return exists;
        }

        if (ctx.selectStatement() != null) {

            ASTNode sub = new ASTNode("subquery_expr");
            sub.put("lparen", new ASTLeafNode("symbol", "("));
            sub.put("select", visit(ctx.selectStatement()));
            sub.put("rparen", new ASTLeafNode("symbol", ")"));

            return sub;
        }

        return new ASTNode("unknown_expr");
    }

//    @Override
//    public ASTNode visitPrimary(SQLParser.PrimaryContext ctx) {
//
//        if (ctx.INT_LITERAL() != null) {
//            return new ASTLeafNode("number", ctx.INT_LITERAL().getText());
//        }
//
//        if (ctx.STRING_LITERAL() != null) {
//            return new ASTLeafNode("string", ctx.STRING_LITERAL().getText());
//        }
//
//        if (ctx.USER_VARIABLE() != null) {
//            return new ASTLeafNode("variable", ctx.USER_VARIABLE().getText());
//        }
//
//        if (ctx.NULL() != null) {
//            return new ASTLeafNode("keyword", "NULL");
//        }
//
//        if (ctx.objectName() != null) {
//            ASTNode col = new ASTNode("column_ref");
//            col.put("name", new ASTLeafNode("identifier", ctx.objectName().getText()));
//            return col;
//        }
//
//        if (ctx.functionCall() != null) {
//            return visit(ctx.functionCall());
//        }
//
//        return new ASTNode("unknown_primary");
//    }

    @Override
    public ASTNode visitObjectName(SQLParser.ObjectNameContext ctx) {
        ASTNode obj = new ASTNode("object_name");
        ASTListNode parts = new ASTListNode("parts");

        for (var anyNameCtx : ctx.anyName()) {
            parts.add(new ASTLeafNode("identifier", anyNameCtx.getText()));
        }

        obj.put("parts", parts);
        return obj;
    }

    @Override
    public ASTNode visitSelectItem(SQLParser.SelectItemContext ctx) {
        ASTNode exprNode = visit(ctx.expression());

        if (ctx.anyName() != null) {
            ASTNode aliasNode = new ASTNode("alias");
            aliasNode.put("expr", exprNode);

            if (ctx.AS() != null) {
                aliasNode.put("asKw", new ASTLeafNode("keyword", "as"));
            }

            aliasNode.put("alias", new ASTLeafNode("identifier", ctx.anyName().getText()));
            return aliasNode;
        }

        return exprNode;
    }
    @Override
    public ASTNode visitTableSource(SQLParser.TableSourceContext ctx) {
        ASTNode node = new ASTNode("table_ref");

        node.put("table", visit(ctx.objectName()));

        if (ctx.anyName() != null) {
            ASTNode alias = new ASTNode("alias");

            alias.put("identifier", new ASTLeafNode("identifier", ctx.anyName().getText()));
            if (ctx.AS() != null) {
                alias.put("asKw", new ASTLeafNode("keyword", "AS"));
            }
            node.put("alias", alias);
        }

        return node;
    }


    private boolean isOperator(String text) {
        return text.equals("+") || text.equals("-") || text.equals("*") || text.equals("/") ||
                text.equals("=") || text.equals("<>") || text.equals("!=") ||
                text.equals("<") || text.equals(">") || text.equals("<=") || text.equals(">=") ||
                text.equals("AND") || text.equals("OR");
    }
}
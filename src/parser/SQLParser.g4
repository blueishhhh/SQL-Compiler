
parser grammar SQLParser;
options { tokenVocab = SQLLexer; }

program: (statement | comment | GO | SEMICOLON)* EOF;

comment: BLOCK_COMMENT | LINE_COMMENT;

statement
    : dmlStatement
    | ddlStatement
    | controlFlowStatement
    | declareStatement
    | execStatement
    | useStatement
    | blockStatement
    | SEMICOLON
    ;
blockStatement
    : BEGIN (statement | SEMICOLON)* END
    ;

useStatement: USE anyName GO?;

dmlStatement: selectStatement | updateStatement | deleteStatement | insertStatement;

selectStatement:
    SELECT
    (ALL | DISTINCT)?
    (TOP INT_LITERAL)?
    selectList
    (FROM tableSource (joinClause)*)?
    (WHERE whereCondition=expression)?
    (GROUP BY groupByList)?
    (HAVING havingCondition=expression)?
    (ORDER BY orderByList)?;

selectList: STAR | selectItem (COMMA selectItem)*;
selectItem: expression (AS? (anyName | STRING_LITERAL))?;

joinClause
    : (joinType)? JOIN tableSource (ON onCondition=expression)
    ;

joinType
    : INNER
    | LEFT (OUTER)?
    | RIGHT (OUTER)?
    | FULL (OUTER)?
    | CROSS
    ;

orderByList: orderByItem (COMMA orderByItem)*;
orderByItem: expression (ASC | DESC)?;

groupByList: expression (COMMA expression)*;

updateStatement: UPDATE tableSource SET assignment (COMMA assignment)* (WHERE whereCondition=expression)?;

insertStatement:
    INSERT INTO? tableSource
    (LPAREN anyName (COMMA anyName)* RPAREN)?
    (VALUES valueList (COMMA valueList)* | selectStatement);

valueList: LPAREN expression (COMMA expression)* RPAREN;
deleteStatement: DELETE FROM? tableSource (WHERE whereCondition=expression)?;

assignment: anyName EQ expression;

ddlStatement
    : CREATE TABLE objectName LPAREN columnDefinition (COMMA columnDefinition)* RPAREN
    | ALTER TABLE objectName ADD anyName dataType (NULL | NOT NULL)?
    | TRUNCATE TABLE objectName
    ;


columnDefinition
    : anyName dataType (IDENTITY)? (PRIMARY KEY)? (NOT? NULL)?
    ;
dataType: INT | BIGINT | NVARCHAR (LPAREN INT_LITERAL RPAREN)? | VARCHAR (LPAREN INT_LITERAL RPAREN)?;

controlFlowStatement
    : IF NOT? EXISTS? LPAREN selectStatement RPAREN statement (ELSE statement)?
    | BEGIN TRY (statement | SEMICOLON)* END TRY
      BEGIN CATCH (statement | SEMICOLON)* END CATCH
    ;

declareStatement
    : DECLARE declareItem (COMMA declareItem)*
    ;

declareItem
    : USER_VARIABLE dataType? (EQ expression)?
    ;
execStatement
    : EXEC anyName execArguments?
    ;

execArguments
    : expression (COMMA expression)*
    | LPAREN (expression (COMMA expression)*)? RPAREN
    ;


expression
    : primary
    | expression (STAR | SLASH) expression
    | expression (PLUS | MINUS) expression
    | expression (EQ | NEQ | LT | GT | LE | GE | LIKE) expression
    | expression (AND | OR) expression
    | expression IN LPAREN (expression (COMMA expression)* | selectStatement) RPAREN
    | expression IS NOT? NULL
    | expression BETWEEN expression AND expression
    | caseExpression   | LPAREN expression RPAREN

    | EXISTS LPAREN selectStatement RPAREN
    | LPAREN selectStatement RPAREN
    ;
caseExpression
    : CASE whenClause+ elseClause? END
    ;

whenClause
    : WHEN expression THEN expression
    ;

elseClause
    : ELSE expression
    ;

primary:
    INT_LITERAL
    | DECIMAL_LITERAL
    | STRING_LITERAL
    | USER_VARIABLE
    | SYSTEM_VARIABLE
    | NULL
    | functionCall
    | objectName
    ;

functionCall
    : aggregateFunction
    | scalarFunction
    ;

aggregateFunction:
    (AVG | MAX | MIN | SUM | COUNT) LPAREN (DISTINCT)? expression RPAREN
    | COUNT LPAREN STAR RPAREN
    ;

scalarFunction: anyName LPAREN (expression (COMMA expression)*)? RPAREN;

tableSource: objectName (AS? anyName)?;

objectName: anyName (DOT anyName (DOT anyName)?)?;
anyName: IDENTIFIER_NAME | QUOTED_IDENTIFIER | keywordAsIdentifier;
keywordAsIdentifier: (LIKE | CONCAT | AVG | SUM | COUNT | MIN | MAX| AS | SELECT | FROM | JOIN | ON | WHERE );



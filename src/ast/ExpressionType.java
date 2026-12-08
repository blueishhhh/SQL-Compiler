package ast;

public enum ExpressionType {
    IDENTIFIER,      // column name, table name
    NUMBER,          // numeric literal
    STRING,          // string literal
    BINARY_OP,       // +, -, *, /, =, <>, >, <, >=, <=, AND, OR
    UNARY_OP,        // NOT, +, -
    FUNCTION_CALL,   // COUNT(), SUM(), etc.
    AGGREGATE,       // Aggregate functions
    COLUMN_REF,      // table.column
    ALIAS,           // expression AS alias
    WILDCARD,        // *
    PARAMETER,       // @variable
    CASE,            // CASE expression
    WHEN_THEN,       // WHEN ... THEN ...
    ELSE,            // ELSE clause
    IS_NULL,         // IS NULL
    IS_NOT_NULL,     // IS NOT NULL
    IN,              // IN expression
    BETWEEN,         // BETWEEN expression
    EXISTS,          // EXISTS expression
    SUBQUERY,        // Subquery
    DATA_TYPE,       // INT, VARCHAR, etc.
    COLUMN_DEFINITION // Column definition in CREATE TABLE
}
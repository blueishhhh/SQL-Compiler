package ast;

public enum StatementType {
    SELECT,
    INSERT,
    UPDATE,
    DELETE,
    CREATE_TABLE,
    ALTER_TABLE,
    DROP_TABLE,
    CREATE_VIEW,
    ALTER_VIEW,
    DROP_VIEW,
    CREATE_INDEX,
    DROP_INDEX,
    DECLARE,
    SET,
    IF,
    BEGIN_END,
    TRY_CATCH,
    WHILE,
    EXEC,
    WITH_CTE,
    MERGE,
    TRUNCATE_TABLE
}
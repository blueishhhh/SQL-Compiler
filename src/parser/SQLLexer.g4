
lexer grammar SQLLexer;

// Keywords
SELECT: [Ss][Ee][Ll][Ee][Cc][Tt];
FROM: [Ff][Rr][Oo][Mm];
WHERE: [Ww][Hh][Ee][Rr][Ee];
GROUP: [Gg][Rr][Oo][Uu][Pp];
BY: [Bb][Yy];
ORDER: [Oo][Rr][Dd][Ee][Rr];
HAVING: [Hh][Aa][Vv][Ii][Nn][Gg];
TOP: [Tt][Oo][Pp];
AS: [Aa][Ss];
AND: [Aa][Nn][Dd];
OR: [Oo][Rr];
NOT: [Nn][Oo][Tt];
IN: [Ii][Nn];
IS: [Ii][Ss];
NULL: [Nn][Uu][Ll][Ll];
CASE: [Cc][Aa][Ss][Ee];
WHEN: [Ww][Hh][Ee][Nn];
THEN: [Tt][Hh][Ee][Nn];
ELSE: [Ee][Ll][Ss][Ee];
END: [Ee][Nn][Dd];
EXISTS: [Ee][Xx][Ii][Ss][Tt][Ss];
ASC: [Aa][Ss][Cc];
DESC: [Dd][Ee][Ss][Cc];
INSERT: [Ii][Nn][Ss][Ee][Rr][Tt];
INTO: [Ii][Nn][Tt][Oo];
VALUES: [Vv][Aa][Ll][Uu][Ee][Ss];
UPDATE: [Uu][Pp][Dd][Aa][Tt][Ee];
SET: [Ss][Ee][Tt];
DELETE: [Dd][Ee][Ll][Ee][Tt][Ee];
CREATE: [Cc][Rr][Ee][Aa][Tt][Ee];
ALTER: [Aa][Ll][Tt][Ee][Rr];
ADD: [Aa][Dd][Dd];
DROP: [Dd][Rr][Oo][Pp];
TABLE: [Tt][Aa][Bb][Ll][Ee];
CONSTRAINT: [Cc][Oo][Nn][Ss][Tt][Rr][Aa][Ii][Nn][Tt];
DECLARE: [Dd][Ee][Cc][Ll][Aa][Rr][Ee];
IF: [Ii][Ff];
BEGIN: [Bb][Ee][Gg][Ii][Nn];
TRY: [Tt][Rr][Yy];
CATCH: [Cc][Aa][Tt][Cc][Hh];
EXEC: [Ee][Xx][Ee][Cc];
EXECUTE: [Ee][Xx][Ee][Cc][Uu][Tt][Ee];
WITH: [Ww][Ii][Tt][Hh];
CURSOR: [Cc][Uu][Rr][Ss][Oo][Rr];
FOR: [Ff][Oo][Rr];
OPEN: [Oo][Pp][Ee][Nn];
FETCH: [Ff][Ee][Tt][Cc][Hh];
NEXT: [Nn][Ee][Xx][Tt];
CLOSE: [Cc][Ll][Oo][Ss][Ee];
DEALLOCATE: [Dd][Ee][Aa][Ll][Ll][Oo][Cc][Aa][Tt][Ee];
GO: [Gg][Oo];
JOIN: [Jj][Oo][Ii][Nn];

MAX:      [Mm][Aa][Xx];
MIN:      [Mm][Ii][Nn];
AVG:      [Aa][Vv][Gg];
SUM:      [Ss][Uu][Mm];
COUNT:    [Cc][Oo][Uu][Nn][Tt];
ALL:      [Aa][Ll][Ll];
DISTINCT: [Dd][Ii][Ss][Tt][Ii][Nn][Cc][Tt];
TRUNCATE: [Tt][Rr][Uu][Nn][Cc][Aa][Tt][Ee];
BETWEEN:  [Bb][Ee][Tt][Ww][Ee][Ee][Nn];
LIKE:     [Ll][Ii][Kk][Ee];
CONCAT:   [Cc][Oo][Nn][Cc][Aa][Tt];
USE:      [Uu][Ss][Ee];

OUTER:    [Oo][Uu][Tt][Ee][Rr];
INNER:    [Ii][Nn][Nn][Ee][Rr];
FULL:     [Ff][Uu][Ll][Ll];
LEFT:     [Ll][Ee][Ff][Tt];
RIGHT:    [Rr][Ii][Gg][Hh][Tt];
CROSS:    [Cc][Rr][Oo][Ss][Ss];
ON:       [Oo][Nn];
IDENTITY: [Ii][Dd][Ee][Nn][Tt][Ii][Tt][Yy];
PRIMARY:  [Pp][Rr][Ii][Mm][Aa][Rr][Yy];
KEY:      [Kk][Ee][Yy];
// Types
INT: [Ii][Nn][Tt];
BIGINT: [Bb][Ii][Gg][Ii][Nn][Tt];
NVARCHAR: [Nn][Vv][Aa][Rr][Cc][Hh][Aa][Rr];
VARCHAR: [Vv][Aa][Rr][Cc][Hh][Aa][Rr];

// Operators
PLUS_ASSIGN: '+=';
EQ: '=';
NEQ: '<>' | '!=';
LT: '<';
GT: '>';
LE: '<=';
GE: '>=';
PLUS: '+';
MINUS: '-';
STAR: '*';
SLASH: '/';
COMMA: ',';
SEMICOLON: ';';
DOT: '.';
LPAREN: '(';
RPAREN: ')';
LBRACKET: '[';
RBRACKET: ']';

// Identifiers
SYSTEM_VARIABLE: '@@' [a-zA-Z_][a-zA-Z0-9_]*;
USER_VARIABLE: '@' [a-zA-Z_][a-zA-Z0-9_]*;
QUOTED_IDENTIFIER: '[' (~[\]] | ']]')* ']';
IDENTIFIER_NAME: [a-zA-Z_#] [a-zA-Z0-9_#@]*;

// Literals
DECIMAL_LITERAL: [0-9]+ '.' [0-9]+;
STRING_LITERAL
    : [Nn]? '\''                             // optional N prefix, opening quote
      (
          ~['\\\r\n]                        // any char except ' or \ or newline
        | '\'\''                             // doubled single quote escapes
        | '\\' [btnrf'"\\]                   // standard backslash escapes
        | '\\' [\r\n]+                        // backslash + newline (line continuation)
        | '\\' .                               // any other escaped char
      )*
      '\''
    ;

// Hex digits for unicode escapes
fragment HEX: [0-9a-fA-F];

INT_LITERAL: [0-9]+;
// ابحث عن تعريف التعليقات واستبدله بهذا:
LINE_COMMENT
    : '--' ~[\r\n]* -> skip
    ;

BLOCK_COMMENT
    : '/*' .*? '*/' -> skip
    ;

// ملاحظة: اترك الفراغات WS كما هي بالـ skip لكي لا تزدحم الشجرة


WS: [ \t\r\n]+ -> skip;

//  COMMENTS (WITH NESTING)
// =====================

// entry point — start comment mode
MULTI_LINE_COMMENT
    : '/*' -> pushMode(MC)
    ;

// comment mode
mode MC;

// opening nested comment — increase depth
MC_OPEN
    : '/*' -> pushMode(MC)
    ;

// closing comment — decrease depth
MC_CLOSE
    : '*/' -> popMode
    ;

// comment body — consume but DO NOT glue to same token
MC_TEXT
    : . -> skip
    ;


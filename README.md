# SQL Compiler

A SQL compiler implemented in Java using **ANTLR 4.13.0** for lexical analysis and syntax parsing, with a custom **Abstract Syntax Tree (AST)** construction stage.

## Overview

The compiler processes SQL input through the following stages:

1. **Lexical Analysis:** The ANTLR lexer converts the SQL source into tokens according to the rules in `SQLLexer.g4`.
2. **Syntax Analysis:** The ANTLR parser analyzes the tokens using the grammar defined in `SQLParser.g4`.
3. **AST Construction:** `ASTBuilderVisitor` traverses the generated parse tree and builds a custom Abstract Syntax Tree using the classes in the `ast` package.

## Project Structure

```text
compiler1/
└── src/
    ├── ast/          # AST nodes, visitor, and AST builder
    ├── main/         # Application entry point
    ├── parser/       # ANTLR grammars and generated parser classes
    ├── input.sql     # SQL input example
    └── ast_output.txt
```

## Technologies

- Java
- ANTLR 4.13.0

## Running the Project

Open PowerShell in the project directory and execute:

```powershell
cd src

javac -cp ".;parser/antlr-4.13.0-complete.jar" parser/*.java ast/*.java main/Main.java

java -cp ".;parser/antlr-4.13.0-complete.jar" main.Main input.sql
```

## Regenerating the Parser

If you modify either grammar file, regenerate the ANTLR source files:

```powershell
cd src/parser

java -jar antlr-4.13.0-complete.jar -package parser -visitor SQLLexer.g4 SQLParser.g4
```

After regeneration, return to the `src` directory and compile the project again.
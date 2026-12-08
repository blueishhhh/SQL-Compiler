


package main;

import ast.ASTNode;
import ast.ASTBuilderVisitor;
import parser.SQLLexer;
import parser.SQLParser;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Main {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Usage: java Main <input_file>");
            return;
        }

        String inputFile = args[0];
        String outputFile = "ast_output.txt"; // The file where results will go

        try {
            // 1. Setup Lexer and Parser
            SQLLexer lexer = new SQLLexer(CharStreams.fromFileName(inputFile));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            SQLParser parser = new SQLParser(tokens);

            // 2. Build the Parse Tree
            ParseTree tree = parser.program();

            // 3. Visit the tree to build our AST
            ASTBuilderVisitor visitor = new ASTBuilderVisitor();
            ASTNode astRoot = visitor.visit(tree);

            // 4. Write to File
            // We use a custom print method or redirect the stream
            try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile, false))) {
                // Redirecting System.out temporarily is the easiest way
                // if your ASTNode.print uses System.out
                System.out.println("Compiling... Results saved to " + outputFile);

                // If you want to keep ASTNode.java simple, we can capture its output:
                printASTToFile(astRoot, "", writer);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Helper to handle the writing to file
    private static void printASTToFile(ASTNode node, String indent, PrintWriter writer) {
        if (node == null) return;

        writer.println(indent + node.getName() + " {");
        for (var entry : node.getFields().entrySet()) {
            Object v = entry.getValue();
            if (v == null) continue;

            if (v instanceof ASTNode childNode) {
                writer.print(indent + "  - " + entry.getKey() + ": ");
                printASTToFile(childNode, indent + "    ", writer);
            } else if (v instanceof java.util.List<?> list) {
                writer.println(indent + "  - " + entry.getKey() + ": [");
                for (Object item : list) {
                    if (item instanceof ASTNode nodeItem) {
                        printASTToFile(nodeItem, indent + "    ", writer);
                    }
                }
                writer.println(indent + "  ]");
            } else {
                writer.println(indent + "  - " + entry.getKey() + ": " + v);
            }
        }
        writer.println(indent + "}");
    }
}
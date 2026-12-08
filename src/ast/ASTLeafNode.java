package ast;

public class ASTLeafNode extends ASTNode {
    public ASTLeafNode(String name, String text) {
        super(name);
        put("text", text);
    }
}

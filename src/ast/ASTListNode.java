package ast;

import java.util.*;

public class ASTListNode extends ASTNode {
    public ASTListNode(String name) {
        super(name);
        put("items", new ArrayList<ASTNode>());
    }

    @SuppressWarnings("unchecked")
    public void add(ASTNode node) {
        ((List<ASTNode>) getFields().get("items")).add(node);
    }
}

package ast;

import java.util.*;

public class ASTNode {
    private final String name;
    private final Map<String, Object> fields = new LinkedHashMap<>();

    public ASTNode(String name) {
        this.name = name;
    }

    public void put(String key, Object value) {
        fields.put(key, value);
    }

    public String getName() {
        return name;
    }

    public Map<String, Object> getFields() {
        return fields;
    }

    public void print(String indent) {
        System.out.println(indent + name + " {");
        for (var entry : fields.entrySet()) {
            Object v = entry.getValue();
            if (v == null) continue; // Skip null values to prevent crash

            if (v instanceof ASTNode node) {
                System.out.print(indent + "  - " + entry.getKey() + ": ");
                node.print(indent + "    ");
            } else if (v instanceof List<?> list) {
                System.out.println(indent + "  - " + entry.getKey() + ": [");
                for (Object item : list) {
                    if (item instanceof ASTNode nodeItem) {
                        nodeItem.print(indent + "    ");
                    }
                }
                System.out.println(indent + "  ]");
            } else {
                System.out.println(indent + "  - " + entry.getKey() + ": " + v);
            }
        }
        System.out.println(indent + "}");
    }
}

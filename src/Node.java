import java.util.ArrayList;

public class Node {
    private final ArrayList<Node> children;
    private Node parent;
    private final char value;
    private int level;
    private boolean stopPoint;

    public Node(char value, Node parent, boolean stopPoint) {
        this.value = value;
        this.parent = parent;
        this.level = parent.level + 1;
        this.stopPoint = stopPoint;
        this.children = new ArrayList<>();
    }

    public Node() {
        parent = null;
        value = '☺';
        level = -1;
        this.children = new ArrayList<>();
    }

    public ArrayList<Node> getChildren() {
        return children;
    }
    public Node getParent() {
        return parent;
    }
    public char getValue() {
        return value;
    }
    public int getLevel() {
        return level;
    }
    public boolean isStopPoint() {
        return stopPoint;
    }

    public void setStopPoint(boolean stopPoint) {
        this.stopPoint = stopPoint;
    }

    public Node getChild(int index) {
        return children.get(index);
    }

    public Node append(String word) {
        char c = word.charAt(this.level + 1);
        boolean stopPoint = word.length() - 1 == this.level + 1;
        Node child = new Node(c, this, stopPoint);
        children.add(child);

        return child;
    }

    public int childrenHasChar(char c) {
        ArrayList<Node> children = getChildren();
        int i = 0;
        if (children == null) return -1;
        for (Node child : children) {
            if (child.getValue() == c) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public int totalNumberOfChildren() {
        int total = children.size();
        for (Node child : children) {
            total += child.totalNumberOfChildren();
        }
        return total;
    }
}

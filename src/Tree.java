import java.util.ArrayList;

public class Tree {
    private final Node root;

    private ArrayList<Node> stopPointsVisitedNodes;
    private ArrayList<Node> stopPoints;

    public Tree() {
        this.root = new Node();
    }
    public void insert(String word) {
        if (word == null || word.isEmpty())
            return;
        insert(word.toLowerCase(), root);
    }

    private void insert(String word, Node node) {
        if (word.length() == node.getLevel() + 1) {
            if (!node.isStopPoint()) node.setStopPoint(true);
            return;
        }

        char c = word.charAt(node.getLevel() + 1);
        int i = node.childrenHasChar(c);

        if (i == -1) {
            insert(word, node.append(word));
        } else {
            insert(word, node.getChild(i));
        }
    }

    public ArrayList<Node> getStopPoints() {
        return getStopPoints(root);
    }

    private ArrayList<Node> getStopPoints(Node node) {
        this.stopPointsVisitedNodes = new ArrayList<>();
        this.stopPoints = new ArrayList<>();

        while (stopPointsVisitedNodes.size() < node.totalNumberOfChildren()) {
            getStopPoint(node);
        }

        return stopPoints;
    }

    // gets to the first non-visited leaf of the tree
    private void getStopPoint(Node node) {
        this.stopPointsVisitedNodes.add(node);
        if (node.isStopPoint()) this.stopPoints.add(node);
        for (Node child : node.getChildren()) {
            if (!this.stopPointsVisitedNodes.contains(child)) {
                getStopPoint(child);
            }
        }
    }

    private String stopPointToString(Node node) {
        StringBuilder word = new StringBuilder();

        Node current = node;

        while (current.getLevel() != -1 /* root */) {
            word.append(current.getValue());
            current = current.getParent();
        }

        return word.reverse().toString();
    }

    public ArrayList<String> getWords() {
        ArrayList<String> words = new ArrayList<>();

        for (Node node : getStopPoints()) {
            words.add(stopPointToString(node));
        }

        return words;
    }

    public ArrayList<String> search(String word) {
        ArrayList<String> words = new ArrayList<>();

        Node keyNode = root;

        int i = 0;
        int charI;

        do  {
            charI = keyNode.childrenHasChar(word.charAt(i));
            i++;
            if (charI != -1) keyNode = keyNode.getChild(charI);
        } while (charI != -1 && i < word.length());

        for (Node node : getStopPoints(keyNode)) {
            words.add(stopPointToString(node));
        }

        return words;
    }
}

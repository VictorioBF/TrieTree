import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Tree tree = new Tree();

        tree.insert("teste");
        tree.insert("test");
        tree.insert("texto");
        tree.insert("batata");

        ArrayList<String> teste = tree.search("tes");
        System.out.println(teste);
    }
}
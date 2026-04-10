import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {

        BinaryTree<Association<String,String>> tree = new BinaryTree<>();

        BufferedReader br = new BufferedReader(new FileReader("diccionario.txt"));
        String line;

        while ((line = br.readLine()) != null) {
            line = line.replace("(", "").replace(")", "");
            String[] parts = line.split(",");

            String fr = parts[0].trim().toLowerCase();
            String es = parts[1].trim().toLowerCase();

            tree.insert(new Association<>(fr, es));
        }
        br.close();

        BufferedReader text = new BufferedReader(new FileReader("texto.txt"));

        while ((line = text.readLine()) != null) {
            String[] words = line.split(" ");

            for (String word : words) {
                String clean = word.toLowerCase().replace(".", "");

                Association<String,String> result =
                    tree.search(new Association<>(clean, ""));

                if (result != null) {
                    System.out.print(result.getValue() + " ");
                } else {
                    System.out.print("*" + word + "* ");
                }
            }
        }

        text.close();
    }
}
import java.util.Scanner;
import java.util.StringTokenizer;

public class Main {

    public static void tokenize(String sentence, String delimeter) {

        // Replace word delimiter with @
        String regex = "\\b" + delimeter + "\\b";
        String replaced = sentence.replaceAll(regex, "@");

        // Tokenizer splits with marker
        StringTokenizer st = new StringTokenizer(replaced, "@");

        System.out.println("Subsentences:");
        while (st.hasMoreTokens()) {
            System.out.println(st.nextToken().trim());
        }
    }

    public static void main (String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter sentence: ");
            String sentence = sc.nextLine();
            System.out.print("Enter delimeter: ");
            String delimeter = sc.nextLine();

            if (sentence.isEmpty() || delimeter.isEmpty()) {
                System.out.println("Invalid input! Sentence and delimeter cannot be empty.");
                return;
            }

            System.out.println();
            tokenize(sentence, delimeter);
        }
    }
}

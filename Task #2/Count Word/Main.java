import java.util.Scanner;

public class Main {

    public static int wordCount1(String sentence, String word){
        
        String[] parts = sentence.trim().split(" ");

        int count = 0;

        for (String part: parts){
            if(part.equals(word)){
                count ++;
            }
        }

        return count;
    }

    public static int wordCount2(String sentence, String word){
        int count = 0;
        int index = 0;

        while ((index = sentence.indexOf(word, index)) != -1) {
            count++;
            index += word.length(); // Move forward
        }

        return count;
    }

    public static void main (String[] args){
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter sentence: ");
            String sentence = sc.nextLine();
            System.out.print("Enter word: ");
            String word = sc.nextLine();


            if (sentence.isEmpty() || word.isEmpty()) {
                System.out.println("Invalid input! Sentence and word cannot be empty.");
                return;
            }

            int count1 = wordCount1(sentence, word);
            int count2 = wordCount2(sentence, word);
            
            System.out.println("First Method Count " + word + " : " + count1);
            System.out.println("Second Method Count " + word + " : " + count2);
            
        }
    }
}
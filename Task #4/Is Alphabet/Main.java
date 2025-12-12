import java.util.Scanner;
import java.util.function.Predicate;

public class Main {

    public static void checkString(String str, Predicate<Character> isValidCharacter) {
        boolean foundInvalid = false;
        for (int i = 0; i < str.length(); i++) {
            char currentChar = str.charAt(i);
            if (!isValidCharacter.test(currentChar)) {
                System.out.println("Non alphabetic character '" + currentChar + "' at index " + i);
                foundInvalid = true;
            }
        }
        if (!foundInvalid) {
            System.out.println("The string has been checked and no non alphabetic characters found \n");
        }
    }

    public static void main(String[] args) {
        Predicate<Character> isAlphabetic = ch -> Character.isAlphabetic(ch);

        try(Scanner input = new Scanner(System.in)) {
            System.out.println("Enter string to check: ");
            String str = input.nextLine();

            checkString(str, isAlphabetic);
        }
    }
}
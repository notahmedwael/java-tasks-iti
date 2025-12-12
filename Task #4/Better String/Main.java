import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter string 1: ");
            String s1 = sc.nextLine();
            System.out.println("Enter string 2: ");
            String s2 = sc.nextLine();

            String longer = StringUtils.betterString(s1, s2, (a, b) -> a.length() > b.length());
            System.out.println("Longer string: " + longer);

            String first = StringUtils.betterString(s1, s2, (a, b) -> a.compareTo(b) < 0);
            System.out.println("First alphabetically: " + first);
        }
    }
}
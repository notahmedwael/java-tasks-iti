package services;

import java.util.Scanner;

public class InputValidator {
    private static final Scanner sc = new Scanner(System.in);

    public static int readInt(String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine();
            if (input.matches("\\d+")) return Integer.parseInt(input);
            System.out.println("Please enter a valid integer.");
        }
    }

    public static String readString(String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim();
            if (!input.isBlank() && !input.matches("\\d+")) return input;
            System.out.println("Must contain at least one letter.");
        }
    }

    public static String readEmail(String msg) {
        while (true) {
            System.out.print(msg);
            String email = sc.nextLine().trim();
            if (email.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) return email;
            System.out.println("Invalid email format.");
        }
    }
}

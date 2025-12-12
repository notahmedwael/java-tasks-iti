import java.util.*;

public class Dictionary {

    static Map<Character, List<String>> dictionary = new HashMap<>();

    static {
        for (char c = 'a'; c <= 'z'; c++) {
            dictionary.put(c, new ArrayList<>());
        }
    }

    public static void run() {
        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n==== Welcome to dictionary application =====");
                System.out.println("1) Add A word");
                System.out.println("2) Remove A word");
                System.out.println("3) Search A word");
                System.out.println("4) Print all words");
                System.out.println("5) Print words by letter");
                System.out.println("6) Exit");
                System.out.print("\nPlease enter your choice: ");

                if (!input.hasNextInt()) {
                    System.out.println("Invalid input! Please enter a number 1-6.");
                    input.next(); // Clear invalid input
                    continue;
                }

                int choice = input.nextInt();
                input.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        System.out.print("Please enter the word: ");
                        String word = input.nextLine().trim();

                        // Helper method
                        if (containsNonAlphabetic(word)) {
                            System.out.println("Error: Word contains non-alphabetic characters");
                            break;
                        }

                        if (word.isEmpty()) {
                            System.out.println("Word cannot be empty");
                            break;
                        }

                        addWord(word);
                        break;

                    case 2:
                        System.out.print("Please enter the word: ");
                        String wordToRemove = input.nextLine().trim();

                        if (containsNonAlphabetic(wordToRemove)) {
                            System.out.println("Error: Word contains non-alphabetic characters");
                            break;
                        }

                        if (wordToRemove.isEmpty()) {
                            System.out.println("Word cannot be empty");
                            break;
                        }

                        removeWord(wordToRemove);
                        break;

                    case 3:
                        System.out.print("Please enter the word: ");
                        String wordToSearch = input.nextLine().trim();

                        if (containsNonAlphabetic(wordToSearch)) {
                            System.out.println("Error: Word contains non-alphabetic characters");
                            break;
                        }

                        if (wordToSearch.isEmpty()) {
                            System.out.println("Word cannot be empty");
                            break;
                        }

                        searchWord(wordToSearch);
                        break;

                    case 4:
                        printAllWords();
                        break;

                    case 5:
                        System.out.print("Please enter the letter you would like to search: ");
                        String letterInput = input.nextLine().trim();

                        if (letterInput.isEmpty()) {
                            System.out.println("Letter cannot be empty");
                            break;
                        }

                        if (letterInput.length() > 1) {
                            System.out.println("Please enter only one letter");
                            break;
                        }

                        char letter = letterInput.charAt(0);
                        if (!Character.isLetter(letter)) {
                            System.out.println("Invalid input! Please enter a letter.");
                            break;
                        }

                        printWordsByLetter(letter);
                        break;

                    case 6:
                        System.out.println("Goodbye");
                        input.close();
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice! Please enter a number 1-6.");
                }
            }
        }
    }

    // Helper method to check for non-alphabetic characters
    private static boolean containsNonAlphabetic(String word) {
        for (char c : word.toCharArray()) {
            if (!Character.isLetter(c)) {
                return true;
            }
        }
        return false;
    }

    public static void addWord(String word) {
        if (word.isEmpty()) {
            System.out.println("Word cannot be empty");
            return;
        }

        Character letter = Character.toLowerCase(word.charAt(0));
        if (dictionary.containsKey(letter)) {
            List<String> words = dictionary.get(letter);
            String lowercaseWord = word.toLowerCase();

            if (!words.contains(lowercaseWord)) {
                words.add(lowercaseWord);
                Collections.sort(words);
                System.out.println("'" + word + "' added to dictionary.");
            } else {
                System.out.println("Word already exists in dictionary.");
            }
        } else {
            System.out.println("Word must start with a letter A-Z.");
        }
    }

    public static void removeWord(String word) {
        if (word.isEmpty()) {
            System.out.println("Word cannot be empty");
            return;
        }

        Character alpha = Character.toLowerCase(word.charAt(0));
        String lowercaseWord = word.toLowerCase();

        if (dictionary.containsKey(alpha)) {
            List<String> words = dictionary.get(alpha);
            if (words.remove(lowercaseWord)) {
                System.out.println("Word removed successfully");
            } else {
                System.out.println("Word not found");
            }
        } else {
            System.out.println("Word not found");
        }
    }

    public static void searchWord(String word) {
        if (word.isEmpty()) {
            System.out.println("Word cannot be empty");
            return;
        }

        Character alpha = Character.toLowerCase(word.charAt(0));
        String lowercaseWord = word.toLowerCase();

        if (dictionary.containsKey(alpha)) {
            List<String> words = dictionary.get(alpha);
            if (words.contains(lowercaseWord)) {
                System.out.println("Word found");
            } else {
                System.out.println("Word not found");
            }
        } else {
            System.out.println("Word not found");
        }
    }

    public static void printAllWords() {
        boolean isEmpty = true;

        for (Map.Entry<Character, List<String>> entry : dictionary.entrySet()) {
            List<String> words = entry.getValue();
            if (!words.isEmpty()) {
                System.out.println(Character.toUpperCase(entry.getKey()) + ": " + String.join(", ", words));
                isEmpty = false;
            }
        }

        if (isEmpty) {
            System.out.println("Dictionary is empty!");
        }
    }

    public static void printWordsByLetter(Character letter) {
        letter = Character.toLowerCase(letter);

        if (dictionary.containsKey(letter)) {
            List<String> words = dictionary.get(letter);
            if (!words.isEmpty()) {
                System.out.println(Character.toUpperCase(letter) + ": " + String.join(", ", words));
            } else {
                System.out.println("No words found for letter '" + Character.toUpperCase(letter) + "'");
            }
        } else {
            System.out.println("Invalid letter!");
        }
    }
}
package services;

import entities.*;
import exceptions.ItemNotFoundException;

import java.util.ArrayList;
import java.util.Scanner;

public class AppRunner {

    // Libraries for Books and Magazines
    private static Library<Book> bookLibrary = new Library<>();
    private static Library<Magazine> magazineLibrary = new Library<>();

    // List of clients
    private static ArrayList<Client> clients = new ArrayList<>();

    private static final Scanner sc = new Scanner(System.in);

    public static void runMenu() {
        int choice;
        do {
            printMainMenu();
            choice = readInt("Choose an option: ");
            switch (choice) {
                case 1 -> manageLibraryItems();
                case 2 -> manageClients();
                case 0 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid option, try again.");
            }
        } while (choice != 0);
    }

    private static void printMainMenu() {
        System.out.println("\n--- LIBRARY MANAGEMENT SYSTEM ---");
        System.out.println("1. Manage Library Items");
        System.out.println("2. Manage Clients");
        System.out.println("0. Exit");
    }

    // LIBRARY ITEM MENU
    private static void manageLibraryItems() {
        int choice;
        do {
            printLibraryMenu();
            choice = readInt("Choose an option: ");
            switch (choice) {
                case 1 -> addLibraryItem();
                case 2 -> viewLibraryItem();
                case 3 -> updateLibraryItem();
                case 4 -> deleteLibraryItem();
                case 5 -> displayAllItems();
                case 0 -> System.out.println("Back to main menu...");
                default -> System.out.println("Invalid option, try again.");
            }
        } while (choice != 0);
    }

    private static void printLibraryMenu() {
        System.out.println("\n--- LIBRARY ITEMS MENU ---");
        System.out.println("1. Add Item (Book/Magazine)");
        System.out.println("2. View Item Details");
        System.out.println("3. Update Item");
        System.out.println("4. Delete Item");
        System.out.println("5. Display All Items");
        System.out.println("0. Back");
    }

    private static void addLibraryItem() {
        int type;
        System.out.println("1. Add Book");
        System.out.println("2. Add Magazine");
        type = readInt("Choose type: ");
        int id = readInt("Enter ID: ");
        String title = readString("Enter Title: ");
        String description = readString("Enter Description: ");
        double price = readDouble("Enter Price: ");
        int quantity = readInt("Enter Quantity: ");

        if (type == 1) {
            Book b = new Book(id, title, description, price, quantity);
            bookLibrary.addItem(b);
            System.out.println("Book added successfully!");
        } else if (type == 2) {
            Magazine m = new Magazine(id, title, description, price, quantity);
            magazineLibrary.addItem(m);
            System.out.println("Magazine added successfully!");
        } else {
            System.out.println("Invalid type selected!");
        }
    }

    private static void viewLibraryItem() {
        int type;
        type = readInt("View (1) Book or (2) Magazine? ");
        int id = readInt("Enter Item ID: ");
        try {
            if (type == 1) {
                Book b = bookLibrary.findItemById(id);
                b.getItemDetails();
            } else if (type == 2) {
                Magazine m = magazineLibrary.findItemById(id);
                m.getItemDetails();
            } else {
                System.out.println("Invalid type!");
            }
        } catch (ItemNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void updateLibraryItem() {
        int type = readInt("Update (1) Book or (2) Magazine? ");
        int id = readInt("Enter Item ID to update: ");
        try {
            if (type == 1) {
                Book b = bookLibrary.findItemById(id);
                b.setTitle(readString("Enter new Title: "));
                b.setDescription(readString("Enter new Description: "));
                b.setPrice(readDouble("Enter new Price: "));
                b.setQuantity(readInt("Enter new Quantity: "));
                System.out.println("Book updated successfully!");
            } else if (type == 2) {
                Magazine m = magazineLibrary.findItemById(id);
                m.setTitle(readString("Enter new Title: "));
                m.setDescription(readString("Enter new Description: "));
                m.setPrice(readDouble("Enter new Price: "));
                m.setQuantity(readInt("Enter new Quantity: "));
                System.out.println("Magazine updated successfully!");
            } else {
                System.out.println("Invalid type!");
            }
        } catch (ItemNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void deleteLibraryItem() {
        int type = readInt("Delete (1) Book or (2) Magazine? ");
        int id = readInt("Enter Item ID to delete: ");
        try {
            if (type == 1) {
                Book b = bookLibrary.findItemById(id);
                bookLibrary.removeItem(b);
                System.out.println("Book deleted successfully!");
            } else if (type == 2) {
                Magazine m = magazineLibrary.findItemById(id);
                magazineLibrary.removeItem(m);
                System.out.println("Magazine deleted successfully!");
            } else {
                System.out.println("Invalid type!");
            }
        } catch (ItemNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void displayAllItems() {
        System.out.println("\n--- Books ---");
        bookLibrary.displayAllItems();
        System.out.println("\n--- Magazines ---");
        magazineLibrary.displayAllItems();
    }

    // CLIENT MENU
    private static void manageClients() {
        int choice;
        do {
            printClientMenu();
            choice = readInt("Choose an option: ");
            switch (choice) {
                case 1 -> addClient();
                case 2 -> viewClient();
                case 3 -> updateClient();
                case 4 -> deleteClient();
                case 5 -> displayAllClients();
                case 0 -> System.out.println("Back to main menu...");
                default -> System.out.println("Invalid option, try again.");
            }
        } while (choice != 0);
    }

    private static void printClientMenu() {
        System.out.println("\n--- CLIENT MENU ---");
        System.out.println("1. Add Client");
        System.out.println("2. View Client Details");
        System.out.println("3. Update Client");
        System.out.println("4. Delete Client");
        System.out.println("5. Display All Clients");
        System.out.println("0. Back");
    }

    private static void addClient() {
        int id = readInt("Enter Client ID: ");
        String name = readString("Enter Client Name: ");
        String email = readValidEmail("Enter Client Email: ");
        clients.add(new Client(id, name, email));
        System.out.println("Client added successfully!");
    }

    private static void viewClient() {
        int id = readInt("Enter Client ID to view: ");
        Client client = clients.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
        if (client != null) {
            client.getClientDetails();
        } else {
            System.out.println("Client not found!");
        }
    }

    private static void updateClient() {
        int id = readInt("Enter Client ID to update: ");
        Client client = clients.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
        if (client != null) {
            client.setName(readString("Enter new Name: "));
            client.setEmail(readValidEmail("Enter new Email: "));
            System.out.println("Client updated successfully!");
        } else {
            System.out.println("Client not found!");
        }
    }


    private static void deleteClient() {
        int id = readInt("Enter Client ID to delete: ");
        Client client = clients.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
        if (client != null) {
            clients.remove(client);
            System.out.println("Client deleted successfully!");
        } else {
            System.out.println("Client not found!");
        }
    }

    private static void displayAllClients() {
        System.out.println("\n--- CLIENTS ---");
        for (Client client : clients) {
            client.getClientDetails();
        }
    }

    // INPUT VALIDATION
    private static int readInt(String prompt) {
        int value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Integer.parseInt(sc.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter an integer.");
            }
        }
    }

    private static double readDouble(String prompt) {
        double value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Double.parseDouble(sc.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static String readValidEmail(String prompt) {
        String email;
        String regex = "^[\\w-]+@[\\w.-]+\\.\\w+$"; // simple email regex
        while (true) {
            System.out.print(prompt);
            email = sc.nextLine().trim();
            if (email.matches(regex)) {
                return email;
            } else {
                System.out.println("Invalid email format! Please enter a valid email (e.g., user@example.com).");
            }
        }
    }

}

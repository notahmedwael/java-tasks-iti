package services;

import manager.LibraryItemManager;
import manager.ClientManager;
import model.*;

import java.util.ArrayList;
import java.util.List;
import exceptions.ItemNotFoundException;

public class AppRunner {

    private static final LibraryItemManager itemManager = new LibraryItemManager();
    private static final ClientManager clientManager = new ClientManager(new ArrayList<>());

    public static void runMenu() {
        int choice;
        do {
            System.out.println("\n--- LIBRARY SYSTEM ---");
            System.out.println("1. Manage Library Items");
            System.out.println("2. Manage Clients");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("0. Exit");
            choice = InputValidator.readInt("Choose: ");
            switch (choice) {
                case 1 -> manageLibraryItems();
                case 2 -> clientManager.manageClients();
                case 3 -> borrowItem();
                case 4 -> returnItem();
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid option.");
            }
        } while (choice != 0);
    }

    private static void manageLibraryItems() {
        int choice;
        do {
            System.out.println("\n--- LIBRARY ITEMS ---");
            System.out.println("1. Add Item");
            System.out.println("2. View Item");
            System.out.println("3. Update Item");
            System.out.println("4. Delete Item");
            System.out.println("5. Display All");
            System.out.println("0. Back");
            choice = InputValidator.readInt("Choose: ");
            switch (choice) {
                case 1 -> addLibraryItem();
                case 2 -> viewLibraryItem();
                case 3 -> updateLibraryItem();
                case 4 -> deleteLibraryItem();
                case 5 -> itemManager.displayAll();
            }
        } while (choice != 0);
    }

    private static void addLibraryItem() {
        int type = InputValidator.readInt("Add (1) Book or (2) Magazine? ");
        int id = InputValidator.readInt("ID: ");
        String title = InputValidator.readString("Title: ");
        int stock = InputValidator.readInt("Stock: ");
        try {
            if (type == 1) {
                String author = InputValidator.readString("Author: ");
                itemManager.create(new Book(id, title, stock, author));
                System.out.println("Book added successfully!");
            } else if (type == 2) {
                String category = InputValidator.readString("Category: ");
                itemManager.create(new Magazine(id, title, stock, category));
                System.out.println("Magazine added successfully!");
            } else {
                System.out.println("Invalid type.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void viewLibraryItem() {
        int type = InputValidator.readInt("View (1) Book or (2) Magazine? ");
        String typeStr = type == 1 ? "book" : type == 2 ? "magazine" : null;
        if (typeStr == null) { System.out.println("Invalid type."); return; }

        int id = InputValidator.readInt("Item ID: ");
        try {
            LibraryItem item = itemManager.readByType(id, typeStr);
            System.out.println(item.getItemDetails());
        } catch (ItemNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void updateLibraryItem() {
        int type = InputValidator.readInt("Update (1) Book or (2) Magazine? ");
        String typeStr = type == 1 ? "book" : type == 2 ? "magazine" : null;
        if (typeStr == null) return;

        int id = InputValidator.readInt("Item ID: ");
        try {
            LibraryItem existing = itemManager.readByType(id, typeStr);
            String title = InputValidator.readString("New Title: ");
            int stock = InputValidator.readInt("New Stock: ");
            if (typeStr.equals("book")) {
                String author = InputValidator.readString("New Author: ");
                itemManager.update(new Book(id, title, stock, author), typeStr);
            } else {
                String category = InputValidator.readString("New Category: ");
                itemManager.update(new Magazine(id, title, stock, category), typeStr);
            }
            System.out.println("Updated successfully!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void deleteLibraryItem() {
        int type = InputValidator.readInt("Delete (1) Book or (2) Magazine? ");
        String typeStr = type == 1 ? "book" : type == 2 ? "magazine" : null;
        if (typeStr == null) return;

        int id = InputValidator.readInt("Item ID: ");
        try {
            itemManager.delete(id, typeStr);
            System.out.println("Deleted successfully!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void borrowItem() {
        int clientId = InputValidator.readInt("Client ID: ");
        try {
            Client c = clientManager.getClientById(clientId);
            int type = InputValidator.readInt("Borrow (1) Book or (2) Magazine? ");
            String typeStr = type == 1 ? "book" : type == 2 ? "magazine" : null;
            if (typeStr == null) return;

            itemManager.displayAllByType(typeStr);
            int itemId = InputValidator.readInt("Item ID: ");
            LibraryItem item = itemManager.readByType(itemId, typeStr);

            if (!item.isAvailable()) { System.out.println("Out of stock."); return; }
            item.borrowOne();
            c.getBorrowedItems().add(item);
            System.out.println("Borrowed successfully!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void returnItem() {
        int clientId = InputValidator.readInt("Client ID: ");
        try {
            Client c = clientManager.getClientById(clientId);
            if (c.getBorrowedItems().isEmpty()) {
                System.out.println("No borrowed items.");
                return;
            }

            int type = InputValidator.readInt("Return (1) Book or (2) Magazine? ");
            String typeStr = type == 1 ? "book" : type == 2 ? "magazine" : null;
            if (typeStr == null) { System.out.println("Invalid type."); return; }

            List<LibraryItem> filtered = c.getBorrowedItems().stream()
                    .filter(item -> typeStr.equals("book") && item instanceof Book ||
                            typeStr.equals("magazine") && item instanceof Magazine)
                    .toList();

            if (filtered.isEmpty()) {
                System.out.println("No borrowed " + typeStr + "s to return.");
                return;
            }

            filtered.forEach(item -> System.out.println(item.getItemDetails()));
            int itemId = InputValidator.readInt("Item ID to return: ");
            LibraryItem item = filtered.stream()
                    .filter(i -> i.getId() == itemId)
                    .findFirst()
                    .orElse(null);

            if (item == null) { System.out.println("Item not borrowed or invalid ID."); return; }

            item.returnOne();
            c.getBorrowedItems().remove(item);
            System.out.println("Returned successfully!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

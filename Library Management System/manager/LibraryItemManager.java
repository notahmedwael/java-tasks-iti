package manager;

import model.Book;
import model.LibraryItem;
import model.Magazine;
import exceptions.ItemNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class LibraryItemManager {
    private final List<Book> books = new ArrayList<>();
    private final List<Magazine> magazines = new ArrayList<>();

    public List<Book> getBooks() { return books; }
    public List<Magazine> getMagazines() { return magazines; }

    public void create(LibraryItem item) {
        if (item instanceof Book) {
            if (books.stream().anyMatch(b -> b.getId() == item.getId()))
                throw new IllegalArgumentException("Book ID already exists.");
            books.add((Book) item);
        } else if (item instanceof Magazine) {
            if (magazines.stream().anyMatch(m -> m.getId() == item.getId()))
                throw new IllegalArgumentException("Magazine ID already exists.");
            magazines.add((Magazine) item);
        } else throw new IllegalArgumentException("Unknown item type.");
    }

    public LibraryItem readByType(int id, String type) throws ItemNotFoundException {
        if (type.equalsIgnoreCase("book")) {
            return books.stream()
                    .filter(b -> b.getId() == id)
                    .findFirst()
                    .orElseThrow(() -> new ItemNotFoundException("Book not found."));
        } else if (type.equalsIgnoreCase("magazine")) {
            return magazines.stream()
                    .filter(m -> m.getId() == id)
                    .findFirst()
                    .orElseThrow(() -> new ItemNotFoundException("Magazine not found."));
        } else throw new IllegalArgumentException("Invalid type.");
    }

    public void update(LibraryItem item, String type) throws ItemNotFoundException {
        LibraryItem old = readByType(item.getId(), type);
        if (type.equalsIgnoreCase("book")) {
            books.remove(old);
            books.add((Book) item);
        } else if (type.equalsIgnoreCase("magazine")) {
            magazines.remove(old);
            magazines.add((Magazine) item);
        }
    }

    public void delete(int id, String type) throws ItemNotFoundException {
        LibraryItem item = readByType(id, type);
        if (type.equalsIgnoreCase("book")) books.remove(item);
        else if (type.equalsIgnoreCase("magazine")) magazines.remove(item);
    }

    public void displayAllByType(String type) {
        if (type.equalsIgnoreCase("book")) {
            if (books.isEmpty()) System.out.println("No books available.");
            else books.forEach(b -> System.out.println(b.getItemDetails()));
        } else if (type.equalsIgnoreCase("magazine")) {
            if (magazines.isEmpty()) System.out.println("No magazines available.");
            else magazines.forEach(m -> System.out.println(m.getItemDetails()));
        } else System.out.println("Invalid type.");
    }

    public void displayAll() {
        System.out.println("\n--- BOOKS ---");
        displayAllByType("book");
        System.out.println("\n--- MAGAZINES ---");
        displayAllByType("magazine");
    }
}

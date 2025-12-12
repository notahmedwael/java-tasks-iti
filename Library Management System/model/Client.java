package model;

import java.util.ArrayList;
import java.util.List;

public class Client {
    private final int id;
    private String name;
    private String email;
    private final List<LibraryItem> borrowedItems = new ArrayList<>();

    public Client(int id, String name, String email) {
        setName(name);
        setEmail(email);
        this.id = id;
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) {
        if (name == null || name.isBlank() || !name.matches("[a-zA-Z ]+"))
            throw new IllegalArgumentException("Name must contain only letters.");
        this.name = name;
    }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$"))
            throw new IllegalArgumentException("Invalid email format.");
        this.email = email;
    }

    public List<LibraryItem> getBorrowedItems() { return borrowedItems; }

    public String getClientDetails() {
        return "Client | ID: " + id + " | Name: " + name + " | Email: " + email +
                " | Borrowed Items: " + borrowedItems.size();
    }
}

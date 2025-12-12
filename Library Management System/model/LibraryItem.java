package model;

public abstract class LibraryItem {
    private final int id;
    private String title;
    private int stock;

    public LibraryItem(int id, String title, int stock) {
        this.id = id;
        setTitle(title);
        setStock(stock);
    }

    public int getId() { return id; }

    public String getTitle() { return title; }

    public void setTitle(String title) {
        if (title == null || title.isBlank() || title.matches("\\d+"))
            throw new IllegalArgumentException("Title must contain at least one letter.");
        this.title = title;
    }

    public int getStock() { return stock; }

    public void setStock(int stock) {
        if (stock < 0) throw new IllegalArgumentException("Stock cannot be negative.");
        this.stock = stock;
    }

    public boolean isAvailable() { return stock > 0; }

    public void borrowOne() {
        if (stock == 0) throw new IllegalStateException("Item is out of stock.");
        stock--;
    }

    public void returnOne() { stock++; }

    public abstract String getItemDetails();
}

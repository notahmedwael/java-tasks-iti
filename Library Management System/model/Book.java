package model;

public class Book extends LibraryItem {
    private String author;

    public Book(int id, String title, int stock, String author) {
        super(id, title, stock);
        setAuthor(author);
    }

    public String getAuthor() { return author; }

    public void setAuthor(String author) {
        if (author == null || author.isBlank() || author.matches("\\d+"))
            throw new IllegalArgumentException("Author must contain letters.");
        this.author = author;
    }

    @Override
    public String getItemDetails() {
        return "Book | ID: " + getId() + " | Title: " + getTitle() +
                " | Author: " + author + " | Stock: " + getStock();
    }
}

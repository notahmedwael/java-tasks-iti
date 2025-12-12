package model;

public class Magazine extends LibraryItem {
    private String category;

    public Magazine(int id, String title, int stock, String category) {
        super(id, title, stock);
        setCategory(category);
    }

    public String getCategory() { return category; }

    public void setCategory(String category) {
        if (category == null || category.isBlank() || category.matches("\\d+"))
            throw new IllegalArgumentException("Category must contain letters.");
        this.category = category;
    }

    @Override
    public String getItemDetails() {
        return "Magazine | ID: " + getId() + " | Title: " + getTitle() +
                " | Category: " + category + " | Stock: " + getStock();
    }
}

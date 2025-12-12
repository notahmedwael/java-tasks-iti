package entities;

public abstract class LibraryItem {
    private int id;
    private String title;
    private String description;
    private double price;
    private int quantity;

    protected LibraryItem(){
    }

    public LibraryItem(int id, String title, String description, double price, int quantity) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId(){
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void getItemDetails(){
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "LibraryItem [id=" +
                id +
                ", title=" +
                title +
                ", description=" +
                description +
                ", price=" +
                price +
                ", quantity=" +
                quantity +
                "]";
    }
}

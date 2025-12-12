package entities;

public class Magazine extends LibraryItem {
    public Magazine(int id, String title, String description, double price, int quantity){
        super(id, title, description, price, quantity);
    }

    @Override
    public String toString() {
        return "Magazine [id=" +
                this.getId() +
                ", title=" +
                this.getTitle() +
                ", description=" +
                this.getDescription() +
                ", price=" +
                this.getPrice() +
                ", quantity=" +
                this.getQuantity() +
                "]";
    }
}

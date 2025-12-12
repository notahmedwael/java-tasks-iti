package entities;

public class Book extends LibraryItem {
    public Book(int id, String title, String description, double price, int quantity){
        super(id,  title, description, price, quantity);
    }


    @Override
    public String toString() {
        return "Book [id=" +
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

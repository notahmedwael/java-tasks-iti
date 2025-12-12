package services;

import entities.LibraryItem;
import exceptions.ItemNotFoundException;

import java.util.ArrayList;

public class Library <T extends LibraryItem> {
    private ArrayList<T> items = new ArrayList<>();

    public Library() {
        items = new ArrayList<>();
    }

    public ArrayList<T> getItems() {
        return items;
    }

    public void setItems(ArrayList<T> items) {
        this.items = items;
    }

    public void addItem(T item) {
        items.add(item);
    }
    public void removeItem(T item) {
        items.remove(item);
    }

    public int getSize() {
        return items.size();
    }

    public T findItemById(int id) throws ItemNotFoundException {
        for (T item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        throw new ItemNotFoundException("Library item with ID " + id + " not found.");
    }

    public T findItemByName(String name) throws ItemNotFoundException {
        for (T item : items) {
            if (item.getTitle().equals(name)) {
                return item;
            }
        }
        throw new ItemNotFoundException("Library item with name " + name + " not found.");
    }

    public void displayAllItems() {
        for (T item : items) {
            item.getItemDetails();
        }
    }

    @Override
    public String toString() {
        return "Library{" + "items=" + items + ", size=" + items.size() + '}';
    }
}

package interfaces;

import exceptions.ItemNotFoundException;
import model.LibraryItem;

public interface LibraryItemCRUD {
    void create(LibraryItem item);
    LibraryItem read(int id) throws ItemNotFoundException;
    void update(LibraryItem item, String type) throws ItemNotFoundException;
    void delete(int id, String type) throws ItemNotFoundException;
}

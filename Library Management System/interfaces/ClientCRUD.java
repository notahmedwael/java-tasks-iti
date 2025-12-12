package interfaces;

import exceptions.ItemNotFoundException;

public interface ClientCRUD<T> {
    void create(T item);
    T read(int id) throws ItemNotFoundException;
    void update(T item) throws ItemNotFoundException;
    void delete(int id) throws ItemNotFoundException;
}

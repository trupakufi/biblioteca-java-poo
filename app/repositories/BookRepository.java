package app.core.repositories;

import app.core.Book;
import java.util.List;

public interface BookRepository {
    Book save(Book book);
    Book findByIsbn(String isbn);
    List<Book> findAll();
    boolean delete(String isbn);
    boolean update(String isbn, Book updatedBook);
}

package app.adapters.memory;

import app.core.Book;
import app.core.repositories.BookRepository;

import java.util.ArrayList;
import java.util.List;

public class MemoryBookRepository implements BookRepository {

    private List<Book> books = new ArrayList<>();

    @Override
    public Book save(Book book) {
        books.add(book);
        return book;
    }

    @Override
    public Book findByIsbn(String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) return b;
        }
        return null;
    }

    @Override
    public List<Book> findAll() {
        return books;
    }

    @Override
    public boolean delete(String isbn) {
        Book book = findByIsbn(isbn);
        if (book != null) {
            books.remove(book);
            return true;
        }
        return false;
    }

    @Override
    public boolean update(String isbn, Book updatedBook) {
        Book existing = findByIsbn(isbn);
        if (existing != null) {
            existing.setTitle(updatedBook.getTitle());
            existing.setAuthor(updatedBook.getAuthor());
            existing.setIsbn(updatedBook.getIsbn());
            existing.setCopies(updatedBook.getCopies());
            return true;
        }
        return false;
    }
}

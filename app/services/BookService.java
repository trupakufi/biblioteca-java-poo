package app.services;

import app.core.Book;
import app.core.repositories.BookRepository;

import java.util.List;

public class BookService {

    private BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public Book addBook(String title, String author, String isbn, int copies) {
        Book book = new Book(title, author, isbn, copies);
        return repository.save(book);
    }

    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    public Book findByIsbn(String isbn) {
        return repository.findByIsbn(isbn);
    }

    public boolean updateBook(String isbn, String newTitle, String newAuthor, String newIsbn, int newCopies) {
        Book updated = new Book(newTitle, newAuthor, newIsbn, newCopies);
        return repository.update(isbn, updated);
    }

    public boolean removeBook(String isbn) {
        return repository.delete(isbn);
    }
}

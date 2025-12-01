package app;

import app.core.Book;
import app.core.User;
import app.core.Loan;
import app.core.Person;

import app.adapters.mysql.MySQLBookRepository;
import app.adapters.mysql.MySQLUserRepository;
import app.adapters.mysql.MySQLLoanRepository;

import app.services.BookService;
import app.services.UserService;
import app.services.LoanService;

import java.sql.Connection;
import java.util.List;

public class LibraryMySQL {

    private BookService bookService;
    private UserService userService;
    private LoanService loanService;

    public LibraryMySQL(Connection conn) {
        // Criar repositórios MySQL
        MySQLBookRepository bookRepo = new MySQLBookRepository(conn);
        MySQLUserRepository userRepo = new MySQLUserRepository(conn);
        MySQLLoanRepository loanRepo = new MySQLLoanRepository(conn, userRepo, bookRepo);

        // Criar services usando os repositórios MySQL
        this.bookService = new BookService(bookRepo);
        this.userService = new UserService(userRepo);
        this.loanService = new LoanService(loanRepo, userService, bookService);
    }

    // ---------- Getters ----------
    public BookService getBookService() { return bookService; }
    public UserService getUserService() { return userService; }
    public LoanService getLoanService() { return loanService; }

    // ---------- Operações de alto nível ----------
    public Book registerBook(String title, String author, String isbn, int copies) {
        return bookService.addBook(title, author, isbn, copies);
    }

    public User registerUser(String name, String idNumber, int borrowLimit) {
        return userService.addUser(name, idNumber, borrowLimit);
    }

    public Loan borrowBook(String userId, String isbn) {
        return loanService.borrowBook(userId, isbn);
    }

    public boolean returnBook(Loan loan) {
        return loanService.returnBook(loan);
    }

    public void listAllBooks() {
        for (Book book : bookService.getAllBooks()) {
            System.out.println("Título: " + book.getTitle() +
                               " | Autor: " + book.getAuthor() +
                               " | ISBN: " + book.getIsbn() +
                               " | Cópias: " + book.getCopies());
        }
    }

    public void listAllUsers() {
        for (User u : userService.getAllUsers()) {
            System.out.println("Nome: " + u.getName() +
                               " | ID: " + u.getIdNumber());
        }
    }

    public void listAllLoans() {
        for (Loan loan : loanService.getAllLoans()) {
            System.out.println(loan);
        }
    }
}

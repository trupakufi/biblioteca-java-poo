package app;

import app.core.Book;
import app.core.User;
import app.core.Loan;
import app.core.Person;

import app.adapters.memory.MemoryBookRepository;
import app.adapters.memory.MemoryUserRepository;
import app.adapters.memory.MemoryLoanRepository;

import app.services.BookService;
import app.services.UserService;
import app.services.LoanService;

import java.util.List;

public class Library {
    private BookService bookService;
    private UserService userService;
    private LoanService loanService;

    public Library() {
        this(new BookService(new MemoryBookRepository()),
             new UserService(new MemoryUserRepository()),
             new LoanService(new MemoryLoanRepository(), null, null));
    }

    public UserService getUserService() { return userService; }
    public BookService getBookService() { return bookService; }
    public LoanService getLoanService() { return loanService; }

    public Library(BookService bookService, UserService userService, LoanService loanService) {
        this.bookService = bookService;
        this.userService = userService;
        this.loanService = loanService;

        if (loanService.getUserService() == null) {
            loanService.setUserService(this.userService);
        }
        if (loanService.getBookService() == null) {
            loanService.setBookService(this.bookService);
        }
    }   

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
        for (User u: userService.getAllUsers()) {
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

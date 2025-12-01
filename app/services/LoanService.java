package app.services;

import app.core.Book;
import app.core.User;
import app.core.Loan;

import app.core.repositories.LoanRepository;

import java.util.List;

public class LoanService {
    private LoanRepository repository;
    private UserService userService;
    private BookService bookService;

    public void setUserService(UserService us){ this.userService=us; }
    public void setBookService(BookService bs){ this.bookService=bs; }
    
    public UserService getUserService(){ return userService; }
    public BookService getBookService(){ return bookService; }

    public LoanService(LoanRepository repository, UserService userService, BookService bookService) {
        this.repository = repository;
        this.userService = userService;
        this.bookService = bookService;
    }

    private int countActiveLoans(User user) {
        return (int) repository.findActive().stream()
                .filter(l -> l.getUser().getIdNumber().equals(user.getIdNumber()))
                .count();
    }

    public Loan borrowBook(String userId, String isbn) {
        User user = userService.findById(userId);
        Book book = bookService.findByIsbn(isbn);

        if (user == null || book == null) return null;
        if (countActiveLoans(user) >= user.getBorrowLimit()) return null;
        if (book.getCopies() <= 0) return null;

        Loan loan = new Loan(user, book);
        repository.save(loan);
        book.setCopies(book.getCopies() - 1);
        return loan;
    }

    public boolean returnBook(Loan loan) {
        if (loan != null && loan.isActive()) {
            loan.returnBook();
            loan.getBook().setCopies(loan.getBook().getCopies() + 1);
            return true;
        }
        return false;
    }

    public List<Loan> getAllLoans() {
        return repository.findAll();
    }

    public List<Loan> getActiveLoans() {
        return repository.findActive();
    }

    public List<Loan> getLoansByUser(String userId) {
        return repository.findByUser(userId);
    }
}

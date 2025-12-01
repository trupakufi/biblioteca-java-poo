package app.core;

import java.time.LocalDateTime;
import java.time.LocalDate;

public class Loan {
    private User user;
    private Book book;
    private LocalDate loanDate;
    private LocalDate returnDate;
    private boolean active;

    public Loan(User user, Book book) {
        this.user = user;
        this.book = book;
        this.loanDate = LocalDate.now();
        this.returnDate = null;
        this.active = true;
    }

    public User getUser() {
        return user;
    }

    public Book getBook() {
        return book;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isActive() {
        return active;
    }

    public void returnBook() {
        this.returnDate = LocalDate.now();
        this.active = false;
    }

    @Override
    public String toString() {
        return "Loan{user=" + user.getName() + ", book=" + book.getTitle() + ", date=" + loanDate + "}";
    }

}

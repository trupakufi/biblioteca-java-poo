package app;

import app.core.Book;
import app.core.User;
import app.core.Loan;

import java.util.List;

public class MainTest {
    public static void main(String[] args) {
        Library library = new Library();

        library.registerUser("João", "U001", 3);
        library.registerBook("Clean Code", "Robert Martin", "ISBN123", 5);

        Loan loan = library.borrowBook("U001", "ISBN123");

        library.listAllLoans();
    }
}

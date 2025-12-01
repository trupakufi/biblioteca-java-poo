package app.adapters.mysql;

import app.core.Book;
import app.core.User;
import app.core.Loan;

import app.core.repositories.LoanRepository;
import app.core.repositories.UserRepository;
import app.core.repositories.BookRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class MySQLLoanRepository implements LoanRepository {

    private Connection conn;
    private UserRepository userRepo;
    private BookRepository bookRepo;

    public MySQLLoanRepository(Connection conn, UserRepository userRepo, BookRepository bookRepo) {
        this.conn = conn;
        this.userRepo = userRepo;
        this.bookRepo = bookRepo;
    }

    @Override
    public Loan save(Loan loan) {
        String sql = "INSERT INTO loans (user_id, isbn, loan_date, return_date, active) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, loan.getUser().getIdNumber());
            stmt.setString(2, loan.getBook().getIsbn());
            stmt.setDate(3, Date.valueOf(loan.getLoanDate()));
            stmt.setDate(4, loan.getReturnDate() != null ? Date.valueOf(loan.getReturnDate()) : null);
            stmt.setBoolean(5, loan.isActive());
            stmt.executeUpdate();
            return loan;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Loan> findAll() {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT * FROM loans";
        try (Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                User user = userRepo.findById(rs.getString("user_id"));
                Book book = bookRepo.findByIsbn(rs.getString("isbn"));
                if (user != null && book != null) {
                    Loan loan = new Loan(user, book);
                    loan.returnBook(); // ajustar ativo
                    if (rs.getBoolean("active")) {
                        loan = new Loan(user, book); // se ativo, criar novo empréstimo
                    }
                    loans.add(loan);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return loans;
    }

    @Override
    public List<Loan> findActive() {
        List<Loan> activeLoans = new ArrayList<>();
        String sql = "SELECT * FROM loans WHERE active = TRUE";
        try (Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                User user = userRepo.findById(rs.getString("user_id"));
                Book book = bookRepo.findByIsbn(rs.getString("isbn"));
                if (user != null && book != null) {
                    activeLoans.add(new Loan(user, book));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return activeLoans;
    }

    @Override
    public List<Loan> findByUser(String userId) {
        List<Loan> userLoans = new ArrayList<>();
        String sql = "SELECT * FROM loans WHERE user_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                User user = userRepo.findById(rs.getString("user_id"));
                Book book = bookRepo.findByIsbn(rs.getString("isbn"));
                if (user != null && book != null) {
                    userLoans.add(new Loan(user, book));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return userLoans;
    }
}

package app.core.repositories;

import app.core.Loan;
import java.util.List;

public interface LoanRepository {
    Loan save(Loan loan);
    List<Loan> findAll();
    List<Loan> findActive();
    List<Loan> findByUser(String userId);
}

package app.adapters.memory;

import app.core.Loan;
import app.core.repositories.LoanRepository;

import java.util.ArrayList;
import java.util.List;

public class MemoryLoanRepository implements LoanRepository {

    private List<Loan> loans = new ArrayList<>();

    @Override
    public Loan save(Loan loan) {
        loans.add(loan);
        return loan;
    }

    @Override
    public List<Loan> findAll() {
        return loans;
    }

    @Override
    public List<Loan> findActive() {
        List<Loan> active = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.isActive()) active.add(loan);
        }
        return active;
    }

    @Override
    public List<Loan> findByUser(String userId) {
        List<Loan> userLoans = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.getUser().getIdNumber().equals(userId)) userLoans.add(loan);
        }
        return userLoans;
    }
}

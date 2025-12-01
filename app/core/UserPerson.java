package app.core;

public class UserPerson extends Person {
    private int borrowLimit;

    public UserPerson(String name, String idNumber, int borrowLimit) {
        super(name, idNumber);
        this.borrowLimit = borrowLimit;
    }

    public int getBorrowLimit() {
        return borrowLimit;
    }

    public void setBorrowLimit(int borrowLimit) {
        this.borrowLimit = borrowLimit;
    }

    @Override
    public String getRoleDescription() {
        return "Usuário da biblioteca com limite de " + borrowLimit + " empréstimos.";
    }
}

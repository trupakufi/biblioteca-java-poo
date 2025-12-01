package app.core;

public class User {
    private String name;
    private String idNumber;
    private int borrowLimit;

    public User(String name, String idNumber, int borrowLimit) {
        this.name = name;
        this.idNumber = idNumber;
        this.borrowLimit = borrowLimit;
    }

    public String getName() {
        return name;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public int getBorrowLimit() {
        return borrowLimit;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    public void setBorrowLimit(int borrowLimit) {
        this.borrowLimit = borrowLimit;
    }
}

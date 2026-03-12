package airline.model;
import airline.enums.AccountStatus;

public class Account {
    private String        id;
    private String        password;
    private AccountStatus status;
    public Account(String id, String password) {
        this.id       = id;
        this.password = password;
        this.status   = AccountStatus.ACTIVE;   // default on creation
    }
    public boolean resetPassword() {
        System.out.println("[Account] Password reset requested for account: " + id);
        return true;
    }
    public String        getId()       { return id; }
    public AccountStatus getStatus()   { return status; }
    public void setStatus(AccountStatus status) { this.status = status; }
    public boolean validatePassword(String input) {
        return this.password.equals(input);
    }

    @Override
    public String toString() {
        return "Account{id='" + id + "', status=" + status + "}";
    }
}

import java.math.BigDecimal;

public class BankAccount {

    private final Long id;
    private BigDecimal balance;
    private final Object lock = new Object();

    public BankAccount(Long id, BigDecimal balance) {
        this.id = id;
        this.balance = balance;
    }

    public synchronized void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0) {
            balance = balance.add(amount);
        }
    }

    public synchronized boolean withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0 &&
                balance.compareTo(amount) >= 0) {
            balance = balance.subtract(amount);
            return true;
        }
        return false;
    }

    public synchronized BigDecimal getBalance() {
        return balance;
    }

    public Long getId() {
        return id;
    }

    public Object getLock() {
        return lock;
    }
}

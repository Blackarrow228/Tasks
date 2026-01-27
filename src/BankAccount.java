import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicLong;

public class BankAccount {

    private final AtomicLong id;
    private BigDecimal balance;

    public BankAccount(AtomicLong id, BigDecimal balance) {
        this.id = id;
        this.balance = balance;
    }

    public synchronized void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0) {
            balance = balance.add(amount);
        }
    }

    public synchronized void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0 &&
                balance.compareTo(amount) >= 0) {
            balance = balance.subtract(amount);
        }
    }

    public synchronized BigDecimal getBalance() {
        return balance;
    }

    public AtomicLong getId() {
        return id;
    }
}

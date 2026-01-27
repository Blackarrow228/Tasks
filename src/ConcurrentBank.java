import java.math.BigDecimal;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class ConcurrentBank {

    private final ConcurrentHashMap<Long, BankAccount> bankAccounts;
    private final AtomicLong accountIdGenerator;

    public ConcurrentBank() {
        this.bankAccounts = new ConcurrentHashMap<>();
        this.accountIdGenerator = new AtomicLong(1);
    }

    public BankAccount createAccount(BigDecimal balance) {
        long accountId = accountIdGenerator.getAndIncrement();
        BankAccount account = new BankAccount(accountId, balance);
        bankAccounts.put(accountId, account);
        return account;
    }

    public BankAccount createAccount(double balance) {
        return createAccount(BigDecimal.valueOf(balance));
    }

    public void transfer(BankAccount fromAccount, BankAccount toAccount, BigDecimal amount) {
        if (fromAccount == null || toAccount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            return;
        }

        long fromId = fromAccount.getId();
        long toId = toAccount.getId();

        if (fromId < toId) {
            synchronized (fromAccount.getLock()) {
                synchronized (toAccount.getLock()) {
                    performTransfer(fromAccount, toAccount, amount);
                }
            }
        } else if (fromId > toId) {
            synchronized (toAccount.getLock()) {
                synchronized (fromAccount.getLock()) {
                    performTransfer(fromAccount, toAccount, amount);
                }
            }
        }
    }

    private static void performTransfer(BankAccount fromAccount, BankAccount toAccount, BigDecimal amount) {
        if (fromAccount.getBalance().compareTo(amount) >= 0) {
            fromAccount.withdraw(amount);
            toAccount.deposit(amount);
            System.out.printf("Перевод: %s -> %s на сумму %s%nИтоговый баланс счета %s: %s%nИтоговый баланс счета %s: %s%n",
                    fromAccount.getId(), toAccount.getId(), amount,
                    fromAccount.getId(), fromAccount.getBalance(),
                    toAccount.getId(), toAccount.getBalance());
        }
    }

    public void transfer(BankAccount fromAccount, BankAccount toAccount, double amount) {
        transfer(fromAccount, toAccount, BigDecimal.valueOf(amount));
    }

    public BigDecimal getTotalBalance() {
        return bankAccounts.values().stream()
                .map(BankAccount::getBalance)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}

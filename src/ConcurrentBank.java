import java.math.BigDecimal;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class ConcurrentBank {

    private final ConcurrentHashMap<Long, BankAccount> bankAccounts;
    private final AtomicLong accountIdGenerator;

    public ConcurrentBank() {
        this.bankAccounts = new ConcurrentHashMap<>();
        this.accountIdGenerator = new AtomicLong();
    }

    private BankAccount createAccount(BigDecimal balance) {
        long accountId = accountIdGenerator.incrementAndGet();
        BankAccount account = new BankAccount(new AtomicLong(accountId), balance);
        bankAccounts.put(accountId, account);
        return account;
    }

    public synchronized BankAccount createAccount(double balance) {
        return createAccount(BigDecimal.valueOf(balance));
    }

    private void transfer(BankAccount fromAccount, BankAccount toAccount, BigDecimal amount) {
        if (fromAccount == null || toAccount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            return;
        }

        int fromHash = System.identityHashCode(fromAccount);
        int toHash = System.identityHashCode(toAccount);

        if (fromHash < toHash) {
            synchronized (fromAccount.getId()) {
                synchronized (toAccount.getId()) {
                    performTransfer(fromAccount, toAccount, amount);
                }
            }
        } else if (fromHash > toHash) {
            synchronized (toAccount.getId()) {
                synchronized (fromAccount.getId()) {
                    performTransfer(fromAccount, toAccount, amount);
                }
            }
        }
    }

    private void performTransfer(BankAccount fromAccount, BankAccount toAccount, BigDecimal amount) {
        if (fromAccount.getBalance().compareTo(amount) >= 0) {
            fromAccount.withdraw(amount);
            toAccount.deposit(amount);
            System.out.printf("Перевод: %s -> %s на сумму %s\nИтоговый баланс счета %s: %s\nИтоговый баланс счета %s: %s\n",
                    fromAccount.getId(), toAccount.getId(), amount,
                    fromAccount.getId(), fromAccount.getBalance(),
                    toAccount.getId(), toAccount.getBalance());
        } else {
            System.out.println("недостаточно средств для перевода");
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

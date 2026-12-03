
interface BankAccount {
    void withdraw(double amount);
}

class SavingsAccount implements BankAccount {
    private double balance = 10000;

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance: Rs." + balance);
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

// Decorator pattern
class AccountDecorator implements BankAccount {
    protected final BankAccount account;

    AccountDecorator(BankAccount account) {
        this.account = account;
    }

    @Override
    public void withdraw(double amount) {
        account.withdraw(amount);
    }
}

class NotificationDecorator extends AccountDecorator {
    NotificationDecorator(BankAccount account) {
        super(account);
    }

    @Override
    public void withdraw(double amount) {
        account.withdraw(amount);
        System.out.println("Transaction notification sent");
    }
}

// Observer pattern
interface Observer {
    void update(String message);
}

class Customer implements Observer {
    @Override
    public void update(String message) {
        System.out.println("Customer notification: " + message);
    }
}

class Bank {
    private Observer observer;

    void addObserver(Observer observer) {
        this.observer = observer;
    }

    void notifyCustomer(String message) {
        if (observer != null) {
            observer.update(message);
        }
    }
}

public class BankingApplication {
    public static void main(String[] args) {
        BankAccount account =
            new NotificationDecorator(new SavingsAccount());

        account.withdraw(2000);

        Bank bank = new Bank();
        bank.addObserver(new Customer());
        bank.notifyCustomer("Bank transaction completed");
    }
}

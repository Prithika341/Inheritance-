 
class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    BankAccount(int number, String name, double balance) {
        this.accountNumber = number;
        this.holderName = name;
        this.balance = balance;
    }

    BankAccount(BankAccount obj) {
        this(obj.accountNumber, obj.holderName, obj.balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    SavingsAccount(BankAccount obj, double rate, double min) {
        super(obj);
        interestRate = rate;
        minimumBalance = min;
    }

    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= minimumBalance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Withdrawal Rejected");
        }
    }

    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("Interest Added: " + interest);
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class BankUpgrade {
    public static void main(String[] args) {
        BankAccount b = new BankAccount(1001, "Arun", 10000);

        SavingsAccount s = new SavingsAccount(b, 5, 2000);

        s.display();

        System.out.println("\nWithdrawal Tests:");
        s.withdraw(3000);
        s.withdraw(6000);

        s.creditInterest();

        System.out.println("Final Balance: " + s.balance);
    }
}

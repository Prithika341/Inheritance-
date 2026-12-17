
class Account {

    String name;
    double balance;

    Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void transfer(double amount, Account to) {
        transfer(amount, to, "Normal Transfer", false);
    }

    void transfer(double amount, Account to, String remark) {
        transfer(amount, to, remark, false);
    }

    void transfer(double amount, Account to, boolean notifyBySms) {
        transfer(amount, to, "Bank Transfer", notifyBySms);
    }

    void transfer(Account to, double amount) {
        transfer(amount, to);
    }

    private void transfer(double amount, Account to,
                          String remark, boolean notifyBySms) {

        if (amount <= 0 || amount > balance) {
            System.out.println("Invalid Transfer");
            return;
        }

        balance -= amount;
        to.balance += amount;

        System.out.println("Transaction: " + remark);
        System.out.println("From: " + name);
        System.out.println("To: " + to.name);
        System.out.println("Amount: " + amount);
        System.out.println("SMS: " + notifyBySms);
    }

    public static void main(String[] args) {

        Account a1 = new Account("Arun", 10000);
        Account a2 = new Account("Bala", 5000);

        a1.transfer(1000, a2);
        a1.transfer(500, a2, "Fees");
        a1.transfer(200, a2, true);
        a1.transfer(a2, 300);

        System.out.println("Arun Balance: " + a1.balance);
        System.out.println("Bala Balance: " + a2.balance);
    }
}

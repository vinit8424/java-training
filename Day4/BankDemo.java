package Day4;

class BankAcccount {

    String accountHolder;
    double balance;

    BankAcccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    void displayBalance() {
        System.out.println(accountHolder + ": " + balance);
    }
}

public class BankDemo {

    public static void main(String[] args) {

        BankAcccount account = new BankAcccount("rohan", 1000);

        account.deposit(500);

        account.displayBalance();
    }
}
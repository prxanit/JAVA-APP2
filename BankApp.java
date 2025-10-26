import java.util.*;

class Account {
    String name;
    double balance;

    Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amt) {
        balance += amt;
        System.out.println("Deposited: ₹" + amt);
    }

    void withdraw(double amt) {
        if (amt > balance)
            System.out.println("❌ Insufficient balance!");
        else {
            balance -= amt;
            System.out.println("Withdrawn: ₹" + amt);
        }
    }

    void checkBalance() {
        System.out.println("Balance: ₹" + balance);
    }
}

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        Account acc = new Account(name, 0);

        while (true) {
            System.out.println("\n1. Deposit  2. Withdraw  3. Check Balance  4. Exit");
            int ch = sc.nextInt();
            if (ch == 1) {
                System.out.print("Enter amount: ");
                acc.deposit(sc.nextDouble());
            } else if (ch == 2) {
                System.out.print("Enter amount: ");
                acc.withdraw(sc.nextDouble());
            } else if (ch == 3) {
                acc.checkBalance();
            } else break;
        }
    }
}

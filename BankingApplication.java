import java.util.Scanner;

public class BankingApplication {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.showMenu();
    }
}

class BankAccount {
    int balance;
    int previousTransaction;

    void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
            previousTransaction = amount;
        }
    }

    void withdraw(int amount) {
        if (amount > 0) {
            balance -= amount;
            previousTransaction = -amount;
        }
    }

    void getPreviousTransaction() {
        if (previousTransaction > 0) {
            System.out.println("Deposited: " + previousTransaction);
        } else if (previousTransaction < 0) {
            System.out.println("Withdrawn: " + Math.abs(previousTransaction));
        } else {
            System.out.println("No transaction occurred");
        }
    }

    void showMenu() {
        char option;
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("\n==============================");
            System.out.println("A. Check Balance");
            System.out.println("B. Deposit");
            System.out.println("C. Withdraw");
            System.out.println("D. Previous Transaction");
            System.out.println("E. Exit");
            System.out.println("==============================");
            System.out.print("Enter an option: ");

            option = scanner.next().toUpperCase().charAt(0);

            switch (option) {
                case 'A':
                    System.out.println("Balance = " + balance);
                    break;

                case 'B':
                    System.out.print("Enter amount to deposit: ");
                    int depositAmount = scanner.nextInt();
                    deposit(depositAmount);
                    break;

                case 'C':
                    System.out.print("Enter amount to withdraw: ");
                    int withdrawAmount = scanner.nextInt();
                    withdraw(withdrawAmount);
                    break;

                case 'D':
                    getPreviousTransaction();
                    break;

                case 'E':
                    System.out.println("Thank you for using our services.");
                    break;

                default:
                    System.out.println("Invalid option! Try again.");
            }
        } while (option != 'E');
    }
}

import java.util.Scanner;

public class Bankingsystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double balance = 1000.0;
        final int PIN = 2005;

        System.out.println("\n===== Welcome to the ATM Machine =====");
        System.out.println("1. Check Balance");
        System.out.println("2. Withdraw Amount");
        System.out.println("3. Deposit Amount");
        System.out.println("4. Cancel");
        System.out.print("\nEnter your choice: ");

        int choice = scanner.nextInt();

        if (choice == 1) {
            System.out.print("Enter your PIN: ");
            int enteredPin = scanner.nextInt();

            if (enteredPin == PIN) {
                System.out.println("Your Current Balance: " + balance);
            } else {
                System.out.println("Incorrect PIN!");
            }
        }

        else if (choice == 2) {
            System.out.print("Enter amount to withdraw: ");
            double withdrawAmount = scanner.nextDouble();

            if (withdrawAmount <= 0) {
                System.out.println(" Invalid amount!");
            } else if (withdrawAmount > balance) {
                System.out.println(" Insufficient Balance!");
            } else {
                balance -= withdrawAmount;
                System.out.println(" Withdrawal Successful!");
                System.out.println("Remaining Balance: " + balance);
            }
        }

        else if (choice == 3) {
            System.out.print("Enter amount to deposit: ");
            double depositAmount = scanner.nextDouble();

            if (depositAmount <= 0) {
                System.out.println(" Invalid amount!");
            } else {
                balance += depositAmount;
                System.out.println(" Deposit Successful!");
                System.out.println("Updated Balance: " + balance);
            }
        }

        else if (choice == 4) {
            System.out.println("Transaction Cancelled. Thank you!");
        }

        else {
            System.out.println("Invalid choice. Please try again.");
        }

        scanner.close();
    }
}

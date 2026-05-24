import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double balance = 500.00;
        int choice;

        System.out.println("Welcome to Simple ATM");

        do {
            System.out.println();
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            choice = scanner.nextInt();

            if (choice == 1) {
                System.out.println("Your balance is: $" + balance);
            } else if (choice == 2) {
                System.out.print("Enter deposit amount: ");
                double deposit = scanner.nextDouble();

                if (deposit > 0) {
                    balance = balance + deposit;
                    System.out.println("Deposit successful.");
                } else {
                    System.out.println("Invalid deposit amount.");
                }
            } else if (choice == 3) {
                System.out.print("Enter withdraw amount: ");
                double withdraw = scanner.nextDouble();

                if (withdraw > 0 && withdraw <= balance) {
                    balance = balance - withdraw;
                    System.out.println("Withdrawal successful.");
                } else {
                    System.out.println("Invalid amount or not enough balance.");
                }
            } else if (choice == 4) {
                System.out.println("Thank you for using Simple ATM.");
            } else {
                System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 4);

        scanner.close();
    }
}
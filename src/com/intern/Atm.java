package com.intern;
import java.util.InputMismatchException;
import java.util.Scanner;

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}

public class Atm {
    private static double balance = 1000.00;
    private static final int PIN = 1234;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // PIN validation
        if (!authUser(sc)) {
            System.out.println("Too many wrong attempts! Card blocked.");
            System.exit(0);
        }

        int choice = 0;

        while (choice != 4) {
            System.out.println("\n----- ATM Menu -----");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();
                switch (choice) {
                    case 1 -> checkBalance();
                    case 2 -> deposit(sc);
                    case 3 -> withdraw(sc);
                    case 4 -> System.out.println("Thank you for banking with us!");
                    default -> System.out.println("Invalid option! Please choose 1–4");
                }
            } catch (InputMismatchException e) {
                System.out.println("Input must be a number!");
                sc.nextLine();
            }
        }

        sc.close();
    }

    // Authenticate user with PIN
    private static boolean authUser(Scanner sc) {
        int attempts = 3;
        System.out.println("----- Welcome to ATM----- ");
        while (attempts > 0) {
            try {
                System.out.print("Enter ATM PIN: ");
                int userPin = sc.nextInt();

                if (userPin == PIN) return true;
                else {
                    attempts--;
                    System.out.println("Wrong PIN! Attempts left: " + attempts);
                }
            } catch (InputMismatchException e) {
                System.out.println("PIN must be digits only!");
                sc.nextLine();
            }
        }
        return false;
    }

    private static void checkBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    private static void deposit(Scanner sc) {
        try {
            System.out.print("Enter amount to deposit: ₹");
            double amount = sc.nextDouble();

            if (amount <= 0)
                throw new InvalidAmountException("Deposit amount must be positive!");

            balance += amount;
            System.out.println("Successfully deposited ₹" + amount);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Enter numbers only.");
            sc.nextLine();
        } catch (InvalidAmountException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void withdraw(Scanner sc) {
        try {
            System.out.print("Enter amount to withdraw: ₹");
            double amount = sc.nextDouble();

            if (amount <= 0)
                throw new InvalidAmountException("Withdrawal amount must be positive!");

            if (amount > balance)
                throw new InsufficientBalanceException(" Insufficient balance!");

            balance -= amount;
            System.out.println("Withdrawal successful: ₹" + amount);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Enter numbers only.");
            sc.nextLine();
        } catch (InvalidAmountException | InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}


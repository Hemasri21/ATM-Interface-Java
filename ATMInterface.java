
// Task 1 - Java ATM Interface | Intern: Hema Sri

import java.util.*;

public class ATMInterface {
    static Scanner sc = new Scanner(System.in);
    static String name, username, password, accountNo;
    static double balance = 1000; // starting balance for demo
    static List<String> transactionHistory = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("******************* WELCOME TO ATM INTERFACE *******************");
        while (true) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Register");
            System.out.println("2. Exit");
            System.out.print("Choose an option (1/Register): ");
            String choice = sc.nextLine().trim().toLowerCase();

            if (choice.equals("1") || choice.contains("register")) {
                register();
                login();
            } else if (choice.equals("2") || choice.contains("exit")) {
                System.out.println("\nThank you for visiting. Goodbye!");
                break;
            } else {
                System.out.println("\n❌ Invalid choice. Please try again.");
            }
        }
    }

    static void register() {
        System.out.print("\nEnter your Name: ");
        name = sc.nextLine();
        System.out.print("Enter your Username: ");
        username = sc.nextLine();
        System.out.print("Enter your Password: ");
        password = sc.nextLine();
        System.out.print("Enter your Account Number: ");
        accountNo = sc.nextLine();
        System.out.println("\n✅ Registration Successful. Please log in to your Bank Account.");
    }

    static void login() {
        while (true) {
            System.out.println("\nLogin Menu:");
            System.out.println("1. Login");
            System.out.println("2. Exit");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine().trim().toLowerCase();

            if (choice.equals("1") || choice.contains("login")) {
                System.out.print("\nEnter your username: ");
                String u = sc.nextLine();
                System.out.print("Enter your password: ");
                String p = sc.nextLine();

                if (u.equals(username) && p.equals(password)) {
                    System.out.println("\n✅ Login Successful! Welcome, " + name);
                    atmMenu();
                    break;
                } else {
                    System.out.println("\n❌ Incorrect username or password. Try again.");
                }
            } else if (choice.equals("2") || choice.contains("exit")) {
                System.out.println("\nGoodbye!");
                break;
            } else {
                System.out.println("\n❌ Invalid choice. Please try again.");
            }
        }
    }

    static void atmMenu() {
        while (true) {
            System.out.println("\nATM Menu:");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Transfer");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine().trim().toLowerCase();

            switch (choice) {
                case "1":
                case "withdraw":
                    withdraw();
                    break;
                case "2":
                case "deposit":
                    deposit();
                    break;
                case "3":
                case "transfer":
                    transfer();
                    break;
                case "4":
                case "check balance":
                    System.out.println("\n💰 Current Balance: Rs. " + balance);
                    break;
                case "5":
                case "transaction history":
                    if (transactionHistory.isEmpty()) {
                        System.out.println("\n📜 No transactions yet.");
                    } else {
                        System.out.println("\n📜 Transaction History:");
                        for (String t : transactionHistory) {
                            System.out.println("- " + t);
                        }
                    }
                    break;
                case "6":
                case "exit":
                    System.out.println("\n👋 Thank you for using the ATM.");
                    return;
                default:
                    System.out.println("\n❌ Invalid choice. Please try again.");
            }
        }
    }

    static void withdraw() {
        System.out.print("\nEnter amount to withdraw (Rs.): ");
        double amount = getValidAmount();
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdraw: Rs. " + amount);
            System.out.println("✅ Withdrawal successful.");
        } else {
            System.out.println("❌ Insufficient balance or invalid amount.");
        }
    }

    static void deposit() {
        System.out.print("\nEnter amount to deposit (Rs.): ");
        double amount = getValidAmount();
        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposit: Rs. " + amount);
            System.out.println("✅ Deposit successful.");
        } else {
            System.out.println("❌ Invalid amount.");
        }
    }

    static void transfer() {
        System.out.print("\nEnter recipient's name: ");
        String recipient = sc.nextLine();
        System.out.print("Enter amount to transfer (Rs.): ");
        double amount = getValidAmount();
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Transfer to " + recipient + ": Rs. " + amount);
            System.out.println("✅ Successfully transferred Rs. " + amount + " to " + recipient);
        } else {
            System.out.println("❌ Insufficient balance or invalid amount.");
        }
    }

    static double getValidAmount() {
        while (true) {
            try {
                String input = sc.nextLine();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("❌ Invalid amount. Please enter a number (Rs.): ");
            }
        }
    }
}

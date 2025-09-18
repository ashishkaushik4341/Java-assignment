 import java.util.Scanner;
class BankAccount {
    private String firstName;
    private String genderTitle;
    private int age;
    private String password;
    private int pin;
    private double balance;

    // Constructor
    public BankAccount(String fullName, String gender, int age, String password, int pin, double initialBalance) {
        // Extract first name only
        String[] parts = fullName.trim().split(" ");
        this.firstName = parts[0];

        // Gender title
        this.genderTitle = gender.equalsIgnoreCase("male") ? "Mr." : "Mrs.";

        this.age = age;
        this.password = password;
        this.pin = pin;
        this.balance = initialBalance;

        System.out.println("\n WELCOME TO KR BANK, " + genderTitle + " " + firstName);
    }

    // Verify login
    public boolean login(String pass, int enteredPin) {
        return this.password.equals(pass) && this.pin == enteredPin;
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(" " + amount + " deposited. New Balance: " + balance);
        } else {
            System.out.println(" Invalid deposit amount!");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(" " + amount + " withdrawn. New Balance: " + balance);
        } else {
            System.out.println(" Insufficient balance or invalid amount!");
        }
    }

    // Show balance
    public void checkBalance() {
        System.out.println("\n--- Account Details ---");
        System.out.println(" Account Holder: " + genderTitle + " " + firstName);
        System.out.println(" Age: " + age);
        System.out.println(" Balance: " + balance);
    }
}

public class BankingSystem {
    // Password validation
    private static boolean isStrongPassword(String password) {
        return password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{6,}$");
    }

    // PIN validation
    private static boolean isValidPin(int pin, String password) {
        String pinStr = String.valueOf(pin);

        // Common predictable PINs
        String[] weakPins = {"1234", "0000", "1111", "2222", "4321"};
        for (String weak : weakPins) {
            if (pinStr.equals(weak)) {
                return false;
            }
        }

        // PIN should not equal password
        if (password.equals(pinStr)) {
            return false;
        }

        return pinStr.matches("\\d{4}"); // only 4 digits allowed
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Account Creation
        System.out.print("Enter Full Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Gender (male/female): ");
        String gender = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine(); // consume newline

        if (age < 18) {
            System.out.println(" Sorry, you must be 18 or older to open a bank account.");
            return;
        }

        String password;
        do {
            System.out.print("Set a Strong Password (must contain upper, lower, digit, special char): ");
            password = sc.nextLine();
            if (!isStrongPassword(password)) {
                System.out.println(" Weak password! Try again.");
            }
        } while (!isStrongPassword(password));

        int pin;
        do {
            System.out.print("Set a 4-digit PIN: ");
            pin = sc.nextInt();
            sc.nextLine(); // consume newline
            if (!isValidPin(pin, password)) {
                System.out.println(" Weak or invalid PIN! Try again.");
            }
        } while (!isValidPin(pin, password));

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        BankAccount account = new BankAccount(name, gender, age, password, pin, balance);

        // Step 2: Login
        System.out.println("\n Please Login to Continue...");
        sc.nextLine(); // consume newline
        System.out.print("Enter Password: ");
        String loginPass = sc.nextLine();
        System.out.print("Enter PIN: ");
        int loginPin = sc.nextInt();

        if (!account.login(loginPass, loginPin)) {
            System.out.println(" Login Failed! Wrong Password or PIN.");
            return;
        }

        // Step 3: Menu
        int choice;
        do {
            System.out.println("\n====== Banking Menu ======");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print(" Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double dep = sc.nextDouble();
                    account.deposit(dep);
                    break;
                case 2:
                    System.out.print("Enter withdraw amount: ");
                    double wit = sc.nextDouble();
                    account.withdraw(wit);
                    break;
                case 3:
                    account.checkBalance();
                    break;
                case 4:
                    System.out.println(" Exiting... Thank you for banking with KR BANK!");
                    break;
                default:
                    System.out.println(" Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}



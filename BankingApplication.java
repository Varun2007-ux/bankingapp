package bankingapp;
import java.io.*;
import java.util.*;
class Account {
    private int accountNumber;
    private String holderName;
    private double balance;
    private static final double MINIMUM_BALANCE = 1000.0;

    public Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance < MINIMUM_BALANCE ? MINIMUM_BALANCE : balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }
        balance += amount;
        System.out.println("Deposit successful.");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }

        if (balance - amount < MINIMUM_BALANCE) {
            System.out.println("Minimum balance of 1000 must be maintained.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        }
    }

    public String serialize() {
        return accountNumber + "|" + holderName + "|" + balance;
    }

    public static Account deserialize(String data) {
        String[] parts = data.split("\\|");
        return new Account(
                Integer.parseInt(parts[0]),
                parts[1],
                Double.parseDouble(parts[2])
        );
    }

    @Override
    public String toString() {
        return "\nAccount No: " + accountNumber +
               "\nName: " + holderName +
               "\nBalance: " + balance +
               "\n----------------------";
    }
}

class Bank {
    private Map<Integer, Account> accounts = new HashMap<>();
    private static final String DATA_FILE = "bankdata.txt";

    public void createAccount(int accNo, String name, double balance) {
        if (accounts.containsKey(accNo)) {
            System.out.println("Account number already exists.");
            return;
        }
        accounts.put(accNo, new Account(accNo, name, balance));
        System.out.println("Account created successfully.");
    }

    public Account findAccount(int accNo) {
        return accounts.get(accNo);
    }

    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }
        for (Account acc : accounts.values()) {
            System.out.println(acc);
        }
    }

    public void saveData() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_FILE))) {
            for (Account acc : accounts.values()) {
                writer.write(acc.serialize());
                writer.newLine();
            }
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    public void loadData() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Account acc = Account.deserialize(line);
                accounts.put(acc.getAccountNumber(), acc);
            }
        } catch (IOException e) {
            System.out.println("Error loading data.");
        }
    }
}

// ---------------- MAIN CLASS ----------------
public class BankingApplication {
    private static Scanner scanner = new Scanner(System.in);
    private static Bank bank = new Bank();

    public static void main(String[] args) {
        bank.loadData();
        runMenu();
    }

    private static void runMenu() {
        int option;

        do {
            System.out.println("\n===== SMART BANK MENU =====");
            System.out.println("1. Open Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Search Account");
            System.out.println("5. Display All");
            System.out.println("6. Save & Exit");
            System.out.print("Choose option: ");

            option = scanner.nextInt();

            switch (option) {
                case 1 -> openAccount();
                case 2 -> depositMoney();
                case 3 -> withdrawMoney();
                case 4 -> searchAccount();
                case 5 -> bank.displayAllAccounts();
                case 6 -> {
                    bank.saveData();
                    System.out.println("Thank you!");
                }
                default -> System.out.println("Invalid choice.");
            }

        } while (option != 6);
    }

    private static void openAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Initial Deposit: ");
        double balance = scanner.nextDouble();

        bank.createAccount(accNo, name, balance);
    }

    private static void depositMoney() {
        System.out.print("Enter Account Number: ");
        int accNo = scanner.nextInt();

        Account acc = bank.findAccount(accNo);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter Amount: ");
        double amount = scanner.nextDouble();
        acc.deposit(amount);
    }

    private static void withdrawMoney() {
        System.out.print("Enter Account Number: ");
        int accNo = scanner.nextInt();

        Account acc = bank.findAccount(accNo);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter Amount: ");
        double amount = scanner.nextDouble();
        acc.withdraw(amount);
    }

    private static void searchAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = scanner.nextInt();

        Account acc = bank.findAccount(accNo);
        if (acc == null) {
            System.out.println("Account not found.");
        } else {
            System.out.println(acc);
        }
    }
}
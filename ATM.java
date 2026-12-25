import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ATM {
    static void save(Account account) {
        try {
            FileWriter writer = new FileWriter("account.txt");
            writer.write(account.balance + "\n");
            for (String item : account.history) {
                writer.write(item + "\n");
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Save error");
        }
    }

    static void load(Account account) {
        try {
            File file = new File("account.txt");
            if (!file.exists()) return;
            Scanner reader = new Scanner(file);
            if (reader.hasNextLine()) {
                account.balance = Double.parseDouble(reader.nextLine());
            }
            while (reader.hasNextLine()) {
                account.history.add(reader.nextLine());
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Load error");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Account account = new Account("Vijayan", 1000.50);
        load(account);

        while (true) {
            System.out.println("\nWelcome to Vijayan Bank ATM");
            System.out.println("Name: " + account.name);
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. History");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.println("Balance: RM " + account.balance);
            } else if (choice == 2) {
                System.out.print("Enter deposit amount: RM ");
                double deposit = scanner.nextDouble();
                account.balance = account.balance + deposit;
                account.history.add("Deposit RM " + deposit);
                save(account);
                System.out.println("New Balance: RM " + account.balance);
            } else if (choice == 3) {
                System.out.print("Enter withdraw amount: RM ");
                double withdraw = scanner.nextDouble();
                if (withdraw <= account.balance) {
                    account.balance = account.balance - withdraw;
                    account.history.add("Withdraw RM " + withdraw);
                    save(account);
                    System.out.println("New Balance: RM " + account.balance);
                } else {
                    System.out.println("Insufficient balance!");
                }
            } else if (choice == 4) {
                System.out.println("History:");
                for (String item : account.history) {
                    System.out.println("- " + item);
                }
            } else if (choice == 5) {
                System.out.println("Thank you. Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
        scanner.close();
    }
}

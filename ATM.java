import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Account account = new Account("Vijayan", 1000.50);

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
                System.out.println("New Balance: RM " + account.balance);
            } else if (choice == 3) {
                System.out.print("Enter withdraw amount: RM ");
                double withdraw = scanner.nextDouble();
                if (withdraw <= account.balance) {
                    account.balance = account.balance - withdraw;
                    account.history.add("Withdraw RM " + withdraw);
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

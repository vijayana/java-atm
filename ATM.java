import java.util.Scanner;
import java.util.ArrayList;

public class ATM {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name = "Vijayan";
        double balance = 1000.50;
        ArrayList<String> history = new ArrayList<>();

        while (true) {
            System.out.println("\nWelcome to Vijayan Bank ATM");
            System.out.println("Name: " + name);
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. History");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.println("Balance: RM " + balance);
            } else if (choice == 2) {
                System.out.print("Enter deposit amount: RM ");
                double deposit = scanner.nextDouble();
                balance = balance + deposit;
                history.add("Deposit RM " + deposit);
                System.out.println("New Balance: RM " + balance);
            } else if (choice == 3) {
                System.out.print("Enter withdraw amount: RM ");
                double withdraw = scanner.nextDouble();
                if (withdraw <= balance) {
                    balance = balance - withdraw;
                    history.add("Withdraw RM " + withdraw);
                    System.out.println("New Balance: RM " + balance);
                } else {
                    System.out.println("Insufficient balance!");
                }
            } else if (choice == 4) {
                System.out.println("History:");
                for (String item : history) {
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

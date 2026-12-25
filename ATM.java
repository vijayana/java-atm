import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name = "Vijayan";
        double balance = 1000.50;

        System.out.println("Welcome to Vijayan Bank ATM");
        System.out.println("Name: " + name);
        System.out.println("Balance: RM " + balance);

        System.out.print("Enter deposit amount: RM ");
        double deposit = scanner.nextDouble();
        balance = balance + deposit;

        System.out.println("Deposited: RM " + deposit);
        System.out.println("New Balance: RM " + balance);

        scanner.close();
    }
}

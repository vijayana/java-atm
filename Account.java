import java.util.ArrayList;

public class Account {
    String name;
    double balance;
    ArrayList<String> history;

    public Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
        this.history = new ArrayList<>();
    }
}

# Java ATM - Steps Detailed

## Step 1 - Hello World
- What: Verify setup, print "Welcome to Vijayan Bank ATM"
- Result: PASS

## Step 2 - Variables
- What: Store name with String, balance with double
- Code: String name = "Vijayan"; double balance = 1000.50;
- Learned: double for money, Java prints 1000.5 not 1000.50
- Result: PASS - Balance: RM 1000.5

## Step 3 - User Input
- What: Scanner + nextDouble() to ask deposit amount
- Code: double deposit = scanner.nextDouble(); balance = balance + deposit;
- Learned: nextDouble() for money input, ATM all caps ok as acronym, file must match public class
- Result: PASS - Deposit 200, New Balance RM 1200.5

## Step 4 - If-Else
- What: Withdraw check, if withdraw <= balance allow, else block
- Code: if (withdraw <= balance) { balance = balance - withdraw; } else { Insufficient }
- Learned: if-else protects balance, <= comparison for double
- Result: PASS - Deposit 200 withdraw 300 = 900.5, withdraw 5000 blocked

## Step 5 - Loop Menu
- What: while(true) menu 1 Balance 2 Deposit 3 Withdraw 4 Exit break
- Code: int choice = scanner.nextInt(); if-else chain, break on 4
- Learned: Loop keeps program alive, nested if inside withdraw
- Result: PASS - Deposit 200 withdraw 300 balance 900.5 exit ok

## Step 6 - ArrayList
- What: ArrayList<String> history, add on deposit/withdraw, menu 4 History 5 Exit
- Code: history.add("Deposit RM " + deposit); for (String item : history)
- Learned: ArrayList grows, only successful withdraw is recorded
- Result: PASS - History shows Deposit 200.0, Withdraw 300.0

## Step 7 - Class / Object
- What: Account.java with name, balance, history, constructor
- Code: Account account = new Account("Vijayan", 1000.50); account.balance
- Learned: Class is blueprint, object holds data, this.name = name
- Result: PASS - Same deposit/withdraw/history, balance 900.5

## Step 8 - File Save / Load
- What: save() FileWriter, load() Scanner File, account.txt line1 balance rest history
- Code: save(account) after deposit/withdraw, load(account) at start
- Learned: try-catch IOException, Double.parseDouble, data survives restart
- Result: PASS - Deposit 200 exit restart balance still 1200.5

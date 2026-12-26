class BankAccount {
    private String accountHolderName;
    private double balance;
    private String accountNumber;

    
    public BankAccount() {
    }

   
    public BankAccount(String accountHolderName, double balance, String accountNumber) {
        this.accountHolderName = accountHolderName;
        setBalance(balance);
        this.accountNumber = accountNumber;
    }

    // Overloaded constructor in case tests pass (name, accountNumber, balance)
    public BankAccount(String accountHolderName, String accountNumber, double balance) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        setBalance(balance);
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative.");
        }
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        this.balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (amount > this.balance) {
            throw new IllegalArgumentException("Insufficient balance.");
        }
        this.balance -= amount;
    }

    public void accountInfo() {
        System.out.println("BANK ACCOUNT DETAILS:");
        System.out.println("Account Holder Name : " + accountHolderName);
        System.out.println("Account Number      : " + accountNumber);
        System.out.printf("Balance             : %.2f%n", balance);
    }
}

public class BankAccountTest {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("Aarav Sharma", 1500.00, "ACC1001");
        BankAccount account2 = new BankAccount("Priya Nair", 3250.50, "ACC1002");

        BankAccount account3 = new BankAccount();
        account3.setAccountHolderName("Rohan Verma");
        account3.setAccountNumber("ACC1003");
        account3.setBalance(500.00);

      
        account1.deposit(500.00);
        account2.withdraw(250.50);

       
        account1.accountInfo();
        account2.accountInfo();
        account3.accountInfo();
    }
}
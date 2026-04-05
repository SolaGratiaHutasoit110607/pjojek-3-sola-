public class BankAccount {
    private String ownerName;
    private String accountNumber;
    private double balance;

    // Constructor
    public BankAccount(String ownerName, String accountNumber, double balance) {
        this.ownerName = ownerName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Getter
    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    // Method Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Berhasil deposit Rp" + amount);
        } else {
            System.out.println("Error: Setoran harus lebih dari 0!");
        }
    }

    // Method Withdraw
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Berhasil tarik Rp" + amount);
        } else {
            System.out.println("Error: Saldo tidak cukup atau jumlah tidak valid!");
        }
    }
}

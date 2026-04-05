public class Main {
    public static void main(String[] args) {

        // 1. Membuat objek akun baru
        BankAccount akunKu = new BankAccount("sola hutasoit", "9087654321", 70000);

        System.out.println("=== Informasi Akun ===");
        System.out.println("Pemilik : " + akunKu.getOwnerName());
        System.out.println("Saldo Awal : Rp" + akunKu.getBalance());

        // 2. Tes Deposit
        System.out.println("\n=== MENCOBA DEPOSIT Rp200.000 ===");
        akunKu.deposit(700000);

        // 3. Tes Deposit Error
        System.out.println("\n=== MENCOBA DEPOSIT MINUS ===");
        akunKu.deposit(-60000);

        // 4. Tes Tarik Tunai
        System.out.println("\n=== MENCOBA TARIK Rp25.000 ===");
        akunKu.withdraw(250000);
    }
}
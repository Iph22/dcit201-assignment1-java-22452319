// Name: David Iphy
// Student ID: 22452319
// Question 1

public class WalletTest {

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

        System.out.println("--- Deposits ---");
        System.out.println("Deposit 8000: " + ama.deposit(8000));
        System.out.println("Deposit -50: " + ama.deposit(-50));

        System.out.println("--- Withdrawals ---");
        System.out.println("Withdraw 100 with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 0: " + ama.withdraw(0, "1234"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Withdraw 20000 (more than balance): " + ama.withdraw(20000, "1234"));

        System.out.println("--- Transfers ---");
        System.out.println("Transfer 1000 to Kofi: " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 100, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 100, "1234"));

        // Ama has already used 1500 of the 5000 limit (500 + 1000)
        System.out.println("--- Daily limit ---");
        System.out.println("Balance before: " + ama.getBalance());
        System.out.println("Withdraw 4000 (breaks daily limit): " + ama.withdraw(4000, "1234"));
        System.out.println("Withdraw 3500 (exactly at the limit): " + ama.withdraw(3500, "1234"));

        System.out.println("--- Change PIN ---");
        System.out.println("Wrong old PIN: " + kofi.changePin("1111", "5555"));
        System.out.println("New PIN too short: " + kofi.changePin("4321", "55"));
        System.out.println("Correct change: " + kofi.changePin("4321", "5555"));
        System.out.println("Withdraw 50 with old PIN: " + kofi.withdraw(50, "4321"));
        System.out.println("Withdraw 50 with new PIN: " + kofi.withdraw(50, "5555"));

        System.out.println("--- Invalid wallets ---");
        try {
            MoMoWallet bad = new MoMoWallet("Yaw", "12345", "1234");
            System.out.println(bad);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            MoMoWallet bad = new MoMoWallet("Yaw", "0551234567", "12");
            System.out.println(bad);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("--- Final wallets ---");
        System.out.println(ama);
        System.out.println("Transactions: " + ama.getTransactionCount());
        System.out.println(kofi);
        System.out.println("Transactions: " + kofi.getTransactionCount());
    }
}

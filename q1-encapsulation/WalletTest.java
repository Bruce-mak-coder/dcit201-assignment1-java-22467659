// Name: Julius Asamoah Darko | Student ID: 22467659 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Deposit 8000: " + ama.deposit(8000));
        System.out.println("Deposit -50 (should fail): " + ama.deposit(-50));
        System.out.println("Deposit 0 (should fail): " + ama.deposit(0));
        System.out.println("Withdraw, wrong PIN (should fail): " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 0 (should fail): " + ama.withdraw(0, "1234"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 300 to Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to null (should fail): " + ama.transfer(null, 10, "1234"));
        System.out.println("Transfer to self (should fail): " + ama.transfer(ama, 10, "1234"));
        System.out.println("Kofi withdraws 1000, more than balance (should fail): "
                + kofi.withdraw(1000, "5678"));
        System.out.println("Ama withdraws 4500, over daily limit (should fail): "
                + ama.withdraw(4500, "1234"));
        System.out.println("Change PIN, wrong old PIN (should fail): " + ama.changePin("0000", "4321"));
        System.out.println("Change PIN, bad new PIN (should fail): " + ama.changePin("1234", "12a4"));
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));
        System.out.println("Withdraw with old PIN (should fail): " + ama.withdraw(10, "1234"));
        System.out.println("Withdraw with new PIN: " + ama.withdraw(10, "4321"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad PIN", "0241234567", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("Ama's phone: " + ama.getMaskedPhone()
                + ", transactions: " + ama.getTransactionCount());
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}


// public class Main {
//     public static void main(String[] args) {
//         SimpleWallet wallet1 = new SimpleWallet(0, "Rizki");
//         System.out.println(wallet1.getbalance());

//         SimpleWallet wallet2 = new SimpleWallet(20000, "Nopal Bawok");
//         System.out.println(wallet2.getbalance());
//     }
// }

public class Main {
    public static void main(String[] args) {

        
        SimpleWallet wallet1 = new SimpleWallet("Dilla", 5000);
        SimpleWallet wallet2 = new SimpleWallet("Bangkit", 10000);

        
        System.out.println("=== Saldo Awal ===");
        System.out.println("Alice: " + wallet1.getbalance());
        System.out.println("Bob: " + wallet2.getbalance());

       
        wallet1.deposit(2000);
        wallet2.deposit(3000);

        System.out.println("\n=== After Deposit ===");
        System.out.println("Dilla: " + wallet1.getbalance());
        System.out.println("Bangkit: " + wallet2.getbalance());

        
        wallet1.withdraw(1000);
        wallet2.withdraw(15000); // yang ini gagal

        System.out.println("\n=== After Withdraw ===");
        System.out.println("Dilla: " + wallet1.getbalance());
        System.out.println("Bangkit: " + wallet2.getbalance());

        
        if (!wallet2.withdraw(15000)) {
            System.out.println("\nBob: Transaction failed - Saldo Kurang");
        } 
    }
}
class SimpleWallet {

    private String owner;
    private double balance;

    public SimpleWallet( String name, double InitialBalance) {
        this.owner = name;

        if (balance > 0) {
            this.balance = 0;
            System.err.println("wallet tidak boleh kurang dari 0");
        } else {
            this.balance = InitialBalance;  
        }
    }

    public String getOwner() {
        return owner;
    }
    public String getbalance() {
        return "IDR" + balance;
    }
        
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        } else {
            System.err.println("deposit tidak boleh kurang dari 0");
            return false;
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        } else {
            return false;
        }
    }
}

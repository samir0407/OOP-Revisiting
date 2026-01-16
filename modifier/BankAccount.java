class BankAccount {
    private String owner;
    private double balance;
    
    public void setOwner(String owner) {
        this.owner = owner;
    }
    
    public void deposit(double amount) {
        if(amount > 0) {
            balance += amount;
        }
    }
    
    public String getOwner() {
        return owner;
    }
    
    public double getBalance() {
        return balance;
    }
}
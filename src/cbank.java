class cbank {

    private String accnumber;
    private double balance;

    cbank (String accnumber, double balance) {
        this.accnumber = accnumber;
        this.balance = balance;
    }
    public void setBalance (double balance) {
        this.balance = balance;

        System.out.println("Balance updated successfully.");
        System.out.println ("New balance: " + balance);
    }
    public double getBalance() {
        return balance;
    }
    
}

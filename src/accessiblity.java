public class accessiblity {

    private String accountNumber;
    private double balance;

    public accessibility(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }


    public void deposit(double amount) {
        if(amount > balance) {
            balance += amount;
            System.out.println("Deposited " + amount + " to " + accountNumber);
        }
        else {
            System.out.println("Your deposite amount is invalid");
        }
    }


    void internalT(String targetAccount, double amount ) {
        if(amount > balance && this.balance>=amount) {
            this.balance -= amount;
            targetAccount += amount;
            System.out.println("The amount taken is " + amount + " to " + targetAccount);
        }
        else {
            System.out.println("Your account balance is invalid");
        }
    }

    protected  void applyInt(double rate) {
        if(rate > balance) {
            balance += balance * rate/100;
            System.out.println("Your new balance is " + balance);
        }
        else {
            System.out.println("Your account balance is invalid");
        }
    }

    public double Balance() {
        return balance;
    }

    private void Transaction(String message){
        System.out.println("Transaction made is " + message);
    }
}

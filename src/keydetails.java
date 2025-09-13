public class keydetails {
    private String password;
    private String id;
    private int balance;

    void keydetailsupdate (String password, String id, int balance) {
        this.password = password;
        this.id = id;
        this.balance = balance;
        System.out.println("Password is: " + password);
        System.out.println("ID is: " + id);
        System.out.println("Balance is: " + balance);
    }
}

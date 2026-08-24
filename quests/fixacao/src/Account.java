public class Account {
    private int numberAccount;
    private String name;
    private double balance;

    public Account () {

    }
    public Account (int numberAccount, String name) {
        this.numberAccount = numberAccount;
        this.name = name;
    }
    public Account (int numberAccount, String name, double balance) {
        this.numberAccount = numberAccount;
        this.name = name;
        this.balance = balance;
    }

    public void withdraw (double value) {
        balance -= value + 5;
        accountData();
    }

    public void deposit (double value) {
        balance += value;
        accountData();
    }

    public int getNumberAccount () {
        return numberAccount;
    }

    public String getName () {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }
    public void accountData () {
        System.out.printf("Account " + getNumberAccount()
                + ", Holder: " + getName()
                + ", Balance: %.2f%n", getBalance());
    }
}

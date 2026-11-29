public class CurrentAccount extends BankAccount {

    public CurrentAccount(int accountId, String customerName, double balance) {

        super(accountId, customerName, balance);
    }

    @Override
    public double calculateInterest() {

        return getBalance() * 2 / 100;
    }

    @Override
    public void displayAccount() {

        System.out.println("Current Account");

        super.displayAccount();

        System.out.println("Account Type: Current");
        System.out.println("Interest: " + calculateInterest());
    }
}
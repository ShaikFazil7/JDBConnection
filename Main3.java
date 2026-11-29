public class Main3 {

    public static void main(String[] args) {

        BankAccountDAO dao = new BankAccountDAO();

        SavingsAccount s1 = new SavingsAccount(
            101, "Rahul", 50000
        );

        CurrentAccount c1 = new CurrentAccount(
            102, "Priya", 100000
        );

        dao.insertAccount(s1, "Savings");
        dao.insertAccount(c1, "Current");

        s1.displayAccount();
        c1.displayAccount();

        dao.displayAccount(101);

        dao.deposit(101, 10000);

        dao.withdraw(102, 20000);

        System.out.println("\nAfter Transactions:");

        dao.displayAccount(101);
        dao.displayAccount(102);
    }
}
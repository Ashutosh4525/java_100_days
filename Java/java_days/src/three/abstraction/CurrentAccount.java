package three.abstraction;

public class CurrentAccount extends BankAccount {
    @Override
    public void deposit(double amount) {
        System.out.println("Current Deposit" );
    }

    @Override
    public void withDraw(double amount) {
        System.out.println("Current Withdrawn");
    }
}

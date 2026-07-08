package three.abstraction;

public class SavingAccount extends BankAccount{
    @Override
     public void deposit(double amount) {
        System.out.println("Deposited");
    }

    @Override
    public void withDraw(double amount) {
        System.out.println("Withdrawn");
    }
}

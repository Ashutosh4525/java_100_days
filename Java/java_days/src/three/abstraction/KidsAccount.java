package three.abstraction;

public class KidsAccount extends BankAccount {


    @Override
    public void deposit(double amount) {
        System.out.println("Kids deposit");
    }

    @Override
    public void withDraw(double amount) {
        System.out.println("Kids withdrawn");
    }
}

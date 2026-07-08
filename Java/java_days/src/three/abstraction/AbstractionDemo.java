package three.abstraction;

public class AbstractionDemo {
    static void main(String[] args) {
        SavingAccount savingAccount=new SavingAccount();
        savingAccount.deposit(100);

        BankAccount sv1=new SavingAccount();
        sv1=new CurrentAccount();
        sv1.deposit(200);
    }
}

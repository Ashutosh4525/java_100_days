package six;

//functional interface can only have one abstract method
@FunctionalInterface
interface BookAction{
    void perform();
}

@FunctionalInterface
interface operation{
    int add(int a, int b);
}

//lambda expression
//used to define implementation i.e. >body
//()->{}
public class FunctionalInterfaceDemo {
    static void main(String[] args) {
        //ways of implementing method
        //1st way -> by object
//        BookAction b1=new BookAction() {
//            @Override
//            public void perform() {
//                System.out.println("Action Performed");
//            }
//        };
//        b1.perform();

        //2nd way-> lambda
        BookAction b2=()->{
            System.out.println("Action");
        };
        b2.perform();

        //2nd way in one line
        BookAction b3=()->System.out.println("Action b3");
        b3.perform();

        //normal object calling
        operation op1=new operation() {
            public int add(int a,int b){
                return a+b;
            }
        };
        System.out.println(op1.add(12,31));

        operation op2= (int a,int b)-> a+b;
        System.out.println(op2.add(1,3));

        //Thread interface
        new Thread(()-> System.out.println("New thread")).start();
    }
}

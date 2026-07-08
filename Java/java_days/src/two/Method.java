package two;

public class Method {
    private static void sayHello(){
        System.out.println("Hello World");
        System.out.println("Welcome");
    }
    public void sayName(){
        System.out.println("Ashu");
    }
//    String name="Ashu";
    //parameterized method static
    private static void greet(String name){
        System.out.println("Hello, "+name);
    }

    private void greeting(String name, int age){
        System.out.println("Hello, "+name+" are you "+age+" years old");
    }

    static int addition(int a, int b) {
        return a+b;
    }
    static void main(String[] args) {
//        sayHello();
        greet("Ashu");
        Method obj=new Method();
        obj.sayName();
//        for (int i = 0; i < 5; i++){
//            sayHello();
//        }
//        Method obj1=new Method();
//        obj1.greeting("Ash",21);
//
//
//        addition(10,8);
//        System.out.println(addition(20,6));

        int x=5;
//        int c= x++;
//        int a=++x;
//
//        System.out.println(c+" "+a);

//        Ternary=>(condition) ? true:false;
        boolean isAdult=true;
        boolean hasTicket=false;
        System.out.println((isAdult&&hasTicket) ? "can ride":"cannot ride");

    }
}

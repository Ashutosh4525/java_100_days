package three.InheretancePractice;

public class polymorphismpractice {
    static void main(String[] args) {
        Vehicle v1=new Car("tata", 190,2);
        System.out.println(v1.brand);
        //run time polymorphism it is done by method overriding
        v1.stat();

        Vehicle v2=new Bike("tvs", 290,true);
        v2.stat();

        Bike b1=new Bike("Hero",220,false);
        b1.stat();
        //Method Overloading [Compile time polymorphism] above method is overloaded...
        b1.stat("hello");

    }
}

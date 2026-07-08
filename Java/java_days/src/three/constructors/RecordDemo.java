package three.constructors;


public class RecordDemo {
    public record Bike(String brand, int speed){}
    static void main(String[] args) {
        Bike bike1=new Bike("Tvs",200);
        System.out.println(bike1);
        System.out.println(bike1.brand);
        System.out.println(bike1.brand());
        bike1.speed();
    }
}

package three.encapsulationPractice;

class Car {
    private String brand;
    private String color;
    private int speed;

    public Car(String brand, String color, int speed){
        System.out.println("constructor is called");
        this.brand=brand;
        this.color=color;
        this.speed=speed;
    }

    public void drive(){
        System.out.println(brand+" is driving at "+ speed);
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        if (speed<0){
            speed=0;
        }
        this.speed = speed;
    };
}

public class encap {
     static void main(String[] args) {
         Car car1=new Car("Tata","blue", 200);
         Car car2=new Car("Mahindra","Matte Blue",120);
         System.out.println(car2.getSpeed());
         car2.setSpeed(-20);
         System.out.println(car2.getSpeed());
    }

}

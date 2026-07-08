package three.constructors;

public class Car {
    String brand;
    String color;
    int speed;

    public Car(String brand, String color, int speed){
        System.out.println("constructor is called");
//        brand="Ola";
//        color="green";
//        speed=150;   this will be static
//class provide a default constructor for every class automatically no matter if you see it or not
        //dynamic method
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
        this.speed = speed;
    };
}

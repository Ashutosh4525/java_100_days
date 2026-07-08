package three.InheretancePractice;

public class Car extends Vehicle {
    //if parent class has constructor then child class shows error if the constructor is not initialized
    private int door;

    public Car(String brand, int speed, int door){
        super(brand,speed);
        this.door=door;
    }

    public void stat(){
        System.out.println("Car Starting");
    }

}

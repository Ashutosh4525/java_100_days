package three.InheretancePractice;

public class Vehicle {
    public String brand;
    public int speed;

    public Vehicle(String brand, int speed){
        this.brand=brand;
        this.speed=speed;
    }

    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand){
        this.brand=brand;
    }
    public int getSpeed(){
        return speed;
    }
    public void setspeed(int speed){
        this.speed=speed;
    }
    public void displayInfo(){
        System.out.println("Brand: "+brand+ " Speed: "+speed);
    }
    public void stat(){
        System.out.println("Vehicle Starting");
    }
}

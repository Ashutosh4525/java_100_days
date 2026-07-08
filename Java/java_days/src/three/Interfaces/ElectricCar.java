package three.Interfaces;

//in abstraction class we use normal inheritance for inheritance
//like [extends] but in interfaces we use implements
//and as in abstraction class is inherited then implementation is to be give else declare it as abstract class
//abstract public class ElectricCar implements CarControls {
//
//}
//implement method in class that inherits ElectricCar
//Team A
public class ElectricCar implements CarControls {

    @Override
    public void turnRight() {
        System.out.println("Car Turn right");
    }

    @Override
    public void turnLeft() {
        System.out.println("Car Turn left");
    }

    @Override
    public void applyBrakes() {
        System.out.println("Car Turn on brakes");
    }
}

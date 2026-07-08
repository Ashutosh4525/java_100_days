package three.practiceClass;

import java.util.Date;

public class practiceDemo {
    static void main(String[] args) {
        Car car1=new Car();
        car1.speed=100;
        car1.brand="TATA";
        car1.color="Matte Black";
        car1.drive();

        Car car2=new Car();
        car2.speed=120;
        car2.brand="Mahindra";
        car2.color="Matte Blue";
        car2.drive();

        Date date=new Date();
        System.out.println(date.getHours());
    }
}

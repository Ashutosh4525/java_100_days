package four;

import java.util.ArrayList;
import java.util.List;

class car{
    String brand;
     car(String brand){
        this.brand=brand;
    }
}

public class collectionList {
    static void main(String[] args) {
//        List
        List <String> users=new ArrayList<>();
        users.add("Alice");
        users.add("Bob");
        users.add("Alice");
//        users.add(10);
//        System.out.println(users);
        System.out.println("All users");
        for(String user : users){
            System.out.println(user);
        }
        System.out.println(users.get(2));

        car c1=new car("Mahindra");
        car c2=new car("Tata");

        //Custom printing of the car and carlist
        List<car> carList=new ArrayList<>();
        carList.add(c1);
        carList.add(c2);
        System.out.println("car print");
        for(car a:carList){
            System.out.println(a.brand);
        }
    }
}

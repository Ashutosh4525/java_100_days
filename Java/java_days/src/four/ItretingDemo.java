package four;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ItretingDemo {
    static void main(String[] args) {
        List<String>users=new ArrayList<>();
        users.add("Alice");
        users.add("Bob");
        users.add("Ashu");

        //List <user> userList=getFromDatabase();
        System.out.println("Using for each");
        for(String user:users)
            System.out.println(user);

        System.out.println("For loop");
        for (int i = 0; i < users.size(); i++) {
            System.out.println(users.get(i));
        }

//        Iterator
        Iterator<String>it=users.iterator();
        while(it.hasNext()){
//            System.out.println(it.next());
            if(it.next().equals("Bob")){
                it.remove();
            }
//            System.out.println("After removing bob");
//            System.out.println(it.next());
        }
        for(String user:users)
            System.out.println(user);


    }
}

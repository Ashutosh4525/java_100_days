package four;

import java.util.HashSet;
import java.util.Set;

public class collectionSet {
    static void main(String[] args) {
        Set <String> roles =new HashSet<>();
        roles.add("Admin");
        roles.add("User");
        roles.add("Manager");

        for(String role:roles){
            System.out.println(role);
        }
    }
}

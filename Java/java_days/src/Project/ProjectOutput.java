package Project;

import java.util.*;

public class ProjectOutput {
    static void main(String[] args) {
//        Set<String>user1roles= new HashSet<>(Arrays.asList("Admin","User"));
//        User user1=new User("Ashu",1,true, user1roles);
//
//        List<User> users=new ArrayList<>();
//        users.add(user1);

        List<User> users=new ArrayList<>();
        users.add(new User("Ashu",1,true,
                new HashSet<>(Arrays.asList("Admin","User"))));
        users.add(new User("Ashu1",2,false,
                new HashSet<>(List.of("User"))));
        users.add(new User("Ashu3",3,true,
                new HashSet<>(Arrays.asList("User"))));


        Iterator<User> it=users.iterator();
        while (it.hasNext()){
            if(!it.next().isActive()){
                it.remove();
            }
        }
        System.out.println("Active User");
        for (User user:users){
            System.out.println(user.getId());
        }

        //count user per role
        Map<String,Integer> rolecount=new HashMap<>();
        for (User user:users){
            for (String role:user.getRoles()){
                rolecount.put(role,rolecount.getOrDefault(role,0)+1);
            }
        }
        System.out.println(rolecount);
        for (Map.Entry<String,Integer> entry:rolecount.entrySet()){
            System.out.println(entry.getKey()+" "+entry.getValue());
        }
    }
}

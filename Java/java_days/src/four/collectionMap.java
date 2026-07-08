package four;

import java.util.HashMap;
import java.util.Map;

public class collectionMap {
    static void main(String[] args) {
        Map<Integer, String> userMap=new HashMap<>();
        userMap.put(1,"Alice");
        userMap.put(2,"Ashu");
        userMap.put(3,"name1");
        for(Map.Entry<Integer, String> entry:userMap.entrySet()){
            System.out.println(entry.getKey()+" "+entry.getValue());
        }
        userMap.forEach((key,value)-> System.out.println("key: "+key+" values: "+value));
    }
}

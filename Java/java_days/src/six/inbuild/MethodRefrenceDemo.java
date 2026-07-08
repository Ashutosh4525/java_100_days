package six.inbuild;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class MethodRefrenceDemo {
    static void main(String[] args) {
        List<String> names = Arrays.asList("Bob", "Alice", "Charlie");
        System.out.println("classic for");
        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i));
        }

        System.out.println("for-enhanced");
        for (String name:names){
            System.out.println(name);
        }

        System.out.println("default forEach");
        names.forEach(new Consumer<String>() {
            @Override
            public void accept(String name) {
                System.out.println(name);
            }
        });

        System.out.println("forEach with lambda");
        names.forEach((n)-> System.out.println(n));

        System.out.println("method reference with lamda");
        names.forEach(System.out::println);
    }
}

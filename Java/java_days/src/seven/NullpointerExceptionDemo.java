package seven;

import java.util.Optional;

public class NullpointerExceptionDemo {
    //optional are basically method for handling null pointer exception explicitly
    static void main(String[] args) {
        String name=null;

        //First this was used now optional methods can be used
        if (name !=null)
            System.out.println(name.length());
        else
            System.out.println("No name found");

        //Optional
        Optional<String>optionalString=Optional.of("java");
        System.out.println(optionalString);

        Optional<String>empty=Optional.empty();
        System.out.println(empty);

        Optional<String>mayBe=Optional.ofNullable(null);
        System.out.println(mayBe);

        //Checking values
        System.out.println(optionalString.isPresent());
        System.out.println(mayBe.isPresent());
        System.out.println(empty.isPresent());

        //get() not right method to get empty value
        System.out.println(optionalString.get());
//        System.out.println(mayBe.get());

        //Safe way to get values from optionals
        //or->this can give default optional value if empty
        System.out.println(optionalString.or(()->Optional.of("Empty")));
        System.out.println(empty.or(()->Optional.of("Empty")));

        //orElse("default-value")
        System.out.println(optionalString.orElse("default"));
        System.out.println(empty.orElse("default"));

        //orElseGet(<supplier>)
        System.out.println(optionalString.orElseGet(()->"default"));
        System.out.println(mayBe.orElseGet(()->"default"));

        //orElseThrow()
        String newRes=mayBe.orElseThrow(
                ()->new RuntimeException("not found")
        );
        System.out.println(newRes);
    }
}

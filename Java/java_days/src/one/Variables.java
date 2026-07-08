package one;

public class Variables {
    public static void main(String[] args) {
        //one.Variables
        int a;
        String name;

        a=10;
        name="Ashu";

        int age=20;

        System.out.println(a +" "+ name);
        System.out.println(String.format("Hello, %s. I am %d years old", name, age));
//        String-template "STR" this was used in java 21 and 23 as preview so in further version this does not exist

//        String message= STR."Hello, \{name}. I am \{age} years old";
//        System.out.println(message);
//        System.out.println(STR."Hello, \{name}.");


        //Constants => Here value of variable cannot be changed
        final String n_name="Ashu";

    }
}

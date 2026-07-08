package six.inbuild;

import java.util.function.Function;

public class FunctionInterfaceDemo {

    public static Function<Integer,Integer>addFunction=(a)->a+5;

    public static Function<Integer,Integer>subFunction=(b)->b-10;

    //channing in function interface
    public static Function<Integer,Integer>combinedFunction=addFunction.andThen(subFunction);
    static void main(String[] args) {
        System.out.println(addFunction.apply(10));
        System.out.println(subFunction.apply(30));
        System.out.println(combinedFunction.apply(50));

    }
}

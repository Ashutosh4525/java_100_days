package two;

import java.util.Arrays;

public class VariablesNames {
    public static void main(String[] args) {
//    String name="Ashu";
//    int age=25;
//    Boolean num=true;
//    byte n=127;  //-127 to 127  else error
//    float f=2928.88f; //if 'f' is not written then it will be considered as double
//    double d=328.88;
//    char a='a';
//    char b="c"; //char declared value should be in (' ') else error

        //Unicode
        /*    char uni='0x0033' //in this 0x has replacement as */
//        char codeDemo1 = '\u0033';
//        System.out.println(codeDemo1);

        //remember String is a class name when declaring string we create an object of string

        //Array
//        int[] arr={2,4,3,5};
//        System.out.println(Arrays.toString(arr));
//        //enhanced for loop
//        for(int a: arr){
//            System.out.println(a);
//        }

        //while loop
//        int num=1;
//        while(num>0){
//            System.out.println(num);
//            num--;
//        }

        //do-while run at-least ones
//        do{
//            System.out.println(num);
//            num--;
//        }while (num>1);

        //Switch
//        String day="Monday";
//        switch (day){
//            case "Sunday":
//                System.out.println("Weekend");
//                break;
//            case "Monday":
//                System.out.println("Weekday");
//                break;
//            case "Tuesday":
//                System.out.println("Weekday");
//                break;
//            default:
//                System.out.println("Invalid");
//
//        }
//        String day1="Sunday";
//        switch (day1){
//            case "Monday" -> System.out.println("Weekday");
//            case "Tuesday" -> System.out.println("Weekday");
//            case "Sunday" -> System.out.println("Weekend");
//            case "Wednesday" -> System.out.println("Weekday");
//            default ->  System.out.println("Correct week");
//        }

        //jump statement
        //break;
        //continue;
        //return is also a jump statement but only used in the function/method

        for(int i=0;i<10;i++){
//            if(i==3) continue; //this skips the if condition that is i=3
            if(i==3) break; //this ends the iteration if i=3
            System.out.println("Count "+ i);
        }

    }
}

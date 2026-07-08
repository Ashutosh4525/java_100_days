package five;


import java.io.FileNotFoundException;
import java.io.FileReader;

public class ExceptionDemo {
     static void main(String[] args){
//        int a= 10;
//        int result=10/0;
//         System.out.println("Done");

         try {
             //in this block we put statement that would cause an exception
             //in this result1 will cause exception
             int result=10/4;
//             int result1=10/0;
             System.out.println(result);
         }
         catch (Exception e){
             //exception handling statements
             System.out.println("Problem is arrived");
         }

         int[] arr={1,2,3};
         try {
             System.out.println(arr[6]);
         }catch (IndexOutOfBoundsException i){
             System.out.println("exception");
         }//catch (ArithmeticException a){
//             System.out.println(a+"exception");
//         }

         //checked is something that is necessary to be defined
         //unchecked not necessary to be handled
         //runtime exception is unchecked others are checked

         //checked
         try {
             FileReader f=new FileReader("abc.txt");
         }catch (FileNotFoundException e){
//             throw new RuntimeException(e);
             System.out.println("exception");
         }
//finally resource management

    }
}

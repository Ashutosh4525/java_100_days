package five;

//User created Exceptions [Custom Exception]
class BookUnavailableException extends Exception{
    public BookUnavailableException(String message ){
        super(message);
    }
}
class NotAMember extends Exception{
    public NotAMember(String message){
        super(message);
    }
}

class Lib{
    int availableBooks=3;


    public void borrowBook(String Membername,int bookRequested) throws Exception {
        if (bookRequested > availableBooks)
            throw new BookUnavailableException("Not enough book");
        if (Membername==null||Membername.isEmpty())
            throw new NotAMember("Not a member");
//class Lib{
//    int availableBooks=3;
//
//    //use of throws in methods
//    //because of this you have to handle it in main class
//    public void borrowBook(int bookRequested) throws Exception {
//            if (bookRequested > availableBooks)
//                throw new Exception("Not enough book");

        //Use of throw
//        public void borrowBook(int bookRequested)  {
//            try {
//                if (bookRequested>availableBooks)
//                    throw new Exception("Not enough book");
//            }catch (Exception e){
//                System.out.println(e);
//            }
//        try {
//            int[] books={101,201,301};
//            System.out.println("requested books: "+books[bookRequested]);
//        }
//        catch (ArrayIndexOutOfBoundsException e){
//            System.out.println("invalid index");
//        }catch (NullPointerException e){
//            System.out.println("Null value");
//        }

//        try {
//            if (bookRequested<books.length){
//                System.out.println("requested books: "+books[bookRequested]);
//            }else {
//                System.out.println("invalid");
//            }
//        }catch (Exception e){
//            System.out.println("invalid"+e.getMessage());
//        }

    }
}
public class Library {
    static void main(String[] args) {
        Lib l1 = new Lib();
        try {
            l1.borrowBook("Ashu", 1);
            l1.borrowBook("", 1);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
            System.out.println(e);
        }

    }
}

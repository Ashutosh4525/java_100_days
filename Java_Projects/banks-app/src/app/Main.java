package app;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        boolean running=true;
        System.out.println("Welcome to Console Bank");
        while (running) {
            System.out.println("""
                    1) Open Account
                    2) Deposit
                    3) Withdraw
                    4) Transfer
                    5) Account Statement
                    6) List Accounts
                    7) Search Accounts by Customers
                    8) Exit
                    """);
            Scanner scanner=new Scanner(System.in);
            System.out.println("Choose: ");
            String choice=scanner.next().trim();
            System.out.println("Option chosen: "+choice);
//            if (choice.equals("8")){
//                return;
//            }
            switch (choice){
                case "1"-> System.out.println("open account");
                case "8"-> running=false;

            }
        }

    }
}

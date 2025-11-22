package bankproject;

import java.util.Scanner;

public class IPPB_main {
    public static void main(String[] args) {

        int choice;
        Scanner sc = new Scanner(System.in);
        IPPB_pd bp = new IPPB_pd();

        do {
            System.out.println("\n  Welcome to My_IPPB ");
            
            System.out.println("Enter your choice:");
            
            System.out.println("0. Exit");
            
            System.out.println("1. Add Customer");
            
            System.out.println("2. Credit Money");
            
            System.out.println("3. Debit Money");
            
            System.out.println("4. Delete account");

            
            System.out.println("5. Check Balance / View All Customers");
            
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    bp.addCustomer();
                    break;
                case 2:
                    bp.creditMoney();
                    break;
                case 3:
                    bp.debitMoney();
                    break;
                case 4:
                    bp.deleteAccount();
                    break;
                case 5:
                    bp.checkBalance();
                    break;
                case 0:
                    System.out.println("Thank you for using My_IPPB. ");
                    break;
                default:
                    System.out.println("Enter a correct Number!");
            }

        } while (choice != 0);

        sc.close();
    }
}
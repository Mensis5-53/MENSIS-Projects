import java.util.Scanner;
import java.lang.Math;

public class MultiItemShop {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        double eggsTotal, cerealTotal, riceTotal, milkTotal, absTotal, cashier;
        int choice, quantity, loop, eggs, cereal, rice, milk, paymentOpt;
        eggsTotal = 0; cerealTotal = 0; riceTotal = 0; milkTotal = 0; absTotal = 0;
        eggs = 0; cereal = 0; rice = 0; milk = 0; loop = 0;
        
        
        System.out.println("===== SELF-CHECKOUT MACHINE =====");
        do {
        System.out.println("\nProduct Options:");
        System.out.println("1. Eggs");
        System.out.println("2. Cereal");
        System.out.println("3. Rice");
        System.out.println("4. Milk");
        System.out.print("Product: ");
        choice = scan.nextInt();
        if (choice == 3) {
            System.out.print("Enter Quantity (Kg):");
        } else if (choice == 1 || choice == 2 || choice == 4) {
        System.out.print("Enter Quantity: ");
        } else {
            System.out.println("Invalid Option");
        }
        quantity = scan.nextInt();
            switch (choice) {
                case 1:
                    eggs += quantity;
                    break;
                case 2:
                    cereal += quantity;
                    break;
                case 3:
                    rice += quantity;
                    break;
                case 4:
                    milk += quantity;
                    break;
            }
        System.out.println("Press 0 to proceed to payment.");
        System.out.println("Press 1 to add a product.");
        loop = scan.nextInt();
        } while (loop == 1);
        
        System.out.println("\n----- PAYMENT -----");
        System.out.println("Products: ");
        if (eggs > 0) {
            System.out.println(eggs + " Eggs");
            eggsTotal = eggs * 9.99;
        }
        if (cereal > 0) {
            System.out.println(cereal + " Boxes of Cereal");
            cerealTotal = cereal * 29.99;
        }
        if (rice > 0) {
            System.out.println(rice + "Kg of Rice");
            riceTotal = rice * 62.49;
        }
        if (milk > 0) {
            System.out.println(milk + " Carton of Milk");
            milkTotal = milk * 84.99;
        }
        absTotal = eggsTotal + cerealTotal + riceTotal + milkTotal;
        System.out.printf("\nTOTAL: %.2f", absTotal);
        System.out.println("Php");
        System.out.println("Select Payment Option");
        System.out.println("1. Cash");
        System.out.println("2. Credit/Debit Card");
        System.out.println("3. Online Payment Options");
        System.out.print("Payment Choice: ");
        paymentOpt = scan.nextInt();
        
        if (paymentOpt == 1 || paymentOpt == 3) {
            cashier = (int) (Math.random() * 15) + 1;
            System.out.println("Please proceed to cashier " + cashier + " to complete your transaction.");
            System.out.println("PLEASE PRESENT RECEIPT TO CASHIER.");
        } else if (paymentOpt == 2) {
            System.out.println("Please Insert Card");
            System.out.println("Printing Receipt...");
        }
        
    }
}

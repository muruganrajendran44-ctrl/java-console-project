package console;

import java.util.Scanner;

public class Project1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GroceryLogic logic = new GroceryLogic();
        int choice;

        do {
            System.out.println("\n==============================");
            System.out.println("   GROCERY SELLING SYSTEM");
            System.out.println("==============================");
            System.out.println("1. Add Item");
            System.out.println("2. Remove Item");
            System.out.println("3. Show Items");
            System.out.println("4. Print Bill");
            System.out.println("5. Clear Cart");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    GroceryItem item = new GroceryItem();

                    System.out.print("Enter Item Name: ");
                    item.setItemName(sc.next());

                    System.out.print("Enter Quantity: ");
                    item.setQuantity(sc.nextInt());

                    System.out.print("Enter Price: ");
                    item.setPrice(sc.nextDouble());

                    logic.addItem(item);
                    System.out.println("Item Added Successfully!");
                    break;

                case 2:
                    System.out.print("Enter Item Name to Remove: ");
                    String name = sc.next();
                    if (logic.removeItem(name)) {
                        System.out.println("Item Removed Successfully!");
                    } else {
                        System.out.println("Item Not Found!");
                    }
                    break;

                case 3:
                    logic.showItems();
                    break;

                case 4:
                    if (logic.isEmpty()) {
                        System.out.println("No Items to Print Bill!");
                        break;
                    }

                    double total = logic.calculateTotal();
                    double gst = total * 0.05;

                    System.out.println("\n=========== BILL ===========");
                    System.out.println("Total Amount : ₹" + total);
                    System.out.println("GST (5%)     : ₹" + gst);
                    System.out.println("Grand Total  : ₹" + (total + gst));
                    System.out.println("=============================");
                    break;

                case 5:
                    logic.clearCart();
                    System.out.println("Cart Cleared Successfully!");
                    break;

                case 6:
                    System.out.println("Thank you! Visit Again");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}

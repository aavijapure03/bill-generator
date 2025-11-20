import java.util.*;

public class SimpleBillGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== SIMPLE BILL GENERATOR =====");
        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        sc.nextLine();  

        String[] itemName = new String[n];
        int[] quantity = new int[n];
        double[] price = new double[n];
        double total = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("\nItem " + (i + 1) + ":");
            System.out.print("Enter item name: ");
            itemName[i] = sc.nextLine();

            System.out.print("Enter quantity: ");
            quantity[i] = sc.nextInt();

            System.out.print("Enter price per item: ");
            price[i] = sc.nextDouble();
            sc.nextLine();

            total += quantity[i] * price[i];
        }

        System.out.println("\n===== BILL SUMMARY =====");
        System.out.printf("%-15s %-10s %-10s %-10s\n", "Item", "Qty", "Price", "Total");

        for (int i = 0; i < n; i++) {
            double itemTotal = quantity[i] * price[i];
            System.out.printf("%-15s %-10d %-10.2f %-10.2f\n", itemName[i], quantity[i], price[i], itemTotal);
        }

        System.out.println("------------------------------------------");
        System.out.printf("Grand Total: %.2f\n", total);
        System.out.println("==========================================");
    }
}

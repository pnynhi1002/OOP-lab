package Order;

import java.util.Scanner;

public class TestOrder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Order ID: ");
        int orderId = scanner.nextInt();
        Order order = new Order(orderId);

        System.out.print("Enter number of items: ");
        int itemCount = scanner.nextInt();
        scanner.nextLine(); // clear buffer

        for (int i = 1; i <= itemCount; i++) {
            System.out.println("Item #" + i);

            System.out.print("Enter item ID: ");
            int itemId = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            System.out.print("Enter item name: ");
            String name = scanner.nextLine();

            System.out.print("Enter item price: ");
            double price = scanner.nextDouble();
            scanner.nextLine(); // clear buffer

            Item item = new Item(itemId, name, price);
            order.addItem(item);
        }

        double average = order.calculateAverageCost();
        System.out.println("Average cost of items in Order #" + order.getID() + " is: " + average);
    }
}

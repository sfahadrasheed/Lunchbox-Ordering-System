import java.util.Scanner;
import java.security.SecureRandom;

public class Lunch {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        SecureRandom srandom = new SecureRandom();

        Lunchbox[] orders = new Lunchbox[10];
        int count = 0;

        String[] desserts = { "rolls", "Cake", "Candy", "Chocolate", "Donuts" };

        boolean exit = false;

        System.out.println("what you need?.");

        while (!exit) {

            System.out.printf(
                "% Menu:%n1) Add a NEW order %n 2) Add quantity%n 3) Mark delivered%n 4) View orders%n 5) Total sales%n 6) Exit%n");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    if (count < orders.length) {

                        System.out.print("Customer name: ");
                        String name = input.nextLine();

                        System.out.print("Main item: ");
                        String item = input.nextLine();

                        System.out.print("Quantity: ");
                        int qty = input.nextInt();

                        System.out.print("Price: ");
                        double price = input.nextDouble();
                        input.nextLine();

                        orders[count] = new Lunchbox(name, item, qty, price);

                        // optional random dessert
                        String freeDessert = desserts[srandom.nextInt(desserts.length)];
                        System.out.println("Lucy added a free " + freeDessert);

                        count++;
                    }
                    break;

                case 2:
                    System.out.print("Enter order number: ");
                    int addIndex = input.nextInt();

                    if (addIndex >= 0 && addIndex < count) {
                        System.out.print("Extra quantity: ");
                        int extra = input.nextInt();

                        orders[addIndex].setQuantity(
                            orders[addIndex].getQuantity() + extra
                        );
                    }
                    break;

                case 3:
                    System.out.print("Enter order number: ");
                    int delIndex = input.nextInt();

                    if (delIndex >= 0 && delIndex < count) {
                        orders[delIndex].markDelivered();
                    }
                    break;

                case 4:
                    for (int i = 0; i < count; i++) {
                        System.out.print(i + ") ");
                        orders[i].displayOrder();
                    }
                    break;

                case 5:
                    double total = 0;

                    for (int i = 0; i < count; i++) {
                        total += orders[i].calculateCost();
                    }

                    System.out.printf("Total Sales: $%.2f%n", total);
                    break;

                case 6:
                    exit = true;
                    break;

                default:
                    System.out.println("exit");
                    break;
            }
        }

        input.close();
    }
}
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Please enter the price of the item: $");
        double itemPrice = scanner.nextDouble();

        double shippingCost;

        if (itemPrice >= 100.00) {
            shippingCost = 0.00;
            System.out.println("Congratulations! You qualify for free shipping.");
        } else {
            shippingCost = itemPrice * 0.02;
        }

        double totalPrice = itemPrice + shippingCost;

        System.out.println("Item Price:    $" + itemPrice);
        System.out.println("Shipping Cost: $" + shippingCost);
        System.out.println("Total Price:   $" + totalPrice);

        scanner.close();
    }
}
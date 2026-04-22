import java.util.Scanner;

public class EcommerceApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double price, discount, shipping, finalPrice;
        int quantity;
        String userType;
        boolean isPrime;

        System.out.print("Enter product price: ");
        price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        quantity = sc.nextInt();

        System.out.print("Enter user type (regular/premium): ");
        userType = sc.next();

        System.out.print("Is Prime member? (true/false): ");
        isPrime = sc.nextBoolean();

        double total = price * quantity;

        discount = (userType.equalsIgnoreCase("premium")) ? (0.20 * total)
                    : (total > 1000) ? (0.10 * total)
                    : 0;

        shipping = isPrime ? 0
                   : (total > 500) ? 50
                   : 100;

        finalPrice = total - discount + shipping;

        String message = (total <= 0)
                        ? "Invalid order!"
                        : "Order placed successfully!";

        System.out.println("\n----- QuickShop Order Summary -----");
        System.out.println("Total Amount: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Shipping Charges: " + shipping);
        System.out.println("Final Payable: " + finalPrice);
        System.out.println(message);

        sc.close();
    }
}
import java.util.Scanner;

public class AndOr {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first boolean value (true/false): ");
        boolean a = sc.nextBoolean();

        System.out.print("Enter second boolean value (true/false): ");
        boolean b = sc.nextBoolean();

        String andResult = (a && b) ? "AND is TRUE" : "AND is FALSE";
        String orResult  = (a || b) ? "OR is TRUE"  : "OR is FALSE";

        System.out.println("AND Result: " + andResult);
        System.out.println("OR Result: " + orResult);

    }
}
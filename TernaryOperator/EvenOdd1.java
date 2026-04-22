import java.util.Scanner;
class EvenOdd1{
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter num:");
		int num=sc.nextInt();

		String op = (num/2)*2==num? " is even": " is odd";
		System.out.println(op);
	}
}
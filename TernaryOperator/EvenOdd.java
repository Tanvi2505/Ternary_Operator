import java.util.Scanner;
class EvenOdd{
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter num:");
		int num=sc.nextInt();
		

		String op = (num%2==0)? "is Even":"is Odd";

		System.out.println(op);

	}
}
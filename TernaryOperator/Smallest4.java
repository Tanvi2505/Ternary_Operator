import java.util.Scanner;
class Smallest4{
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter num1:");
		int num1=sc.nextInt();
		System.out.println("Enter num2:");
		int num2=sc.nextInt();
		System.out.println("Enter num3:");
		int num3=sc.nextInt();
		System.out.println("Enter num4:");
		int num4=sc.nextInt();

		int min1 = num1<num2?num1:num2;
		int min2 = num3<num4?num3:num4;
		int min3 = min1<min2?min1:min2;
		System.out.println(min3);
	}
}


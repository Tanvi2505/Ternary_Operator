import java.util.Scanner;
class Largest4{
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

		int max1 = num1>num2?num1:num2;
		int max2 = num3>num4?num3:num4;
		int max3 = max1>max2?max1:max2;
		System.out.println(max3);
	}
}


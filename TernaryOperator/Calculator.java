import java.util.Scanner;
class Calculator{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Operand 1:");
		double opr1 = sc.nextDouble();
		System.out.println("Enter Operator:");
		char opr = sc.next().charAt(0);
		System.out.println("Enter a Operand 2:");
		double opr2 = sc.nextDouble();

		double op=0;
		op= 
		(opr=='+')?
		opr1+opr2:
		(opr=='-')?
		opr1-opr2:
		(opr=='*')?
		opr1*opr2:
		(opr=='/')?
		opr1/opr2:
		(opr=='%')?
		opr1%opr2:
		Double.MAX_VALUE;

		String exp = opr1+" "+opr+" "+opr2+" = "+op;
		System.out.println(op==Double.MAX_VALUE?"Operator INVALID":exp);
		


	}
}
class AlphabetOrNot{
	public static void main(String[] args) {
		System.out.println("Enter a Character:");
		char ch= new java.util.Scanner (System.in) .next().charAt(0);
		System.out.println(ch);
		System.out.println((ch>=65 && ch<=90)||(ch>=97&& ch<=122));

	}
}
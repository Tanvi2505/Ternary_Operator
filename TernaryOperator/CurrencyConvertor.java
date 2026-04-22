import java.util.Scanner;

class CurrencyConvertor
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

      
        System.out.println(
            "1.) USD\n" +
            "2.) EUR\n" +
            "3.) KWD\n" +
            "4.) GBP\n" +
            "5.) AUD\n" +
            "6.) CAD\n" +
            "7.) SGD\n" +
            "8.) JPY\n" +
            "9.) CHF\n" +
            "10.) AED");


        System.out.println("Enter your Currency:");
        String curr = sc.next().toUpperCase();

        System.out.println();

          System.out.println("Enter the Amount in INR: ");
         double amt = sc.nextDouble();

         double conv=0;

         conv=
         (curr.equals("USD"))?
         amt*0.0107:
          (curr.equals("EUR"))?
         amt*0.0091:
          (curr.equals("KWD"))?
         amt*0.00329:
          (curr.equals("GBP"))?
         amt*0.00792:
          (curr.equals("AUD"))?
         amt*0.01494:
          (curr.equals("CAD"))?
         amt*0.01461:
          (curr.equals("SGD"))?
         amt*0.01361:
          (curr.equals("JPY"))?
         amt*1.70315:
          (curr.equals("CHF"))?
         amt*0.00834:
          (curr.equals("AED"))?
         amt*0.0393:
         Double.MAX_VALUE;

         String rep=amt+"INR ="+String.format("%.3f",conv)+curr;

         System.out.println(conv==Double.MAX_VALUE?"INVALID CURR":rep);




    }
}
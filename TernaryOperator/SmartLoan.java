import java.util.Scanner;

class SmartLoan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double principal, annualRate, monthlyRate, emi, totalPayment, totalInterest;
        int tenure;
        boolean isSalarised;

        System.out.println("Enter loan amount: ");
        principal = sc.nextDouble();

        System.out.println("Enter annual interest rate: ");
        annualRate = sc.nextDouble();

        System.out.println("Enter tenure (months): ");
        tenure = sc.nextInt();

        System.out.println("Is Salarised (true/false): ");
        isSalarised = sc.nextBoolean();

        monthlyRate = annualRate / (12 * 100);

        emi = (monthlyRate == 0)
                ? (principal / tenure)
                : (principal * monthlyRate * Math.pow(1 + monthlyRate, tenure))
                / (Math.pow(1 + monthlyRate, tenure) - 1);

        totalPayment = emi * tenure;
        totalInterest = totalPayment - principal;

        String eligibility = (principal <= 500000 && isSalarised)
                ? "Easily Eligible"
                : (principal <= 1000000)
                ? "Eligible with Conditions"
                : "High Risk / Not Easily Eligible";

        String emiStatus = (emi < 5000)
                ? "Low EMI"
                : (emi < 20000)
                ? "Moderate EMI"
                : "High EMI";

        String message = (principal <= 0 || tenure <= 0)
                ? "Invalid loan details"
                : "Loan calculation successful";

        System.out.println("\n****** Bank Loan Summary ******");
        System.out.println("Message: " + message);
        System.out.println("EMI per month: " + emi);
        System.out.println("Total payment: " + totalPayment);
        System.out.println("Total Interest: " + totalInterest);
        System.out.println("Eligibility: " + eligibility);
        System.out.println("EMI status: " + emiStatus);
    }
}
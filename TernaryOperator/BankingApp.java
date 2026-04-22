import java.util.Scanner;

public class BankingApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance, amount = 0, newBalance;
        int choice;
        boolean isSalaryAccount;

        System.out.print("Enter current balance: ");
        balance = sc.nextDouble();

        System.out.print("Is salary account? (true/false): ");
        isSalaryAccount = sc.nextBoolean();

        System.out.println("\n1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Loan Eligibility");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        if (choice == 1 || choice == 2) {
            System.out.print("Enter amount: ");
            amount = sc.nextDouble();
        }

        newBalance = (choice == 1) ? (balance + amount)
                    : (choice == 2) ? (amount <= balance ? (balance - amount) : balance)
                    : balance;

        String loanStatus = (balance > 50000 && isSalaryAccount) ? "Eligible for Loan"
                            : (balance > 20000) ? "Eligible for Small Loan"
                            : "Not Eligible for Loan";

        String message = (choice == 1) ? "Deposit Successful!"
                        : (choice == 2) ? (amount <= balance ? "Withdrawal Successful!" : "Insufficient Balance!")
                        : (choice == 3) ? loanStatus
                        : "Invalid Choice!";

        System.out.println("\n----- Banking Summary -----");
        System.out.println("Updated Balance: " + newBalance);
        System.out.println(message);

        sc.close();
    }
}
import java.util.Scanner;

public class loop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of members: ");
        int numMembers = scanner.nextInt();

        // Using for loop
        System.out.println("\nUsing For Loop:");
        forLoopInvestmentCalculation(scanner, numMembers);

        // Using while loop
        System.out.println("\nUsing While Loop:");
        whileLoopInvestmentCalculation(scanner, numMembers);
    }

    private static void forLoopInvestmentCalculation(Scanner scanner, int numMembers) {
        double totalInvestmentValue = 0;
        for (int i = 1; i <= numMembers; i++) {
            System.out.print("Enter principal amount for member " + i + ": ");
            double principal = scanner.nextDouble();
            System.out.print("Enter time period (in years) for member " + i + ": ");
            double time = scanner.nextDouble();

            double interest = principal * 0.05 * time;
            double investmentValue = principal + interest;

            System.out.println("Member " + i + "'s investment value after " + time + " years: " + investmentValue);
            totalInvestmentValue += investmentValue;
        }
        System.out.println("Total investment value for all members: " + totalInvestmentValue);
    }

    private static void whileLoopInvestmentCalculation(Scanner scanner, int numMembers) {
        double totalInvestmentValue = 0;
        int i = 1;
        while (i <= numMembers) {
            System.out.print("Enter principal amount for member " + i + ": ");
            double principal = scanner.nextDouble();
            System.out.print("Enter time period (in years) for member " + i + ": ");
            double time = scanner.nextDouble();

            double interest = principal * 0.05 * time;
            double investmentValue = principal + interest;

            System.out.println("Member " + i + "'s investment value after " + time + " years: " + investmentValue);
            totalInvestmentValue += investmentValue;
            i++;
        }
        System.out.println("Total investment value for all members: " + totalInvestmentValue);
    }
}

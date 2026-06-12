//Brittany Romero, CIS406, Lab Submission: Interest Rate Calculator Part 2
package interestRateCalculatorPart2;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class InterestRateCalculatorPart2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Welcome to the Interest Calculator\n");
		
		String choice = "y";
		while(choice.equalsIgnoreCase("y")) {
			
			double loanAmount = getValidDouble(sc, "Enter loan amount: ");
			
			double interestRate = getValidDouble(sc, "Enter interest rate: ");
			
			double interestFactor = interestRate / 100;
			double interest = loanAmount * interestFactor;
			
			NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.US);
			NumberFormat percentFormatter = NumberFormat.getPercentInstance(Locale.US);
			
			percentFormatter.setMaximumFractionDigits(3);
			
			System.out.println("Loan amount:          " + currencyFormatter.format(loanAmount));
			System.out.println("Interest rate:        " + percentFormatter.format(interestFactor));
			System.out.println("Interest:             " + currencyFormatter.format(interest));
			System.out.println();
			
			System.out.print("Continue? (y/n): ");
			choice = sc.next();
			System.out.println();
			
		}
		
		System.out.println("Bye!!!");
		sc.close();

	}
	
	private static double getValidDouble(Scanner sc, String prompt) {
		double value = 0.0;
		boolean isValid = false;
		
		while (!isValid) {
			System.out.print(prompt);
			String input = sc.next();
			try {
				value = Double.parseDouble(input);
				isValid = true;
			} catch (NumberFormatException e) {
				System.out.println("Error! Invalid numeric value. Try again.");
			}
		}
		
		return value;
	}

}

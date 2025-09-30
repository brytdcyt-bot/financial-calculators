package com.pluralsight;

import java.util.Scanner;

public class financialCalc {

    // An application that provides a selection of financial aid calculators
    // The screen should prompt the user to select which calculator type they want to use:
    // Mortgage, Compound Interest, Annuity Interest


    public static void main(String[] args) {

        // Creates new scanner
        Scanner input = new Scanner(System.in);

        // Prompts user for which calculator to run
        System.out.println("""
                Hi, which financial calculator do you want to use?
                (1) Mortgage Calculator
                (2) Compound Interest Calculator
                (3) Annual Interest Calculator
                (4) More Info""");

        // Saves user selection in whichCalculator variable
        int whichCalculator = input.nextInt();
        input.nextLine();

        switch (whichCalculator) {
            case 1:
                mortgageCalculator(input);
                break;
            case 2:
                compoundInterestRate(input);
                break;
            case 3:
                annuityInterestCalculator(input);
                break;
            case 4:
                System.out.println("""
                        Mortgage calculator will determine how much a monthly payment for a loan would be (minus any
                        insurance or taxes), as well as how much interest you would pay over the life of the loan.
                        Interest calculator will determines the future value of a one-time deposit assuming compound interest.
                        Annuity value calculator will determines the present value of an ordinary annuity.
                        To go back to main menu, rerun program. 
                        """);
            default:
                System.out.println("Invalid choice. Try again.");
        }

    }

    // Mortgage Calculator
    public static void mortgageCalculator(Scanner input) {
        System.out.print("Enter loan amount: ");
        double principal = input.nextDouble();

        System.out.print("Enter annual interest rate (percent): ");
        double annualRate = input.nextDouble();
        double monthlyRate = annualRate / 100 / 12;

        System.out.print("Enter loan term (years): ");
        int years = input.nextInt();
        int months = years * 12;

        // Mortgage formula: M = P * r * (1+r)^n / ((1+r)^n - 1)
        double monthlyPayment = principal * monthlyRate * Math.pow(1 + monthlyRate, months)
                / (Math.pow(1 + monthlyRate, months) - 1);
        double totalPayment = monthlyPayment * months;
        double totalInterest = totalPayment - principal;

        System.out.printf("Monthly Payment: $%.2f%n", monthlyPayment);
        System.out.printf("Total Payment: $%.2f%n", totalPayment);
        System.out.printf("Total Interest: $%.2f%n", totalInterest);
    }

    // Compound Interest Calculator
    public static void compoundInterestRate(Scanner input) {
        System.out.print("Enter principal amount: ");
        double principal = input.nextDouble();

        System.out.print("Enter annual interest rate (percent): ");
        double rate = input.nextDouble() / 100;

        System.out.print("Enter number of years: ");
        int years = input.nextInt();

        System.out.print("Enter number of times interest is compounded per year: ");
        int n = input.nextInt();

        double amount = principal * Math.pow(1 + rate / n, n * years);

        System.out.printf("Future Value: $%.2f%n", amount);
    }

    // Annuity Interest Calculator (Present Value of Ordinary Annuity)
    public static void annuityInterestCalculator(Scanner input) {
        System.out.print("Enter payment per period: ");
        double payment = input.nextDouble();

        System.out.print("Enter annual interest rate (percent): ");
        double rate = input.nextDouble() / 100;

        System.out.print("Enter number of periods: ");
        int periods = input.nextInt();

        System.out.print("Enter number of compounding periods per year: ");
        int n = input.nextInt();

        double periodicRate = rate / n;
        double presentValue = payment * (1 - Math.pow(1 + periodicRate, -periods)) / periodicRate;

        System.out.printf("Present Value of Annuity: $%.2f%n", presentValue);
    }
}
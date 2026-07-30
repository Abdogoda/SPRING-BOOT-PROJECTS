package com.games;

import java.text.NumberFormat;
import java.util.Scanner;

public class MortgageCalculator {
    public static void main(String[] args){
        final byte MONTH_IN_YEAR = 12;
        final byte PERCENT = 100;

        System.out.println("\tWelcome to our Mortgage Calculator\n");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Loan amount: $");
        double loan = scanner.nextDouble();

        System.out.println("Annual interset rate (%): ");
        double rate = scanner.nextDouble();

        System.out.println("Loan term (years): ");
        int years = scanner.nextInt();

        double monthlyRate = (rate / PERCENT) / MONTH_IN_YEAR;
        int months = years * MONTH_IN_YEAR;

        double payment = loan *
                (monthlyRate * Math.pow(1+monthlyRate, months)) /
                (Math.pow(1+monthlyRate, months) - 1);

        System.out.println("\nMonthly payment: " + NumberFormat.getCurrencyInstance().format(payment));
    }
}

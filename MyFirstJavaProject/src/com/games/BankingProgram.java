package com.games;

import java.util.Scanner;

public class BankingProgram {
    static Scanner scanner = new Scanner(System.in);

    static void main(String[] args) {
        boolean isRunning = true;
        double balance = 0;
        int choice;

        System.out.println("*".repeat(10));
        System.out.println("Banking Program");

        while(isRunning){
            System.out.println("*".repeat(10));
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            System.out.print("Enter your choice (1-4): ");
            choice = scanner.nextInt();

            switch (choice){
                case 1 -> showBalance(balance);
                case 2 -> balance += deposit();
                case 3 -> balance -= withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("Invalid Operation!");
            }

            System.out.print("Do you want to make another operation (1,0)? ");
            int anotherOp = scanner.nextInt();
            if (anotherOp != 1) break;
        }


        scanner.close();
    }

    static void showBalance(double balance){
        System.out.printf("$%.2f\n", balance);
    }
    static double deposit(){
        double amount;

        System.out.print("Enter the amount to be deposited: ");
        amount = scanner.nextDouble();

        if(amount < 0){
            System.out.println("Amount cannot be negative");
            return 0;
        }

        System.out.println("Deposit added successfully");
        return amount;
    }
    static double withdraw(double balance){
        double amount = 0;
        System.out.print("Enter amount to be withdraw: ");
        amount = scanner.nextDouble();
        if(amount > balance){
            System.out.println("Insufficient funds!");
            return 0;
        } else if (amount < 0) {
            System.out.println("Amount cannot be negative!");
            return 0;
        }else {
            System.out.println("Your withdraw is done successfully");
            return amount;
        }
    }

}

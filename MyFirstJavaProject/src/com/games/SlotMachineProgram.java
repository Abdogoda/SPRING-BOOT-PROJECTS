package com.games;

import java.util.Random;
import java.util.Scanner;

public class SlotMachineProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int balance = 100, bet, payout;
        String[] row;
        String exit;

        System.out.println("=".repeat(20));
        System.out.println("SLOTS MACHINE PROGRAM");
        System.out.println("Symbols: 🎁 🥩 🍊 🍉 🍌");
        System.out.println("=".repeat(20));

        while(balance > 0){
            System.out.println("Current Balance: $" + balance);

            System.out.print("Place your bet amount: ");
            bet = scanner.nextInt();
            scanner.nextLine();

            if(bet > balance){
                System.out.println("INSUFFICIENT FUNDS!");
                continue;
            } else if (bet <= 0) {
                System.out.println("Bet must be greater than 0!");
                continue;
            }else{
                balance -= bet;
            }

            System.out.println("Spinning...");
            row = spinRow();
            printRow(row);

            payout = getPayout(row, bet);
            if(payout > 0){
                balance += payout;
                System.out.println("You won $" + payout);
            }else{
                System.out.println("Sorry you lost this round!");
            }

            System.out.print("If you want quit type exit: ");
            exit = scanner.nextLine();
            if(exit.equals("exit")) break;
        }

        System.out.println("GAME OVER, Your final balance is $" + balance);

        scanner.close();
    }

    static String[] spinRow(){
        String[] symbols = {"🎁", "🥩", "🍊", "🍉", "🍌"};
        String[] row = new String[3];
        Random random = new Random();

        for (int i = 0; i < 3; i++) {
            row[i] = symbols[random.nextInt(symbols.length)];

        }
        return row;
    }
    static void printRow(String[] row){
        System.out.println("*".repeat(14));
        System.out.println(" " + String.join(" | ", row));
        System.out.println("*".repeat(14));
    }
    static int getPayout(String[] row, int bet){
        if(row[0].equals(row[1]) && row[0].equals(row[2])){
            return switch (row[0]){
                case "🎁" -> bet * 3;
                case "🥩" -> bet * 4;
                case "🍊" -> bet * 5;
                case "🍉" -> bet * 6;
                case "🍌" -> bet * 7;
                default -> 0;
            };
        }else if(row[0].equals(row[1]) || row[1].equals(row[2])){
            return switch (row[1]){
                case "🎁" -> bet;
                case "🥩" -> bet * 2;
                case "🍊" -> bet * 3;
                case "🍉" -> bet * 5;
                case "🍌" -> bet * 6;
                default -> 0;
            };
        }
        return 0;
    }
}

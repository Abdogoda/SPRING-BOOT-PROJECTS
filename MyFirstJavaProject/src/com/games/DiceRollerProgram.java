package com.games;

import java.util.Random;
import java.util.Scanner;

public class DiceRollerProgram {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int numOfDice, total = 0;

        System.out.println("*".repeat(50));
        System.out.println("DICE ROLLER PROGRAM");

        System.out.print("Enter the # of dice to roll: ");
        numOfDice = scanner.nextInt();

        if(numOfDice > 0){
            for (int i = 0; i < numOfDice; i++) {
                int roll = random.nextInt(1, 7);
                System.out.println("You rolled " + roll);
                printDie(roll);
                total += roll;
            }
            System.out.println("Total: " + total);
        }else {
            System.out.println("# of dice must be greater than 0!");
        }

        System.out.println("*".repeat(50));


        scanner.close();
    }

    static void printDie(int roll){
        String dice1 = """
                 -------
                |       |
                |   ●   |
                |       |
                 -------
                """;
        String dice2 = """
                 -------
                | ●     |
                |       |
                |     ● |
                 -------
                """;
        String dice3 = """
                 -------
                | ●     |
                |   ●   |
                |     ● |
                 -------
                """;
        String dice4 = """
                 -------
                | ●   ● |
                |       |
                | ●   ● |
                 -------
                """;
        String dice5 = """
                 -------
                | ●   ● |
                |   ●   |
                | ●   ● |
                 -------
                """;
        String dice6 = """
                 -------
                | ●   ● |
                | ●   ● |
                | ●   ● |
                 -------
                """;
        String[] list = {dice1, dice2, dice3, dice4, dice5, dice6};
        System.out.println(list[roll-1]);
    }
}

package com.games;

import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int trys = 3, inp;
        int num = random.nextInt(1, 11);

        System.out.println("Guessing Game");

        while (trys > 0){
            System.out.print("Enter Your Number: ");
            inp = scanner.nextInt();

            if(inp == num) System.out.println("You guessed it right 🎉✨");
            else if(trys > 1) {
                if(inp < num) System.out.println("Too Low! Try higher");
                else System.out.println("Too High! Try lower");
            }
            else {
                System.out.println("You lose! 👎,  The number is " + num);
            }

            trys--;
        }

        scanner.close();
    }
}

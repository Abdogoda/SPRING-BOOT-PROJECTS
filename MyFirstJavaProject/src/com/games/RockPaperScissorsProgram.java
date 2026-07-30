package com.games;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class RockPaperScissorsProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        List<String> choices = Arrays.asList("paper", "scissors", "rock");
        String playerChoice, computerChoice;
        int playerScore = 0, computerScore = 0;

        System.out.println("=".repeat(20));
        System.out.println("Rock Paper Scissors Game");
        System.out.println("=".repeat(20));

        while(true){
            System.out.print("Enter your move (rock, paper, scissors, or exit): ");
            playerChoice = scanner.nextLine().toLowerCase();

            if(playerChoice.equals("exit")) break;

            if(!choices.contains(playerChoice)){
                System.out.println("Invalid choice, try again!");
                continue;
            }

            computerChoice = choices.get(random.nextInt(3));
            System.out.println("The Computer chose: " + computerChoice);

            if(computerChoice.equals(playerChoice)) {
                System.out.println("It's a tie!");
            }
            else if (doesBeat(choices, playerChoice, computerChoice)) {
                System.out.println("You win! 🎉");
                playerScore++;
            }else{
                System.out.println("You lose! 😢");
                computerScore++;
            }
            System.out.println("Score - You: " + playerScore + " | Computer: " + computerScore);
        }

        scanner.close();
    }

    public static boolean doesBeat(List<?> list, Object first, Object second) {
        int index1 = list.indexOf(first);
        int index2 = list.indexOf(second);

        if (index1 == -1 || index2 == -1) {
            return false;
        }

        int size = list.size();
        int distance = (index1 - index2 + size) % size;

        return distance == 1;
    }
}

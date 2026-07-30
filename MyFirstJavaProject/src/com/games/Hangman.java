package com.games;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Hangman {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> words = new ArrayList<>();
        String word = "messi";
        int wrongGuesses = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader("src/com/games/players.txt"))) {
            String line;
            while ((line = reader.readLine()) != null){
                words.add(line.trim());
            }

        }catch(Exception e){
            System.out.println("Something goes wrong: " + e.getMessage());
        }

        if(!words.isEmpty()){
            Random random = new Random();
            word = words.get(random.nextInt(words.size()));
        }

        String remaining = word;
        ArrayList<Character> wordChars = new ArrayList<>();

        for (int i = 0; i < word.length(); i++) {
            wordChars.add('_');
        }

        System.out.println("/".repeat(40));
        System.out.println("HANGMAN FOOTBALL PLAYER GAME");
        System.out.println("/".repeat(40) + "\n");
        System.out.println("PLAYER: " + getAnswer(wordChars) + "\n");

        while (true) {
            System.out.print("Enter a letter to guess: ");
            char c = scanner.next().trim().toLowerCase().charAt(0);

            int idx = remaining.indexOf(c);
            if (idx >= 0) {
                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == c) {
                        wordChars.set(i, c);
                        remaining = word.replace(c, '$');
                    }
                }

                System.out.println("CORRECT ✔, Next letter");
                System.out.println("YOUR ANSWER: " + getAnswer(wordChars));
            } else {
                System.out.println("WRONG ❌, Try again!");
                System.out.println(getHangmanArt(++wrongGuesses));
            }

            if (wrongGuesses >= 6) {
                System.out.println("LOSSER 😭");
                System.out.println("RIGHT PLAYER: " + word.toUpperCase() + "\n");
                break;
            }
            if (!wordChars.contains('_')) {
                System.out.println("WINNER 🥳🎉");
                System.out.println("RIGHT PLAYER: " + word.toUpperCase() + "\n");
                break;
            }
        }
        scanner.close();
    }

    static String getHangmanArt(int wrongGuesses){
        return switch (wrongGuesses){
            case 1 -> """
                       O
                    
                    
                      """;
            case 2 -> """
                        O
                        |
                    
                      """;
            case 3 -> """
                        O
                       /|
                    
                      """;
            case 4 -> """
                        O
                       /|\\
                    
                      """;
            case 5 -> """
                        O
                       /|\\
                       /
                      """;
            case 6 -> """
                        O
                       /|\\
                       / \\
                      """;
            default -> "";
        };
    }

    static String getAnswer(ArrayList<Character> wordChars){
        StringBuilder output = new StringBuilder();
        for(char c: wordChars){
            output.append(c).append(" ");
        }
        return output.toString();
    }
}

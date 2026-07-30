package com.games;

import java.util.Scanner;

public class FizzBuzz {
    static void main() {
        System.out.println("Welcome to the Fizz Buzz Game\n");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Number: ");
        int num = scanner.nextInt();

        String res = Integer.toString(num);

        if(num % 3 == 0 || num % 5 == 0){
            if(num % 3 != 0) res = "Fizz";
            else if(num % 5 != 0) res = "Buzz";
            else res = "FizzBuzz";
        }

        System.out.println(res);
    }
}

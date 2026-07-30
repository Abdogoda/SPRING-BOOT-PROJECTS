package com.games;

import java.util.Scanner;

public class Calculator {

    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double num1, num2, res = 0.0;
        char op;
        boolean validOp = true;

        System.out.println("Calculator Program");

        System.out.print("Enter First Number: ");
        num1 = scanner.nextDouble();

        System.out.print("Enter operator (+, -, *, /, ^): ");
        op = scanner.next().charAt(0);

        System.out.print("Enter Second Number: ");
        num2 = scanner.nextDouble();

        switch (op){
            case '+' -> res = num1 + num2;
            case '-' -> res = num1 - num2;
            case '*' -> res = num1 * num2;
            case '/' -> {
                if(num2 == 0){
                    System.out.println("Cannot divide by zero!");
                    validOp = false;
                }else {
                    res = num1 / num2;
                }
            }
            case '^' -> res = Math.pow(num1, num2);
            default -> {
                System.out.println("Wrong Operation!!");
                validOp = false;
            }
        }

        if (validOp) System.out.println(num1 + " " + op + " " + num2 + " = " + res);

        scanner.close();
    }
}

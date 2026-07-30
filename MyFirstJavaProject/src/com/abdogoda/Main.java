package com.abdogoda;

import java.awt.*;
import java.text.FieldPosition;
import java.text.NumberFormat;
import java.text.ParsePosition;
import java.util.Arrays;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        byte age = 30;
        int children = 12;
        long counts = 3_123_456_799L;
        float price = 10.23F;
        final float PI = 3.14F; // Cannot change later
        char letter = 'A';
        boolean isEligible = false;
        Date now = new Date();
        System.out.println(now.getTime());

        Point point = new Point(1, 1);
        Point point2 = point;
        point.x = 5;
        System.out.println(point2);

        //  String
        String message = "Hello \"World\"";
        System.out.println(message.endsWith("d") +":"+ message.indexOf("d"));

        //  ARRAY
        int[] numbers = new int[5];
        numbers[0] = 4;
        String str = Arrays.toString(numbers);
        System.out.println(str);

        int[] numbers_arr = {5,4,1,9,3,5};
        Arrays.sort(numbers_arr);
        System.out.println(Arrays.toString(numbers_arr));

        //  Multi-Dimensional Array
        int[][] matrix = new int[2][3];
        matrix[0][0] = 1;
        matrix[1][2] = 5;
        System.out.println(Arrays.deepToString(matrix));

        int[][] matrix_arr = {{1,0,0}, {0,0,5}};
        System.out.println(Arrays.deepToString(matrix_arr));

//      Arithmetic Expressions
        double result = (double)10 / (double) 3;
        result++;
        System.out.println(result);

//      Casting ==> Implicit casting: (short -> int), (int -> double) automatically
        double x = 1.1;
        int y = (int)x + 2;
        System.out.println(y);

        String x_str = "5.6";
        double z = Double.parseDouble(x_str) + 6;
        System.out.println(z);

//      Math Class
        int round = Math.round(1.1F);
        int ceil = (int) Math.ceil(1.1F);
        int rand = (int) Math.round(Math.random() * 100);
        System.out.println(
                "\nRound: " + round +
                "\nCeil: " + ceil +
                "\nRandom: " + rand
        );

//        Formating Numbers
        String currency = NumberFormat.getCurrencyInstance().format(12345865.123);
        String percent = NumberFormat.getPercentInstance().format(0.11);
        System.out.println(currency + " - " + percent);

//        Reading Inputs From The User
        Scanner scanner = new Scanner(System.in);
        System.out.print("Your Age = ");
        byte userAge = scanner.nextByte();

        scanner = new Scanner(System.in);
        System.out.print("Your Name = ");
        String userName = scanner.nextLine();

        System.out.println("Your name is " + userName + " and you are " + userAge + " years old.");
    }
}

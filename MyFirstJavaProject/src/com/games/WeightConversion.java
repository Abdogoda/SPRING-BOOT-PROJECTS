package com.games;

import java.util.Scanner;

public class WeightConversion {
    static void main(String[] args) {
//        Weight conversion program
        Scanner scanner = new Scanner(System.in);

        double weight, newWeight;
        int choice;

        System.out.println("Weight Conversion System");
        System.out.println("1. Convert lbs to kgs");
        System.out.println("2. Convert lbs to kgs");
        System.out.print("Choose an option: ");

        choice = scanner.nextInt();

        if(choice == 1){
            System.out.print("Enter the weight in lbs: ");
            weight = scanner.nextDouble();
            newWeight = weight * 0.453592;
            System.out.printf("Your weight in kgs is %.2f" , newWeight);
        } else if (choice == 2) {
            System.out.print("Enter the weight in kgs: ");
            weight = scanner.nextDouble();
            newWeight = weight * 2.20462;
            System.out.printf("Your weight in lbs is %.2f" , newWeight);
        }else {
            System.out.println("Wrong Choice!!");
        }

        scanner.close();
    }
}

package com.abdogoda;

import java.util.Scanner;

public class Threads {

    static void main(String[] args) {
        final int counter = 5;
        Scanner scanner = new Scanner(System.in);
        Thread thread = new Thread(new MyRunnable(counter));

        thread.setDaemon(true);
        thread.start();

        System.out.print("You have " + counter + "s to enter you name: ");
        String name = scanner.nextLine().toUpperCase();
        System.out.println("Hi " + name);
        scanner.close();
    }

    public static class MyRunnable implements Runnable {

        public int counter;

        MyRunnable(int counter) {
            this.counter = counter;
        }

        @Override
        public void run() {
            for (int i = 0; i <= this.counter; i++) {
                try {
                    Thread.sleep(1000);
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }

                if (i == counter) {
                    System.out.println("Time is up!");
                    System.exit(0);
                }
            }
        }
    }
}
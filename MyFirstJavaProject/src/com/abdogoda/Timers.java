package com.abdogoda;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Timer;
import java.util.TimerTask;

public class Timers {
    static void main(String[] args) {
        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            int count = 10;

            @Override
            public void run() {
                LocalTime time = LocalTime.now();
                System.out.println("Time: " + time.format(DateTimeFormatter.ofPattern("h:mm:ss a")));

                System.out.println(count); // Countdown

                if(--count <= 0) {
                    System.out.println("Time is up");
                    timer.cancel();
                }

            }
        };

        timer.scheduleAtFixedRate(task, 0, 1000);
    }
}

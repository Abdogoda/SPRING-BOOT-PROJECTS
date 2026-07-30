package com.games;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.awt.*;
import java.io.File;
import java.time.DateTimeException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.util.zip.DataFormatException;

public class AlarmClock {
    static Scanner scanner = new Scanner(System.in);

    static void main(String[] args) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmTime = null;
        final String musicPath = "src/com/games/001.wav";

        System.out.println("*".repeat(30));
        System.out.println("ALARM SYSTEM");
        System.out.println("*".repeat(30));

        while (alarmTime == null){
            try{
                System.out.print("Enter your alarm time (HH:mm:ss): ");
                String inputTime = scanner.nextLine();

                alarmTime = LocalTime.parse(inputTime, formatter);
                System.out.println("Alarm set for " + alarmTime);
            }catch (DateTimeParseException e){
                System.out.println("Invalid Format, Please use HH:mm:ss");
            }
        }

        Thread alarmThread = new Thread(new Alarm(alarmTime, musicPath));
        alarmThread.start();



    }

    public static class Alarm implements Runnable{

        private final LocalTime alarmTime;
        private final String musicPath;

        Alarm(LocalTime alarmTime, String musicPath){
            this.alarmTime = alarmTime;
            this.musicPath = musicPath;
        }

        @Override
        public void run() {
            while (LocalTime.now().isBefore(alarmTime)){
                try{
                    Thread.sleep(1000);

                    LocalTime now = LocalTime.now();

                    System.out.printf("\r%02d:%02d:%02d" ,now.getHour(), now.getMinute(), now.getSecond());
                }catch (InterruptedException e){
                    System.out.println("Thread was interrupted");
                }
            }

            System.out.println("\nTime is up, Wake up!");
            startAlarm(musicPath);
        }

        public void startAlarm(String musicPath){
            File file = new File(musicPath);

            try(AudioInputStream audio = AudioSystem.getAudioInputStream(file)){
                Clip clip = AudioSystem.getClip();
                clip.open(audio);
                clip.start();

                System.out.print("Please Press *Enter* to stop the alarm: ");
                scanner.nextLine();

                clip.stop();
                scanner.close();
            }catch (Exception e){
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}

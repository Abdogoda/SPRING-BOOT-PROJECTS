package FILE;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.File;
import java.util.Scanner;

public class AudioPlayer {
    static void main(String[] args) {
        String filePath = "src/FILE/001.wav";

        File file = new File(filePath);

        try(
                Scanner scanner = new Scanner(System.in);
                AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file)
        ){
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);

            String response = "";

            System.out.println("🤲 QURAN PLAYER 🤲");
            System.out.println("=".repeat(30));

            while (!response.equals("Q")) {
                System.out.println("P = Play");
                System.out.println("S = Stop");
                System.out.println("R = Reset");
                System.out.println("Q = Quit");
                System.out.print("Enter your choice: ");

                response = scanner.next().toUpperCase().trim();

                switch (response){
                    case "P" -> clip.start();
                    case "S" -> clip.stop();
                    case "R" -> clip.setMicrosecondPosition(0);
                    case "Q" -> clip.close();
                    default -> System.out.println("Invalid Choice, please try again!");
                }
            }

            System.out.println("BYE 👋");
        }catch(Exception e){
            System.out.println("Could not processed with this file because: " + e.getMessage());
        }
    }
}

package FILE;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    static void main(String[] args) {
        //    How to manage files using java

        //    1. File Writer

        String filePath = "C:\\Users\\Goda\\Downloads\\test.txt";
        String textContent = """
                I like pizza
                I also like tako
                """;

        try(FileWriter writer = new FileWriter(filePath)){
            writer.write(textContent);
            writer.append("This is what i like");
            System.out.println("File has been written");

        }catch(IOException e){
            System.out.println("Could not write file because: " + e.getMessage());
        }


        // ============================================================================
        //    2. File Reader
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null){
                System.out.println(line);
            }
        }catch (Exception e){
            System.out.println("Could not read this file because: " + e.getMessage());
        }
    }
}

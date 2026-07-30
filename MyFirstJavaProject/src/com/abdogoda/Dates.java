package com.abdogoda;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Dates {
    static void main(String[] args) {
        LocalTime time = LocalTime.now();
        LocalDate date = LocalDate.now();
        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MM yyyy | HH:mm:ss");

        System.out.println("DATE: " + date);
        System.out.println("TIME: " + time);
        System.out.println("DATE & TIME: " + dateTime);
        System.out.println("FORMATTED DATE & TIME: " + dateTime.format(formatter));


//        Comparison between dates
        LocalDateTime date1 = LocalDateTime.of(2026, 12, 25, 12, 0, 0);

        if(dateTime.isBefore(date1)){
            System.out.println("Available delivery time");
        }else{
            System.out.println("Due date");
        }



    }
}

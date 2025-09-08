package com.pg.sports.reward.javaeight.strem;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class AskedLocalDate {
    public static void main(String[] args) {
        // Current date and time
//        LocalDateTime now = LocalDateTime.now();
//        System.out.println("Original LocalDateTime:           " + now);
//
//        // Format LocalDateTime to String - ISO
//        String isoFormat = now.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
//        System.out.println("Formatted ISO String:             " + isoFormat);
//
//        // Custom format to String
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
//        String formatted = now.format(formatter);
//        System.out.println("Formatted Custom String:          " + formatted);
//   
//        // --- Playing around with string to LocalDateTime ---
//
//        // String 1 - ISO Format
//        String isoString = "2025-08-02T10:15:30";
//        LocalDateTime dt1 = LocalDateTime.parse(isoString, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
//        System.out.println("Parsed from ISO String:           " + dt1);
//
//        // String 2 - Custom format
//        String customString = "02-08-2025 18:30:00";
//        DateTimeFormatter customFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
//        LocalDateTime dt2 = LocalDateTime.parse(customString, customFormatter);
//        System.out.println("Parsed from Custom String:        " + dt2);
//
//        // String 3 - Another format
//        String anotherString = "Aug 02, 2025 07:15 PM";
//        DateTimeFormatter anotherFormatter = DateTimeFormatter.ofPattern("MMM dd, yyyy hh:mm a");
//        LocalDateTime dt3 = LocalDateTime.parse(anotherString, anotherFormatter);
//        System.out.println("Parsed from Another String:       " + dt3);
//
//        // Invalid string parsing (handling error)
//        String invalid = "2025/08/02 14:00";
//        try {
//            DateTimeFormatter invalidFormat = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm");
//            LocalDateTime dt4 = LocalDateTime.parse(invalid, invalidFormat);
//            System.out.println("Parsed from Invalid Style String: " + dt4);
//        } catch (DateTimeParseException e) {
//            System.out.println("Failed to parse: " + invalid + " → " + e.getMessage());
//        }

    LocalDateTime now1 = LocalDateTime.now();
    System.out.println("LocalDateTime::      "+now1);
    String format = now1.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    System.out.println("ISO_LOCAL_DATE_TIME::"+format);
    
    
    
    
    }
}

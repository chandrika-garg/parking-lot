package com.example.test.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtils {

    public static Date formatDate(String date) {
        // Define the input format
        SimpleDateFormat inputFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

        // Define the output format (same as the input format but with the correct time separator)
        SimpleDateFormat outputFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

        try {
            // Parse the input date string into a Date object
            Date parsedDate = inputFormat.parse(date);

            // Format the Date object into the desired output format
            String outputDateString = outputFormat.format(parsedDate);

            // Parse the formatted string back to a Date object
            return outputFormat.parse(outputDateString);
        } catch (ParseException e) {
            e.printStackTrace();
        }

        // Return null if parsing fails
        return null;
    }
}

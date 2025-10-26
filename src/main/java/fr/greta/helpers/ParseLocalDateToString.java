package fr.greta.helpers;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for parsing {@link LocalDateTime} objects into formatted strings.
 * <p>
 * Provides a single static method to convert a LocalDateTime to a string in the format "yyyy-MM-dd HH:mm:ss".
 * </p>
 */
public class ParseLocalDateToString {

    /**
     * Converts a {@link LocalDateTime} object to a formatted string.
     *
     * @param date the LocalDateTime to format
     * @return a string representing the date in "yyyy-MM-dd HH:mm:ss" format
     */
    public static String parse(LocalDateTime date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return date.format(formatter);
    }
}

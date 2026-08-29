package jsp.courier.trackingsystem.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateUtil {

    private DateUtil() {
        // Utility class
    }

    // Current date and time
    public static LocalDateTime getCurrentDateTime() {
        return LocalDateTime.now();
    }

    // Convert LocalDateTime to String
    public static String formatDateTime(LocalDateTime dateTime) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        return dateTime.format(formatter);
    }

    // Convert String to LocalDateTime
    public static LocalDateTime parseDateTime(String dateTime) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        return LocalDateTime.parse(dateTime, formatter);
    }
}
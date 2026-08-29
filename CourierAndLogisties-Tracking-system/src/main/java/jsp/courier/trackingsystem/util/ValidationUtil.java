package jsp.courier.trackingsystem.util;


public final class ValidationUtil {

    private ValidationUtil() {
        // Utility class
    }

    // Check String is null or empty
    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    // Check String is not null or empty
    public static boolean isNotEmpty(String value) {
        return !isEmpty(value);
    }

    // Validate phone number - exactly 10 digits
    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("\\d{10}");
    }

    // Validate email
    public static boolean isValidEmail(String email) {
        return email != null
                && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    // Validate positive number
    public static boolean isPositive(Double value) {
        return value != null && value > 0;
    }

    // Validate positive integer
    public static boolean isPositive(Integer value) {
        return value != null && value > 0;
    }

    // Validate ID
    public static boolean isValidId(Long id) {
        return id != null && id > 0;
    }
}
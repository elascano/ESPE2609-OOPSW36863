package utils;

/**
 *
 * @author Nestor Olivo , @ESPE, 404Founders
 */
public final class Validation {

    public Validation() {
    }

    public static int parseRequiredInt(String raw, String fieldLabel) {
        String value = requireNonBlank(raw, fieldLabel);
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(fieldLabel + " must be a valid integer.", ex);
        }
    }

    public static float parseRequiredFloat(String raw, String fieldLabel) {
        String value = requireNonBlank(raw, fieldLabel);
        try {
            return Float.parseFloat(value);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(fieldLabel + " must be a valid number.", ex);
        }
    }

    public static String requireNonBlank(String raw, String fieldLabel) {
        if (raw == null || raw.isBlank()) {
            throw new IllegalArgumentException(fieldLabel + " is required.");
        }
        return raw.trim();
    }
}
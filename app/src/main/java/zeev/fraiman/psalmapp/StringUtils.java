package zeev.fraiman.psalmapp;

// מחלקת עזר לטיפול במחרוזות. כרגע מכילה רק פונקציה להסרת ניקוד.

import java.util.regex.Pattern;

public class StringUtils {

    // This pattern matches all Hebrew diacritical marks (nikkud and others).
    private static final Pattern NIKUD_PATTERN = Pattern.compile("[\\u0591-\\u05C7]");

    /**
     * Removes all Hebrew vowel and cantillation marks from a string.
     * @param text The input string.
     * @return The string without any diacritical marks.
     */
    public static String stripNikud(String text) {
        if (text == null) {
            return null;
        }
        return NIKUD_PATTERN.matcher(text).replaceAll("");
    }
}
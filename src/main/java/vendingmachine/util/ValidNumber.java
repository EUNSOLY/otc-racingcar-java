package vendingmachine.util;

public final class ValidNumber {
    public static boolean isValidNumber(String string) {
        return string.matches("^[0-9]+$");
    }

}

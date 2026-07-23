package vendingmachine.util;

public class ErrorMessage {
    public static IllegalArgumentException of(String message) {
        return new IllegalArgumentException("[ERROR]" + message);
    }
}

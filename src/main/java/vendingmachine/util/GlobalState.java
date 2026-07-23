package vendingmachine.util;

public class GlobalState {
    public static boolean orderFlag = true;

    public static void changeOrderFlag() {
        orderFlag = !orderFlag;
    }
}

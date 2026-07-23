package vendingmachine.view;

import vendingmachine.enums.Coin;

import java.util.Map;

public class OutputView {

    public static void coinInventoryResultPrint(Map<Coin, Integer> coinInteger, String fixText, boolean ln) {
        if (!ln) {
            System.out.println(" ");
        }
        System.out.println(fixText);
        coinInteger.forEach((key, value) ->
                System.out.println(key.getAmount() + key.getUnit() + " - " + value + "개"));
        System.out.println(" ");
    }

    public static void insertMoneyResultPrint(
            int insertMoney,
            boolean end,
            Map<Coin, Integer> coinInteger
    ) {
        System.out.println(" ");
        System.out.println("투입 금액: " + insertMoney + "원");
        if (end) {
            coinInventoryResultPrint(coinInteger, "잔돈", end);
        }
    }

}

package vendingmachine.view;

import vendingmachine.enums.Coin;

import java.util.Map;

public class OutputView {
    public static void coinInventoryResultPrint(Map<Coin, Integer> coinInteger) {
        coinInteger.forEach((key, value) ->
                System.out.println(key.getAmount() + key.getUnit() + " - " + value + "개"));
    }

    public static void insertMoneyResultPrint(
            String insertMoney,
            boolean end,
            Map<Coin, Integer> coinInteger
    ) {
        System.out.println("투입 금액: " + insertMoney + "원");
        if (end) {
            System.out.println("잔돈");
            coinInventoryResultPrint(coinInteger);
        }
    }

}

package vendingmachine.model;

import lombok.Getter;
import vendingmachine.enums.Coin;
import vendingmachine.util.ErrorMessage;
import vendingmachine.util.Random;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;


public class CoinManager {
    @Getter
    private final int totalAmount;
    private final List<Integer> coinAmounts = Arrays.stream(Coin.values()).map(Coin::getAmount).toList();
    @Getter
    private Map<Coin, Integer> coinInventory = new EnumMap<>(Coin.class);


    public CoinManager(String totalAmount) {
        if (!this.isValidNumber(totalAmount)) {
            throw ErrorMessage.of("자판기 보유 금액은 숫자를 입력해주세요");
        }
        this.totalAmount = Integer.parseInt(totalAmount);
        this.createRandomCoin();
    }

    // 동전 생성
    private void createRandomCoin() {
        int tempTotalAmount = this.totalAmount;

        while (tempTotalAmount > 0) {
            int coin = Random.randomCoin(coinAmounts);
            if (coin > tempTotalAmount) {
                continue;
            }
            coinInventory.put(Coin.from(coin), coinInventory.getOrDefault(Coin.from(coin), 0) + 1);
            tempTotalAmount -= coin;
        }
    }


    // 숫자만 들어올 수 있도록 검증
    private boolean isValidNumber(String totalAmount) {
        return totalAmount.matches("^[0-9]+$");
    }
}

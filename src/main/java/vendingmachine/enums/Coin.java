package vendingmachine.enums;


import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Getter
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public enum Coin {
    COIN_500(500, "원"),
    COIN_100(100, "원"),
    COIN_50(50, "원"),
    COIN_10(10, "원");

    int amount;
    String unit;

    public static Coin from(int amount) {
        for (Coin coin : values()) {
            if (coin.getAmount() == amount) {
                return coin;
            }
        }
        throw new IllegalArgumentException("존재하지 않는 코인 금액입니다: " + amount);
    }
}


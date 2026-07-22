package lotto.enums;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public enum Rank {
    FIRST(6, false, 2000000000, "6개 일치"),
    SECOND(5, true, 30000000, "5개 일치, 보너스 볼 일치"),
    THIRD(5, false, 1500000, "5개 일치"),
    FOURTH(4, false, 50000, "4개 일치"),
    FIFTH(3, false, 5000, "3개 일치"),
    NONE(0, false, 0, "");


    int winningNumberCount;
    boolean hasBonus;
    int amount;
    String description;

    // 개수랑 보너스여부를 받아서 → 해당 Rank를 돌려주는 메서드
    public static Rank of(long matchCount, boolean hasBonus) {
        return Arrays.stream(Rank.values())
                .filter(rank -> rank.getWinningNumberCount() == matchCount)
                .filter(rank -> rank.getWinningNumberCount() != 5 || rank.isHasBonus() == hasBonus)
                .findFirst()
                .orElse(Rank.NONE);

    }

}

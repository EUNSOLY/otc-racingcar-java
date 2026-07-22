package lotto.model;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class LottoMachine {
    private final static int LOTTO_AMOUNT = 1000;
    @Getter
    List<Lotto> lottoGroup = new ArrayList<>();

    public LottoMachine(String amount) {
        if (!this.verificationOfAmount(amount)) {
            throw new RuntimeException("로또 금액 1장당 " + LOTTO_AMOUNT + "원 입니다. 금액을 맞춰서 다시 구매해주세요");
        }
        buyLottos(amount);
    }


//    private void buyLottos(String amount) {
//        int count = Integer.parseInt(amount) / LOTTO_AMOUNT;
//        for (int i = 0; i < count; i++) {
//            this.lottoGroup.add(new Lotto());
//        }
//    }

    private void buyLottos(String amount) {
        int count = Integer.parseInt(amount) / LOTTO_AMOUNT;

        // === 테스트용 고정 번호 ===
        List<List<Integer>> testNumbers = List.of(
                // 1개 일치 (1장)
                List.of(1, 2, 3, 5, 6, 8),

                // 2개 일치 (1장)
                List.of(1, 2, 3, 4, 5, 6),

                // 3개 일치 (2장)
                List.of(1, 2, 3, 4, 5, 7),
                List.of(1, 2, 3, 4, 6, 11),

                // 4개 일치 (3장)
                List.of(1, 2, 3, 4, 7, 11),
                List.of(1, 2, 4, 5, 7, 34),
                List.of(1, 3, 4, 6, 11, 45),

                // 5개 일치 (2장)
                List.of(1, 2, 4, 7, 11, 34),
                List.of(1, 3, 4, 7, 11, 45),

                // 6개 일치 (2장)
                List.of(1, 4, 7, 11, 34, 45),
                List.of(1, 4, 7, 11, 34, 45)
        );

        for (int i = 0; i < count; i++) {
            this.lottoGroup.add(new Lotto(testNumbers.get(i % testNumbers.size())));
        }
    }

    private boolean verificationOfAmount(String amount) {
        try {
            int intAmount = Integer.parseInt(amount);
            return intAmount % LOTTO_AMOUNT == 0;
        } catch (NumberFormatException e) {
            throw new NumberFormatException("숫자만 입력 가능합니다.");
        }
    }
}

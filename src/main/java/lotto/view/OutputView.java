package lotto.view;

import lotto.dto.ResponseDto;
import lotto.enums.Rank;
import lotto.model.Lotto;

import java.text.DecimalFormat;
import java.util.List;

public class OutputView {
    public static void purchaseInfo(List<Lotto> lottos) {
        System.out.println(" ");
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getLotto());
        }

        System.out.println(" ");
    }

    public static void resultPrint(ResponseDto result) {
        DecimalFormat decimalFormat = new DecimalFormat("###,###");
        System.out.println(" ");
        System.out.println("당첨 통계");
        System.out.println("---");


        result.getLottoResult().entrySet().stream().forEach(rankIntegerEntry -> {
            Rank rank = rankIntegerEntry.getKey();
            int count = rankIntegerEntry.getValue();

            if (rank.getWinningNumberCount() >= 3) {
                System.out.printf("%s (%s원) - %s개%n", rank.getDescription(), decimalFormat.format(rank.getAmount()), decimalFormat.format(rank.getAmount()), count);
            }
        });

        System.out.printf("총 수익률은 %s%%입니다.%n", result.getRateReturnValue());

    }
}

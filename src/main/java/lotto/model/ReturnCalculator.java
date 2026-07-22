package lotto.model;

import lotto.dto.ResponseDto;
import lotto.enums.Rank;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class ReturnCalculator {
    private static Map<Rank, Integer> calculator(LottoMachine lotto, WinningResult winningResult) {
//        Map<Rank, Integer> result = new HashMap<>();
//        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        Map<Rank, Integer> result = new TreeMap<>();
        List<Integer> winningLotto = winningResult.getWinningLotto();
        int bonusNum = winningResult.getBonusNumber();

        for (Lotto newLotto : lotto.getLottoGroup()) {
            System.out.println(newLotto.getLotto());
            long winningNumberCount = newLotto.getLotto().stream()
                    .filter(winningLotto::contains)
                    .count();

            boolean hasBonus = newLotto.getLotto().contains(bonusNum);
            Rank rank = Rank.of(winningNumberCount, hasBonus);

            result.put(rank, result.getOrDefault(rank, 0) + 1);

        }

        return result;
    }

    private static Double rateReturn(LottoMachine lotto, Map<Rank, Integer> result) {
        int resultLottoAmount = lotto.getLottoGroup().size() * 1000; // 총 구매금액
        long winningTotalAmount = result.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getAmount() * entry.getValue())
                .sum();

        return (double) winningTotalAmount / resultLottoAmount;
    }

    public static ResponseDto getOutputDto(LottoMachine lotto, WinningResult winningResult) {
        Map<Rank, Integer> result = calculator(lotto, winningResult);
        Double rateReturnValue = rateReturn(lotto, result);
        return new ResponseDto(result, rateReturnValue);
    }

}

package lotto.model;

import lombok.Getter;
import lotto.dto.WinningNumbersDto;

import java.util.Arrays;
import java.util.List;

public class WinningResult {
    private final static int MIN = 1;
    private final static int MAX = 45;
    @Getter
    private final List<Integer> winningLotto;
    @Getter
    private final int bonusNumber;

    public WinningResult(WinningNumbersDto winningNumbersDto) {
        this.winningLotto = this.validateWinningNumberRange(winningNumbersDto.getWinningLotto());
        this.bonusNumber = this.validateBonusNumber(winningNumbersDto.getBonusNumber());
    }


    // 보너스 번호 범위 검증
    private Integer validateBonusNumber(String bonusNumber) {
        int newBonusNumber = this.validateOfNumber(bonusNumber);
        if (!(newBonusNumber >= MIN && newBonusNumber <= MAX)) {
            throw new IllegalArgumentException("보너스 번호가 유효한 값이 아닙니다." + newBonusNumber);
        }
        return newBonusNumber;
    }

    // 당첨번호가범위안에 있는 값이 맞는지 검증
    private List<Integer> validateWinningNumberRange(String winningNumber) {
        List<Integer> newWinningNumber = Arrays.stream(
                        winningNumber.trim().replace(" ", "").split(","))
                .map(this::validateOfNumber).toList();

        boolean verification = newWinningNumber.stream()
                .allMatch(value -> value >= MIN && value <= MAX);

        if (!verification) {
            throw new RuntimeException("당첨번호에 유효하지 않는 값이 포함됬습니다. 다시 확인해주세요" + winningNumber);
        }

        return newWinningNumber;
    }

    // 숫자인지 아닌지 검증 후 숫자면 숫자 반환
    private Integer validateOfNumber(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력 가능합니다.");
        }
    }
}

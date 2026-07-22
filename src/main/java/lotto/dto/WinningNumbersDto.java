package lotto.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class WinningNumbersDto {
    private final String winningLotto;
    private final String bonusNumber;
}

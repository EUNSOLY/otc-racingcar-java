package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.dto.WinningNumbersDto;

public class InputView {
    public static String purchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        return Console.readLine();
    }

    public static WinningNumbersDto readWinningNumbersDto() {
        String winningNumbers = readWinningNumbers();
        String readBonusNumber = readBonusNumber();
        return new WinningNumbersDto(winningNumbers, readBonusNumber);
    }

    private static String readWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요. (쉼표 기준으로 구분)");
        return Console.readLine();
    }

    private static String readBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        return Console.readLine();
    }


}

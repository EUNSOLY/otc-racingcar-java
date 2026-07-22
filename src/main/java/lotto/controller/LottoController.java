package lotto.controller;

import lotto.dto.ResponseDto;
import lotto.dto.WinningNumbersDto;
import lotto.model.LottoMachine;
import lotto.model.ReturnCalculator;
import lotto.model.WinningResult;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    public static void run() {
        // 1. "inputView한테 야 사용자한테 구입금액 받아서 가져와"
        String lottoPurchaseAmountAseAmount = InputView.purchaseAmount();

        // 2. "로또객체야 s를 통해서 검증하고 로또 구매해 (생성해)"
        LottoMachine lotto = new LottoMachine(lottoPurchaseAmountAseAmount);

        // 3. 중간에 구매한 로또 번호들을 한번 보여줘
        OutputView.purchaseInfo(lotto.getLottoGroup());

        // 4. "inputView야 당첨번호, 보너스 받아와서 내놔"
        WinningNumbersDto winningNumbersDto = InputView.readWinningNumbersDto();

        // 5. "당첨번호 객체야 dto 받아서 이상없는지 검증해서 검증결과 내놔"
        WinningResult winningResult = new WinningResult(winningNumbersDto);

        // 5. "수익률 계산기야 너 계산좀 해서 결과값 가져와"
        ResponseDto result = ReturnCalculator.getOutputDto(lotto, winningResult);

        // 6. "outputView야 결과 읽어서 화면에 보여줘봐"
        OutputView.resultPrint(result);

    }

}

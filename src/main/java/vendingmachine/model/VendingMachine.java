package vendingmachine.model;

import vendingmachine.enums.Coin;
import vendingmachine.util.ErrorMessage;
import vendingmachine.util.ValidNumber;
import vendingmachine.view.InputView;
import vendingmachine.view.OutputView;

import java.util.Map;
import java.util.stream.Collectors;

public class VendingMachine {
    private final CoinManager coinManager; // 보유 동전
    private final ProductManager productManager; // 보유 상품


    public VendingMachine(
            CoinManager coinManager,
            ProductManager productManager
    ) {
        this.coinManager = coinManager;
        this.productManager = productManager;
    }


    public void run(String readInsertedAmount) {
        System.out.println(" ");
        if (!ValidNumber.isValidNumber(readInsertedAmount)) {
            throw ErrorMessage.of("자판기 투입금은 숫자를 입력해주세요");
        }

        int amount = Integer.parseInt(readInsertedAmount);
        boolean stopFlag = true;

        while ((amount > 0) && stopFlag) {
            String newProductName = InputView.productUserInputPrint();
            // 자판기 내 잔돈
            int totalCoin = coinManager.getCoinInventory().entrySet().stream().mapToInt(entry -> {
                Coin key = entry.getKey();
                int value = entry.getValue();
                return key.getAmount() * value;
            }).sum();

            // 입력한 상품의 가격
            int productPrice = productManager.getProducts().stream()
                    .filter(product -> product.getName().equals(newProductName))
                    .mapToInt(Product::getAmount)
                    .sum();

            // 여기서 이제 예외를 봐야함 동전 남은갯수 확인해서 가능한만큼만 주라고 했으니까
            if ((amount - productPrice) < productPrice || (amount - productPrice) < totalCoin) {
                stopFlag = false;
                Map<Coin, Integer> newCoinMap = coinManager.getCoinInventory().entrySet().stream()
                        .filter(entry -> entry.getValue() != 0)
                        .collect(Collectors.toMap(
                                Map.Entry::getKey,
                                Map.Entry::getValue
                        ));
                OutputView.insertMoneyResultPrint(amount, true, newCoinMap);

                continue;
            }

            amount -= productPrice;
            OutputView.insertMoneyResultPrint(amount, false, null);
        }


    }


}

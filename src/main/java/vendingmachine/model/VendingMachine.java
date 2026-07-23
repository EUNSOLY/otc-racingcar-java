package vendingmachine.model;

import vendingmachine.enums.Coin;
import vendingmachine.util.ErrorMessage;
import vendingmachine.util.ValidNumber;
import vendingmachine.view.InputView;
import vendingmachine.view.OutputView;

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
        if (!ValidNumber.isValidNumber(readInsertedAmount)) {
            throw ErrorMessage.of("자판기 투입금은 숫자를 입력해주세요");
        }

        int amount = Integer.parseInt(readInsertedAmount);
        boolean stopFlag = true;

        while ((amount > 0) || stopFlag) {
            String newProduct = InputView.productUserInputPrint();
            // 자판기 내 잔돈
            int totalCoin = coinManager.getCoinInventory().entrySet().stream().mapToInt(entry -> {
                Coin key = entry.getKey();
                int value = entry.getValue();
                return key.getAmount() * value;
            }).sum();

            // 입력한 상품의 가격
            int productPrice = productManager.getProducts().stream()
                    .filter(product -> product.getName().equals(newProduct))
                    .mapToInt(Product::getAmount)
                    .sum();

            // 여기서 이제 예외를 봐야함 동전 남은갯수 확인해서 가능한만큼만 주라고 했으니까
            if (amount < productPrice) {

                stopFlag = false;
                System.out.println("여기");
                continue;
            }

            amount -= productPrice;
            totalCoin -= productPrice;
            OutputView.insertMoneyResultPrint(amount, amount == 0, null);
        }


    }


}

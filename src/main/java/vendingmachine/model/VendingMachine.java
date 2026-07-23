package vendingmachine.model;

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


    public void run() {
        int amount = coinManager.getTotalAmount();

        while (amount > 0) {
            String newProduct = InputView.productUserInputPrint();
            int productPrice = productManager.getProducts().stream()
                    .filter(product -> product.getName().equals(newProduct))
                    .mapToInt(Product::getAmount)
                    .sum();

            // 여기서 이제 예외를 봐야함 동전 남은갯수 확인해서 가능한만큼만 주라고 했으니까

            amount -= productPrice;
            OutputView.insertMoneyResultPrint(amount, amount == 0, coinManager.getCoinInventory());
        }


    }


}

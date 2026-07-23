package vendingmachine.controller;

import vendingmachine.model.CoinManager;
import vendingmachine.model.ProductManager;
import vendingmachine.model.VendingMachine;
import vendingmachine.view.InputView;
import vendingmachine.view.OutputView;

public class VendingMachineController {
    public void vendingMachineRunning() {
        String totalAmount = InputView.coinInventoryInputPrint();
        CoinManager coinManager = new CoinManager(totalAmount);
        OutputView.coinInventoryResultPrint(coinManager.getCoinInventory(), "자판기가 보유한 동전", false);

        String products = InputView.productInputPrint();
        ProductManager productManager = new ProductManager(products);


        VendingMachine vendingMachine = new VendingMachine(coinManager, productManager);

        String readInsertedAmount = InputView.readInsertedAmount();

        vendingMachine.run(readInsertedAmount);
    }
}

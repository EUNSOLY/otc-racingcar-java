package vendingmachine.model;


import lombok.Getter;
import vendingmachine.util.ErrorMessage;

@Getter
public class Product {
    private final String name;
    private final int amount;
    private final int count;

    // Getter Lombok 생략

    public Product(
            String name,
            String amount,
            String count
    ) {
        if (!this.isValidValue(amount, count)) {
            throw ErrorMessage.of("가격과 수량은 숫자로만 입력이 가능합니다.");
        }
        this.name = name;
        this.amount = Integer.parseInt(amount);
        this.count = Integer.parseInt(count);
    }

    public boolean isValidValue(String productAmount, String productCount) {
        return this.isValidNumber(productAmount) && this.isValidNumber(productCount);
    }

    private boolean isValidNumber(String productValue) {
        return productValue.matches("^[0-9]+$");
    }

    @Override
    public String toString() {
        return String.format("Product (" +
                        "name=%s, amount=%s, count=%s",
                this.name, this.amount, this.count +
                        " )"
        );
    }
}

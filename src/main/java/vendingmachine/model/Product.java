package vendingmachine.model;


import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class Product {
    private final String name;
    private final int amount;
    private final int count;

    // Getter, 필수생성자 Lombok 생략

    @Override
    public String toString() {
        return String.format("Product (" +
                        "name=%s, amount=%s, count=%s",
                this.name, this.amount, this.count +
                        " )"
        );
    }
}

package vendingmachine.model;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class ProductManager {
    @Getter
    private final List<Product> products = new ArrayList<>();

    public ProductManager(String products) {
        this.extractTokens(products);
    }

    private void extractTokens(String productString) {
        String[] firstString = productString.split(";");
        for (String s : firstString) {
            String content = s.replaceAll("[\\[\\]]", "");
            String[] parts = content.split(",");
            String productName = parts[0], productAmount = parts[1], productCount = parts[2];

            Product product = new Product(productName, productAmount, productCount);
            products.add(product);
        }
    }
}

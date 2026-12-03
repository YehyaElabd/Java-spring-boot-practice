package org.example;

import java.math.BigDecimal;

public class PartB {
    void main() {
        String quantityText = "3";
        String priceText = "19.99";

        // 1. convert quantityText with Integer.parseInt
        int quantity = Integer.parseInt(quantityText);
        // 2. convert priceText with new BigDecimal
        BigDecimal  price = new BigDecimal(priceText);
        // 3. multiply (hint: BigDecimal.valueOf(quantity))
        BigDecimal  totalPrice = price.multiply(BigDecimal.valueOf(quantity));
        // 4. print the total
        System.out.println("totalPrice: " + totalPrice);

        double p = Double.parseDouble("0.1");
        System.out.println(p * 3); // 0.30000000000000004, not 0.3

        try {
            int bad = Integer.parseInt("abc");
            System.out.println(bad);
        } catch (NumberFormatException e) {
            System.out.println("Quantity must be a number");
        }
    }
}
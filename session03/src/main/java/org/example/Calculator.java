package org.example;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Calculator {
    public BigDecimal add(BigDecimal a, BigDecimal b) {
        return a.add(b);
    }
    public BigDecimal subtract(BigDecimal a, BigDecimal b) {
        return a.subtract(b);
    }
    public BigDecimal multiply(BigDecimal a, BigDecimal b) {
        return a.multiply(b);
    }
    public BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {                      // is b zero?
            throw new IllegalArgumentException("Cannot divide by zero"); // stop here
        }
        return a.divide(b, 2, RoundingMode.HALF_UP);
    }

}

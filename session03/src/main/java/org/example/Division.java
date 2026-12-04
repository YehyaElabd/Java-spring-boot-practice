package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;


public class Division implements Operation {
    @Override
    public BigDecimal apply(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {                      // is b zero?
            throw new IllegalArgumentException("Cannot divide by zero"); // stop here
        }
        return a.divide(b,2,RoundingMode.HALF_UP);
    }
}

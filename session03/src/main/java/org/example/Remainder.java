package org.example;

import java.math.BigDecimal;

public class Remainder implements Operation {
    @Override
    public BigDecimal apply(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {                      // is b zero?
            throw new IllegalArgumentException("Cannot divide by zero"); // stop here
        }
        return a.remainder(b);
    }
}

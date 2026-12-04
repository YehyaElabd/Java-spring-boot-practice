package org.example;

import java.math.BigDecimal;
public class Subtraction implements Operation {
    @Override
    public BigDecimal apply(BigDecimal a, BigDecimal b) {
        return a.subtract(b);
    }
}

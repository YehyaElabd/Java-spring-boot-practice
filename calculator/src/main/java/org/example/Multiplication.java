package org.example;

import java.math.BigDecimal;
public class Multiplication implements Operation {
    @Override
    public BigDecimal apply(BigDecimal a, BigDecimal b) {
        return a.multiply(b);
    }
}

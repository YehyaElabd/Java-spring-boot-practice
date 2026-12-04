package org.example;

import java.math.BigDecimal;

public class Addition implements Operation {
    @Override
    public BigDecimal apply(BigDecimal a, BigDecimal b) {
        return a.add(b);
    }
}
package org.example;

import java.math.BigDecimal;

public abstract class NonZeroOperation implements Operation {

    @Override
    public final BigDecimal apply(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return compute(a, b);
    }
    protected abstract BigDecimal compute(BigDecimal a, BigDecimal b);
}

package org.example;

import java.math.BigDecimal;

public class Remainder extends NonZeroOperation {
    @Override
    protected BigDecimal compute(BigDecimal a, BigDecimal b) {
        return a.remainder(b);
    }
}

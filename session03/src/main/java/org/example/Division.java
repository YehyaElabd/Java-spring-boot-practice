package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;


public class Division extends NonZeroOperation  {
    @Override
    protected BigDecimal compute(BigDecimal a, BigDecimal b) {

        return a.divide(b,2,RoundingMode.HALF_UP);
    }
}

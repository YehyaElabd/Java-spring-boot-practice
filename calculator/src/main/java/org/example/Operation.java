package org.example;

import java.math.BigDecimal;

// Abstraction: this says WHAT an operation does (apply), not HOW it does it.
public interface Operation {
    BigDecimal apply(BigDecimal a, BigDecimal b);
}
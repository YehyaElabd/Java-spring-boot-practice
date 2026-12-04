package org.example;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;


public class Calculator {

    // Composition: Calculator HAS operations and passes the work to them.
    // Encapsulation: the map is private, so outside code can't reach it directly.
    private final Map<String, Operation> operations = Map.of(
            "+", new Addition(),
            "-", new Subtraction(),
            "*", new Multiplication(),
            "/", new Division(),
            "%", new Remainder()
    );

    public BigDecimal calculate(String symbol, BigDecimal a, BigDecimal b) {
        Operation operation = operations.get(symbol);
        if (operation == null) {
            throw new IllegalArgumentException("Unknown symbol: " + symbol);
        }
        // Polymorphism: this one line runs different code, depending on the object.
        return operation.apply(a, b);
    }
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

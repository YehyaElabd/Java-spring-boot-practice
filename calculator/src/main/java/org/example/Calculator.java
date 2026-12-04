package org.example;

import java.math.BigDecimal;
import java.util.Map;


public class Calculator {

    // Composition: Calculator HAS operations and passes the work to them.
    // Encapsulation: the map is private, so outside code can't reach it directly.
    private final Map<Operator, Operation> operations = Map.of(
            Operator.ADD, new Addition(),
            Operator.SUBTRACT, new Subtraction(),
            Operator.MULTIPLY, new Multiplication(),
            Operator.DIVIDE, new Division(),
            Operator.REMAINDER, new Remainder()
    );

    public BigDecimal calculate(Operator operator, BigDecimal a, BigDecimal b) {
        Operation operation = operations.get(operator);
        // Polymorphism: this one line runs different code, depending on the object.
        return operation.apply(a, b);
    }


}

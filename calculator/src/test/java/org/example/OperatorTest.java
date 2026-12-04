package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class OperatorTest {

    @Test
    void plusSign() {
    assertEquals(Operator.ADD, Operator.fromSymbol("+"));
    }

    @Test
    void minusSign() {
        assertEquals(Operator.SUBTRACT, Operator.fromSymbol("-"));
    }

    @Test
    void powerSign() {
        assertThrows(IllegalArgumentException.class,
                () -> Operator.fromSymbol("^"));
    }
}

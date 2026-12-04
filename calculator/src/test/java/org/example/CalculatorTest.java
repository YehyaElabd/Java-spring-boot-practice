package org.example;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void addsTwoNumbers(){
        BigDecimal result = calculator.calculate(Operator.ADD, new BigDecimal("2"),new BigDecimal("3"));
        assertEquals(new BigDecimal("5"),result) ;
    }
    @Test
    void subtractsTwoNumbers(){
        BigDecimal result = calculator.calculate(Operator.SUBTRACT,new BigDecimal("5"),new BigDecimal("4"));
        assertEquals(new BigDecimal("1"),result) ;
    }

    @Test
    void dividesWithTwoDecimals(){
        BigDecimal result = calculator.calculate(Operator.DIVIDE,new BigDecimal("10"),new BigDecimal("4"));
        assertEquals(new BigDecimal("2.50"),result) ;
    }

    @Test
    void refusesDivisionByZero(){
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(Operator.DIVIDE,BigDecimal.TEN, BigDecimal.ZERO));
    }

    @Test
    void multiplyTwoNumbers(){
        BigDecimal result = calculator.calculate(Operator.MULTIPLY,new BigDecimal("2"),new BigDecimal("3"));
        assertEquals(new BigDecimal("6"),result) ;
    }
    @Test
    void roundsOneThirdToTwoDecimals() {
        BigDecimal result = calculator.calculate(Operator.DIVIDE,new BigDecimal("1"), new BigDecimal("3"));
        assertEquals(new BigDecimal("0.33"), result);
    }
    @Test
    void calculatesRemainder() {
        BigDecimal result = calculator.calculate(Operator.REMAINDER, new BigDecimal("7"), new BigDecimal("3"));
        assertEquals(new BigDecimal("1"), result);
    }
    @Test
    void refusesRemainderByZero() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(Operator.REMAINDER, BigDecimal.TEN, BigDecimal.ZERO));
    }
}

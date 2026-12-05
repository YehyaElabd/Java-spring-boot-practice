package org.example;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculationTest {
    // Helper Method
    private Calculation twoPlusThree(){
        return new Calculation(
                new BigDecimal("2"), Operator.ADD, new BigDecimal("3"),
                new BigDecimal("5")
        );
    }
    @Test
    void describesItself() {
        Calculation  calculation = new Calculation(
                new BigDecimal("2"), Operator.ADD, new BigDecimal("3"),
                new BigDecimal("5"));
        assertEquals("2 + 3 = 5", calculation.describe());

    }

    @Test
    void sameValuesAreEqual() {
        Calculation  first =  twoPlusThree();
        Calculation  second =  twoPlusThree();
        assertEquals(first, second);

    }


}

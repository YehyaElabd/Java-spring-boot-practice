package org.example;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HistoryTest {
    @Test
    void outsideListCannotChangeHistory() {
        List<Calculation> list = new ArrayList<>();
        History history = new History(list);

        list.add(new Calculation(BigDecimal.ONE, Operator.ADD, BigDecimal.ONE, new BigDecimal("2")));

        assertEquals(0, history.calculations().size());
    }

    @Test
    void addGivesNewHistory() {
        History empty = new History(List.of());
        Calculation calculation = new Calculation(BigDecimal.ONE, Operator.ADD, BigDecimal.ONE, new BigDecimal("2"));

        History one = empty.add(calculation);

        assertEquals(0, empty.calculations().size());   // the old one did not change
        assertEquals(1, one.calculations().size());     // the new one has the item
        
    }
}


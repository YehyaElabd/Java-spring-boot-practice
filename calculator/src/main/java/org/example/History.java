package org.example;

import java.util.ArrayList;
import java.util.List;

public record History (List<Calculation> calculations){
    public History{
        calculations = List.copyOf(calculations);
    }

    public History add(Calculation calculation){
        List<Calculation> newCalculations = new ArrayList<>(calculations);
        newCalculations.add(calculation);
        return new History(newCalculations);
    }

}

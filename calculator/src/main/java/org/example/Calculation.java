package org.example;

import  java.math.BigDecimal;

public record Calculation (BigDecimal a, Operator operator, BigDecimal b, BigDecimal result){

    public String describe(){
        return a + " " + operator.getSymbol() + " " + b + " = " + result ;
    }

}

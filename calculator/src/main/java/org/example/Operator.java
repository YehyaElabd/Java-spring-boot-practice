package org.example;

public enum Operator {
    // 1. the fixed values
    ADD("+"),
    SUBTRACT("-"),
    MULTIPLY("*"),
    DIVIDE("/"),
    REMAINDER("%");

    // 2. field: each value keeps its own symbol
    private final String symbol;

    // 3. constructor
    Operator(String symbol) { // runs once for each value above
        this.symbol = symbol;
    }

    // 4. getter: asks ONE value for its symbol
    public String getSymbol() {
        return symbol;
    }

    // 5. search: symbol in, Operator out
    public static Operator fromSymbol(String symbol) {

        for (Operator operator : values()) {
            if (operator.symbol.equals(symbol)) {
                return operator;
            }
        }
        throw new IllegalArgumentException("Unknown symbol: " + symbol);
    }
}

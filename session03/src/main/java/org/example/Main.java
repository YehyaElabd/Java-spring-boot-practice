package org.example;

import java.math.BigDecimal;

public class Main {
    void main() {

        Calculator calculator = new Calculator();

        while (true) {
            String first = IO.readln("First Number (q) to quit): ");
            if (first.equals("q")) {
                break;
            }
            String operator = IO.readln("Operator ( + - * /):");
            String second = IO.readln("Second Number: ");
            try {
                BigDecimal a = new BigDecimal(first.trim());
                BigDecimal b = new BigDecimal(second.trim());

                switch (operator) {
                    case "+" -> IO.println(calculator.add(a, b));
                    case "-" -> IO.println(calculator.subtract(a, b));
                    case "*" -> IO.println(calculator.multiply(a, b));
                    case "/" -> IO.println(calculator.divide(a, b));
                    default -> IO.println("Unknown operator");
                }
            } catch (NumberFormatException e) {
                IO.println("Please enter a valid number");
            } catch (IllegalArgumentException e) {  // divide by zero
                IO.println(e.getMessage());
            }
        }
    }
}

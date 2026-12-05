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
            String operator = IO.readln("Operator ( + - * / %):");
            String second = IO.readln("Second Number: ");
            try {
                BigDecimal a = new BigDecimal(first.trim());
                BigDecimal b = new BigDecimal(second.trim());
                Operator chosen = Operator.fromSymbol(operator.trim());

                BigDecimal result =   calculator.calculate(chosen, a, b);
                Calculation calculation  = new Calculation(a ,chosen ,b, result);
                IO.println("Result: " + calculation.describe());


            } catch (NumberFormatException e) {
                IO.println("Please enter a valid number");
            } catch (IllegalArgumentException e) {  // divide by zero or unknown symbol
                IO.println(e.getMessage());
            }
        }
    }
}

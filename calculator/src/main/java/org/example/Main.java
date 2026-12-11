package org.example;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    void main() {

        Calculator calculator = new Calculator();
        // Created once, before the loop, so it keeps every calculation.
        // Not final: we point it at a new History after each calculation.
        History history = new History(List.of());

        while (true) {
            String first = IO.readln("First Number (q to quit, h for history): ").trim();
            if (first.equals("q")) {
                break;
            }
            if (first.equals("h")) {
                printHistory(history);
                continue; // skip the rest and go back to the start of the loop
            }
            String operator = IO.readln("Operator ( + - * / %):");
            String second = IO.readln("Second Number: ");
            try {
                BigDecimal a = new BigDecimal(first);
                BigDecimal b = new BigDecimal(second.trim());
                Operator chosen = Operator.fromSymbol(operator.trim());

                BigDecimal result = calculator.calculate(chosen, a, b);
                Calculation calculation = new Calculation(a, chosen, b, result);
                // History is immutable: add() returns a NEW History, so keep it.
                history = history.add(calculation);
                IO.println("Result: " + calculation.describe());

            } catch (NumberFormatException e) {
                IO.println("Please enter a valid number");
            } catch (IllegalArgumentException e) {  // divide by zero or unknown symbol
                IO.println(e.getMessage());
            }
        }
    }

    private void printHistory(History history) {
        List<Calculation> items = history.calculations();
        if (items.isEmpty()) {
            IO.println("No calculations yet");
            return;
        }
        for (int i = 0; i < items.size(); i++) {
            IO.println((i + 1) + ". " + items.get(i).describe());
        }
    }
}

# Laravel / PHP to Java / Spring notes

## Session 1: types, String, var

### Types
- Java types are fixed. `int age = 30; age = "thirty";` does not compile.
- Primitives (`int`, `long`, `double`, `boolean`, `char`) hold the value and can't be `null`.
- Objects (`String`, `Integer`, `BigDecimal`) are reached through a reference and can be `null`.
- Putting a `null` `Integer` into an `int` throws `NullPointerException`.
- `var` is not dynamic typing. The type is decided once. Local variables only.

### Comparing
- `=` stores a value. `==` compares.
- For primitives, `==` compares values.
- For objects, `==` asks "is it the same object?". Use `.equals()` to compare content.
- This is not PHP's `==`, which converts types and compares values.
- `Integer` objects from -128 to 127 are reused, so `==` can look correct and then fail at 128.
- `Integer` and `String` never change. Assigning a new value points the variable at another object, so a shared one stays safe.

### Numbers
- `7 / 2` is `3`: dividing two `int`s drops the fraction. PHP gives `3.5`.
- An `int` that overflows wraps around with no error: `Integer.MAX_VALUE + 1` is `-2147483648`.
- `double` can't store `0.1` exactly: `0.1 * 3` prints `0.30000000000000004`.
- Money: `BigDecimal` created from a `String`, for example `new BigDecimal("19.99")`.
- `BigDecimal` uses methods, not operators: `price.multiply(BigDecimal.valueOf(quantity))`.

### Text to number
- PHP converts `"3"` automatically. Java doesn't.
- `Integer.parseInt("3")` gives an `int`.
- `Integer.parseInt("abc")` throws `NumberFormatException`.

### Strings
- `name.toUpperCase()` returns a new string. Keep it with `name = name.toUpperCase();`.

### Reading an error
- First line: what went wrong.
- First line with my package (`org.example`): where to look.

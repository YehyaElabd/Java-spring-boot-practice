# Laravel / PHP to Java / Spring notes

- [Session 1: types, String, var](#session-1-types-string-var)
- [Session 2: classes and equality](#session-2-classes-and-equality)
- [Session 3: calculator, exceptions, tests](#session-3-calculator-exceptions-tests)
- [Session 4: interfaces and abstract classes](#session-4-interfaces-and-abstract-classes)
- [Session 5: enums, records, immutability](#session-5-enums-records-immutability)
- [Maven and pom.xml](#maven-and-pomxml)
- [Errors I met](#errors-i-met)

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
- `BigDecimal` uses methods, not operators: `price.multiply(BigDecimal.valueOf(quantity))`. Java has no operator overloading. Similar to `bcadd()` in PHP.
- `a.divide(b, 2, RoundingMode.HALF_UP)`: `2` is the scale (digits after the point), `HALF_UP` rounds 5 upwards.
- Without a scale, `1 / 3` throws `ArithmeticException` because the result never ends.
- `equals` treats `2.5` and `2.50` as different. `compareTo(...) == 0` compares only the value.

### Text to number
- PHP converts `"3"` automatically. Java doesn't.
- `Integer.parseInt("3")` gives an `int`.
- `Integer.parseInt("abc")` throws `NumberFormatException`.

### Strings
- `name.toUpperCase()` returns a new string. Keep it with `name = name.toUpperCase();`.

## Session 2: classes and equality

| PHP | Java |
|---|---|
| `__construct()` | Constructor with the class name |
| `$this->sku` | `this.sku` |
| `namespace` | `package`, matching the folders |

### Methods
```java
public String toString() { ... }
// access | return type | name (inputs) | body
```
- `void` means the method returns nothing.
- **Overloading:** same name, different parameters. `this(sku, "Unknown")` calls another constructor.
- `final` field: can't be reassigned, so it has no setter.
- **Getter** reads a private field. **Setter** changes it and can validate.
- `static` belongs to the class, one copy for all objects. Example: a counter, `Product.getCount()`.

### Object, equals, hashCode
- Every class is a child of `Object`, which gives `equals`, `hashCode` and `toString`.
- Default `equals` works like `==`. Default `toString` prints `ClassName@hash`.
- `@Override` is an annotation: the compiler checks that I really replace a parent method. Java is case-sensitive.
- If I override `equals`, I override `hashCode` too. Equal objects must have the same hash.
- `HashSet` refuses duplicates. It uses `hashCode` to find the place, then `equals` to confirm.
- My test: with `hashCode` the set size was 1, without it 2.

### Imports
- Same package: no import. Other package: `import`. `java.lang` is automatic.

## Session 3: calculator, exceptions, tests

### Design
- Logic in `Calculator`, input and output in `Main`, like a service and a controller. This makes logic testable.

### Input and exceptions
- `IO.readln("...")` reads a line.
- `throw new IllegalArgumentException("...")` stops the method with an error.
- `try { } catch (...) { }` handles it.
- Catch the more specific type first: `NumberFormatException` is a kind of `IllegalArgumentException`.
- `static void main()` needs no object. `void main()` creates a `Main` object first. Older code: `public static void main(String[] args)`.

### JUnit tests
- Tests live in `src/test/java`.
- JUnit runs every `@Test` method, with a fresh test object each time.
- Steps: prepare, act, check.
- `assertEquals(expected, actual)` is like `$this->assertEquals`.
- `assertThrows(Type.class, () -> ...)` is like `$this->expectException`.
- JUnit asserts are for tests only. In application code use `if` and `throw`.
- Coverage shows what ran, not that it is correct.

## Session 4: interfaces and abstract classes

### The four ideas in my calculator
| Idea | Where |
|---|---|
| Abstraction | `interface Operation`: what to do, not how |
| Polymorphism | `operation.apply(a, b)`: one line, different code per object |
| Composition | `Calculator` has a `Map` of operations |
| Encapsulation | The map is `private` |
| Inheritance | `Division extends NonZeroOperation` |

- New operator = one new class + one line in the map (since Session 5, also one enum value). `Main`'s logic doesn't change.
- `implements` = promise to follow an interface. `extends` = child of a class.

### Abstract class
```java
public abstract class NonZeroOperation implements Operation {
    public final BigDecimal apply(BigDecimal a, BigDecimal b) {
        // check b is not zero, then:
        return compute(a, b);
    }

    protected abstract BigDecimal compute(BigDecimal a, BigDecimal b);
}
```
- `abstract class`: can't be created with `new`.
- `abstract` method: name, inputs and return type, but **no body**. Every concrete child must write it.
- `final` method: children can't override it.
- `protected`: visible to children and the same package.
- Flow: `apply` (parent) checks zero, then calls `compute` (child). This is the **Template Method** pattern.

| | Interface | Abstract class |
|---|---|---|
| Use for | A contract | Shared code among related classes |
| Per class | Implement many | Extend only one |
| Object fields | No | Yes |

## Session 5: enums, records, immutability

### Enums

An enum is a type with a fixed list of values. With `String`, `"pluss"` compiles and fails only when it runs. With an enum, a wrong value doesn't compile.

```java
public enum Operator {
    ADD("+"),
    SUBTRACT("-");   // the list ends with ;

    private final String symbol;

    Operator(String symbol) {   // constructor: same name, no return type
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    public static Operator fromSymbol(String symbol) {
        for (Operator operator : values()) {
            if (operator.symbol.equals(symbol)) {
                return operator;
            }
        }
        throw new IllegalArgumentException("Unknown symbol: " + symbol);
    }
}
```

| PHP 8.1 | Java |
|---|---|
| `case Add = '+';` | `ADD("+")`, plus a field and a constructor |
| `Operator::Add` | `Operator.ADD` |
| `Operator::cases()` | `Operator.values()` |
| `$operator->value` | `operator.getSymbol()`, a method I write |
| `Operator::from('+')` | `fromSymbol("+")`, a method I write |

- Java has no `__construct` word. A constructor has the same name as the class and no return type.
- An enum constructor can't be `public`, and I can't use `new` on an enum. Each value is created once.
- Because there is one object per value, `==` is safe for enums.
- `valueOf("ADD")` searches by the **name**, not by my symbol `"+"`.
- `fromSymbol` is `static` because I don't have an `Operator` yet. `getSymbol` asks a value I already have.
- `Main` converts the text once with `fromSymbol`. After that, `Calculator` only receives valid operators.
- `Operator` (enum) says which symbol. `Operation` (interface) does the math.
- `Map<Operator, Operation>` connects the two. A new operator = one enum value, one class and one line in the map.

### Testing lesson
- A test must call my code. `assertEquals(Operator.SUBTRACT, Operator.SUBTRACT)` always passes.
- A green test can check the wrong thing. My remainder-by-zero test called `DIVIDE` and still passed.
- To prove something did not change, check it **after** the action, not before.

### Records

A record is a short class for holding data. Close to a PHP 8.2 `readonly class` or a DTO.

```java
public record Calculation(BigDecimal a, Operator operator, BigDecimal b, BigDecimal result) {
    public String describe() {
        return a + " " + operator.getSymbol() + " " + b + " = " + result;
    }
}
```

- Java writes the `private final` fields, the constructor, `equals`, `hashCode` and `toString`.
- Read methods have no `get`: `calculation.result()`.
- No setters.
- Record `equals` compares **all** fields. My `Product.equals` compares only `sku`.
- I still use `new`: the record is the design, `new` creates one object with real values.

| Type | `new`? |
|---|---|
| `class`, `record` | yes |
| `enum` | no, the values already exist |

### Immutability

An immutable object can't change after it is created. A "change" returns a new object, like `CarbonImmutable`.

- `String`, `BigDecimal` are immutable: `price = price.add(BigDecimal.ONE);`
- `final` locks the variable, not the object. A `final List` can still get new items.
- A Java `List` is not copied when passed, unlike a PHP array. Both variables point to the same list.

```java
public record History(List<Calculation> calculations) {
    public History {                                 // compact constructor: no ( )
        calculations = List.copyOf(calculations);    // my own copy, can't be changed
    }

    public History add(Calculation calculation) {    // returns History
        List<Calculation> newCalculations = new ArrayList<>(calculations);  // copy
        newCalculations.add(calculation);            // the list's add, not recursion
        return new History(newCalculations);
    }
}
```

- In my words: `add` copies the current list, adds the new item to the copy, and returns a new `History`. The old one doesn't change.
- `new ArrayList<>(calculations)`: `<>` means "same type as on the left". The argument fills the new list.
- `List` is the interface, `ArrayList` is the class that does the work.

## Maven and pom.xml

`pom.xml` is like `composer.json`.

| Part | Meaning |
|---|---|
| `groupId` | Owner, like the vendor name |
| `artifactId` | Project name |
| `version` | `SNAPSHOT` = still in development |
| `maven.compiler.source` / `target` | Java version |
| `dependencies` | Like `require` |
| `scope` `test` | Like `require-dev` |
| `build` / `plugins` | Build tools. Surefire runs tests |

- Libraries are stored in `~/.m2/repository`, shared by all projects. Output goes to `target/`.
- Phases run in order: validate, compile, test, package, verify, install, deploy.
- `mvn test` needs `JAVA_HOME` set to JDK 25.

## Errors I met

| Error | Cause | Fix |
|---|---|---|
| `ClassNotFoundException` | Java couldn't find the compiled class | Open the Maven project (`pom.xml`) and rebuild |
| `invalid target release: 25` | `JAVA_HOME` pointed to JDK 17 | Set `JAVA_HOME` to JDK 25 |
| `method does not override...` | `@Override` without `implements` or `extends` | Add it to the class |
| `NumberFormatException` | Text is not a number | Catch it and show a message |
| `String cannot be converted to Operator` | Passing text where an enum is expected | Pass `Operator.ADD`, or convert with `fromSymbol` |
| `modifier public not allowed here` | `public` on an enum constructor | Remove `public` |
| `cannot find symbol: class BigDecimal` | Missing import | `import java.math.BigDecimal;` |
| `cannot find symbol: class string` | Lowercase type name | `String` |

Reading an error: the first line says what went wrong; the first line with my package (`org.example`) says where.

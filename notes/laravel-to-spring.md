# Laravel / PHP to Java / Spring notes

- [Session 1: types, String, var](#session-1-types-string-var)
- [Session 2: classes and equality](#session-2-classes-and-equality)
- [Session 3: calculator, exceptions, tests](#session-3-calculator-exceptions-tests)
- [Session 4: interfaces and abstract classes](#session-4-interfaces-and-abstract-classes)
- [Session 5: enums, records, immutability](#session-5-enums-records-immutability)
- [Session 6: generics](#session-6-generics)
- [Session 7: collections](#session-7-collections)
- [Session 8: inside ArrayList and HashMap](#session-8-inside-arraylist-and-hashmap)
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

## Session 6: generics

Generics are placeholders for **types**, like function parameters are placeholders for values. The compiler checks them, so a wrong type fails **before the program runs**.

PHP has no real generics. `/** @var Collection<int, User> */` is only read by PHPStan or the IDE. PHP still runs with the wrong type.

| Protection | Catches | When |
|---|---|---|
| Generics (`<T extends Number>`) | wrong **type** | compile time |
| My `if` + `throw` in `NonEmptyList` | wrong **value** (empty) | runtime |

### Generic class
```java
public record Pair<K, V>(K key, V value) { ... }

Pair<String, Integer> age = new Pair<>("age", 30);   // K = String, V = Integer
String x = age.value();   // does not compile: V is Integer
```
- `<K, V>` after the name declares the placeholders. Letters are only a habit: `T` type, `E` element, `K` key, `V` value.
- `<>` on the right means "same types as on the left".
- No primitives: `Box<Integer>`, not `Box<int>`.
- Without generics I would use `Object` and cast. A wrong cast only crashes at runtime (`ClassCastException`).

### Generic method
```java
public static <T> T lastOf(NonEmptyList<T> list) {
    return list.items().get(list.items().size() - 1);
}
```
- `<T>` goes **before** the return type. The same `T` in input and output links them: a list of `String` gives back a `String`.
- Java works out `T` from the argument (type inference). I don't write `<String>` at the call.
- `list.items()` is the record's read method. `get(i)` starts at 0. The last position is `size() - 1`. `getLast()` also exists since Java 21.

### Bounded types
```java
public static <T extends Number> double sum(NonEmptyList<T> list) { ... item.doubleValue() ... }
```
- Without a bound, `T` can be anything, so Java only allows methods every object has. `doubleValue()` fails.
- `T extends Number` means `Number` or a child (`Integer`, `Double`, `BigDecimal`). `extends` is also used for interfaces.
- `sum(List.of("a"))` does not compile: `String` is not a `Number`.

### Wildcards
```
Object
  └── Number
        ├── Integer
        ├── Double
        └── BigDecimal
```
- `List<Integer>` is **not** a `List<Number>`, even though `Integer` is a `Number`. If it were, I could add a `Double` to a list of `Integer`s.
- `List<? extends Number>`: `Number` or a **child**. I can **read** items as `Number`, but I **can't add**.
- `List<? super Integer>`: `Integer` or a **parent** (`Number`, `Object`). I can **add** `Integer`s.
- `Double` is a sibling of `Integer`, not a parent, so a `List<Double>` does not match `? super Integer`.
- **PECS:** Producer `extends`, Consumer `super`.
- Use `<T>` when I need the type name again (input and output). Use `?` when I only read or add and don't care about the type.
- `List.of(...)` lists can't be changed. For `fill` I use `new ArrayList<>()`.
- `for (int i = 0; i < count; i++)` adds `0` to `count - 1`. Starting at 1 with `i <= count` adds `1` to `count`.

### Design: `NonEmptyList`
```java
public record NonEmptyList<T>(List<T> items) {
    public NonEmptyList {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("List cannot be null or empty");
        }
        items = List.copyOf(items);
    }
}
```
- The check is written once. After that, every method that receives a `NonEmptyList<T>` can trust it. Like a Form Request: validate once, then trust.
- It is a record, not an abstract class. `extends` is for children that behave **differently** (`Division` and `Remainder` fill in different `compute` methods). `NonEmptyList` has one behavior, so there is nothing to override. Records are also `final`.
- `NonEmptyList` **holds** a list. It is not a list, so I can't pass it where a `List` is expected, and I can't loop over it directly. I use `list.items()`.

## Session 7: collections

In PHP one `array` does every job. Java has one type per job. The type says what I mean.

### Which one?

| Job | Interface | Common class | PHP / Laravel |
|---|---|---|---|
| Ordered, duplicates OK, by position | `List` | `ArrayList` | `[1, 2, 3]`, `collect()` |
| Unique items, "is X there?" | `Set` | `HashSet` | `array_unique()`, `->unique()` |
| Unique, keep insertion order | `Set` | `LinkedHashSet` | |
| Unique and sorted | `Set` | `TreeSet` | |
| Look up by a key | `Map` | `HashMap` | `['ali' => 30]` |
| Key to value, sorted by key | `Map` | `TreeMap` | `ksort()` |
| First in, first out | `Queue` | `ArrayDeque` | `array_shift`, Laravel jobs |
| Last in, first out (stack) | `Deque` | `ArrayDeque` | `array_pop` |

- Quick test: **two things (key and value) = `Map`. One thing = `List`, `Set` or `Queue`.**
- "Find **by** X" = `Map` with X as the key. A `Set` can't give me "the product for `A1`".
- Undo is a **stack**. Jobs waiting to run are a **queue**.
- Interface on the left, class on the right: `Map<String, Integer> scores = new TreeMap<>();`. Only the right side changes if I switch.
- Variables start lowercase (`scoreboard`). Uppercase means a class, so `Scoreboard.put(...)` looks like a static call.

### List
```java
List<String> names = new ArrayList<>();
names.add("Ali");          // duplicates allowed
names.get(0);              // by position, starts at 0
names.contains("Ali");
```
- `List.of(...)` can't be changed. `new ArrayList<>()` can.

### Set
```java
Set<String> unique = new HashSet<>(names);   // removes duplicates
unique.add("Ali");                            // false: already there
```
- `add` returns `true` if the item was new, `false` if it was already there.
- No `get(i)`: a Set has no positions.
- It uses `equals` and `hashCode` to find duplicates (Session 2).
- `HashSet` order comes from the hash codes. It looks random. Never rely on it. My `[java, php, spring]` printed as `[spring, java, php]`.
- Remove duplicates **and** keep the order: `new ArrayList<>(new LinkedHashSet<>(list))`.

### Map
| PHP | Java |
|---|---|
| `$ages['Ali'] = 30;` | `ages.put("Ali", 30);` (same key replaces the value) |
| `$ages['Ali']` | `ages.get("Ali")` (`null` if missing) |
| `$ages['Omar'] ?? 0` | `ages.getOrDefault("Omar", 0)` |
| `array_key_exists('Sara', $ages)` | `ages.containsKey("Sara")` |
| `foreach ($ages as $name => $age)` | `for (Map.Entry<String, Integer> e : ages.entrySet())` with `e.getKey()`, `e.getValue()` |

- `TreeMap` sorts by **key** (A to Z), never by value. `{Ali=1, Omar=55, Sara=100}` whatever order I `put` them in.

Counting words, a common interview pattern:
```java
Map<String, Integer> counts = new LinkedHashMap<>();
for (String word : words) {
    int oldCount = counts.getOrDefault(word, 0);   // 0 the first time
    counts.put(word, oldCount + 1);                // put replaces the old count
}
// PHP: $counts[$word] = ($counts[$word] ?? 0) + 1;
```

- For-each: `for (Type item : collection)`, like `foreach ($collection as $item)`. Loop over a List directly. `entrySet()` exists only on a Map.

### Boxing and the `null` trap
- `int` to `Integer` is **boxing** (`List.of(1, 2, 3)`). `Integer` to `int` is **unboxing**: Java quietly calls `.intValue()`.
- `int x = counts.get("go");` compiles, then crashes: `get` returns `null`, and `null.intValue()` is a `NullPointerException`. Use `getOrDefault`.

### Queue and Deque
```java
Queue<String> queue = new ArrayDeque<>();
queue.offer("doc1");     // add to the back
queue.peek();            // look at the front (null if empty)
queue.poll();            // take from the front (null if empty)
while (!queue.isEmpty()) { ... queue.poll() ... }

Deque<String> stack = new ArrayDeque<>();
stack.push("type a");    // put on top
stack.pop();             // take from the top: last in, first out
```
- `add`, `element` and `remove` do the same but **throw** when empty.
- Don't use the old `Stack` class. Use `ArrayDeque`.

### `println` versus `printf`
- `println(x)` prints the value, and prints `null` for `null`.
- `printf(format, ...)` reads its first argument as a template, like PHP's `printf("Hi %s", $name)`. A `null` template crashes.

## Session 8: inside ArrayList and HashMap

### Big-O
Big-O counts **steps**, not seconds: how the work grows when the data grows. `n` is the number of items.

| Big-O | Name | Data doubles → time | Example |
|---|---|---|---|
| O(1) | constant | same | `list.get(5)`, `set.contains(x)` |
| O(n) | linear | 2× | `list.contains(x)` |
| O(n²) | quadratic | 4× | an O(n) call inside a loop over n items |

- Like a database query with an index (O(1)-ish) against one that scans every row (O(n)).
- **A slow step inside a loop multiplies.** My `add(0, i)` loop: 100,000 → 317 ms, 200,000 → 1,239 ms (3.9×, O(n²)). `add(i)` at the end stayed at 4 ms.
- Big-O shows at large sizes. Small times (a few ms) are noisy.

### ArrayList inside
An array: numbered boxes side by side. **size** = items I have, **capacity** = boxes that exist.

| Operation | Big-O | Why |
|---|---|---|
| `get(i)` | O(1) | Java calculates where box `i` is |
| `add(x)` at the end | O(1) amortized | next empty box. When full: new array about 1.5× bigger, copy everything (rare) |
| `add(0, x)`, `remove(0)` | O(n) | every item shifts one box |
| `contains(x)` | O(n) | `equals` on each item, one by one |

- That's why a queue uses `ArrayDeque`, not `ArrayList`: taking from the front of an `ArrayList` is O(n).
- **Amortized O(1):** usually O(1), sometimes a costly copy, O(1) on average.

### HashMap inside
An array of **buckets** (16 by default). `put(key, value)`:
1. `key.hashCode()` gives a number.
2. The number becomes a bucket index (0–15).
3. Empty bucket: store it. Not empty: `equals` on each key there. Same key → replace the value. Different key → store it beside them (a **collision**).

- `get` does the same steps, so it's O(1) on average. Many collisions in one bucket make it slower (Java 8+ turns a crowded bucket into a small tree).
- At 75% full, the table doubles and every entry moves (like `ArrayList` growing): `put` is O(1) amortized.
- A `HashSet` is a `HashMap` that uses only the keys.
- Printing walks buckets 0 to 15. My `"spring"` (bucket 0), `"java"` (3), `"php"` (9) printed as `[spring, java, php]`. That's the "random" order from Session 7.

### hashCode and equals
| Method | Job |
|---|---|
| `hashCode()` | picks the **bucket**: where to look |
| `equals()` | confirms the key **inside** that bucket |

- `String.hashCode()` comes from the letters, so it's always the same: `"A1"` → `'A' × 31 + '1'` = `65 × 31 + 49` = 2064.
- `Integer.hashCode()` is the number itself.
- Without an override, `hashCode()` comes from `Object`: a different number for every `new`, even with equal content.
- Rules: equal objects **must** have equal hash codes. The same object keeps its hash while its fields don't change. Different objects **may** share one (collision).
- **`equals` without `hashCode`** (my `Sku` test): size 2 for two equal items, `contains` → `false`. Java looked in an empty bucket and never called `equals`.
- Keys should be immutable. If a key's field changes inside a `HashSet`, its hash changes and Java looks in the wrong bucket.
- **Records** write `equals` and `hashCode` from all fields, and the fields are `final`. A good default for keys and set items.

### Measuring
```java
long start = System.nanoTime();
// work, in a loop
long ms = (System.nanoTime() - start) / 1_000_000;   // / 1_000 for microseconds
```
- `1_000_000` = `1000000`. The `_` is only for reading.
- `0 ms` means under 1 ms: whole-number division drops the fraction.
- Measure many calls, not one. Java **warms up** (the JIT compiler makes hot code faster), so the first call is slow.
- 10,000 × `contains(-1)` on 100,000 items: `ArrayList` 955 ms (about 1,000,000,000 `equals` checks), `HashSet` under 1 ms.
- Interview fix for O(n²): put items in a `HashSet` or `HashMap` first, then look up in O(1).
- Copy-paste trap: my second loop still said `list.contains`, so I timed the list twice.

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
| `Integer cannot be converted to String` (on a generic call) | The type in `< >` says `Integer`, the variable says `String` | Fix the variable type or the value |
| `inference variable T has incompatible bounds` | The two sides (variable and argument, or `extends` bound and argument) ask for different types for `T` | Make both sides use the same type |
| `int cannot be converted to capture#1 of ? extends Number` | Adding to a `List<? extends ...>`. The real type is unknown | Use `? super` to add, or don't add |
| `List<Double> cannot be converted to List<? super Integer>` | `Double` is a sibling of `Integer`, not a parent | Pass `List<Integer>`, `List<Number>` or `List<Object>` |
| `<identifier> expected` | Method calls written in the class body, outside a method | Move the lines inside `main()` |
| `for (counts : list.entrySet())` does not compile | For-each needs `Type item :`, and a List has no `entrySet()` | `for (String word : list)` |
| `NullPointerException: Cannot invoke "Integer.intValue()"` | `int x = map.get(key)` with a missing key: unboxing `null` | `map.getOrDefault(key, 0)` |
| `NullPointerException: Cannot invoke "String.length()"` inside `Formatter` | `printf(null)`: `printf` needs a format string | `println` |

Reading an error: the first line says what went wrong; the first line with my package (`org.example`) says where.

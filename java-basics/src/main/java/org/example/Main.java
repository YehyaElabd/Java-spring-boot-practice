package org.example;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    void main() {
//        IO.println(7 / 2);
//
//        int max = Integer.MAX_VALUE;
//        IO.println(max + 1);
//
//        String x = "java";
//        String y = new String("java");
//        IO.println(x == y);
//        IO.println(x.equals(y));
//
//        Integer p = 127, q = 127;
//        Integer r = 128, s = 128;
//        IO.println(p == q);
//        IO.println(r == s);
//
//        p = 16 ;
//        IO.println(p);
//        IO.println(q);
//        IO.println(p == q);
//
//
//        String name = "cairo";
//        name.toUpperCase();
//        IO.println(name);
//
//
        Product a = new Product("A1", "Keyboard");
        Product b = new Product("A1", "Keyboard");

        System.out.println(a == b);
        System.out.println(a.equals(b));
        System.out.println(a);

        HashSet<Product> products = new HashSet<>();
        products.add(a);
        products.add(b);
        System.out.println(products.size());
        System.out.println(Product.getCount());

        Pair<String, Integer> age = new Pair<>("age", 30);
        Pair<String, BigDecimal> price = new Pair<>("keyboard", new BigDecimal("19.99"));

        System.out.println(age.describe());
        System.out.println(price.describe());
        String s = Utils.lastOf(new NonEmptyList<>(List.of("a", "b", "c", "y")));
        Integer n = Utils.lastOf(new NonEmptyList<>(List.of(1, 2, 3)));
        System.out.println(s);
        System.out.println(n);
//        Integer emptyList = Utils.lastOf(List.of());
        IO.println("sum in Utils");

        double intNum = Utils.sum(new NonEmptyList<>(List.of(1, 2, 3)));        // OK
        System.out.println(intNum);
        double fracNum =Utils.sum(new NonEmptyList<>(List.of(1.5, 2.5)));       // OK
        System.out.println(fracNum);
//        Utils.sum(List.of("a", "b"));       // does not compile: String is not a Number
        System.out.println(Utils.maxOf(new NonEmptyList<>(List.of(-5, -2))));    // expect -2.0
        System.out.println(Utils.maxOf(new NonEmptyList<>(List.of(1.5, 0.5))));  // expect 1.5
//        Utils.maxOf(new NonEmptyList<>(List.of("a", "b")));
//        new NonEmptyList<>(List.of());

        List<Integer> ints = List.of(1, 2, 3);
        List<Double> doubles = List.of(1.5, 2.5);
        System.out.println(Utils.total(ints));      // 6.0
        System.out.println(Utils.total(doubles));   // 4.0

        List<Number> numbers = new ArrayList<>();
        Utils.fill(numbers, 3);
        System.out.println(numbers);   // [0, 1, 2]


    }




}

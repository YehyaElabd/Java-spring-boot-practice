package org.example;
import java.util.HashSet;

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


    }

}

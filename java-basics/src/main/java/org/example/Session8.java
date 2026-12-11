package org.example;

import java.util.*;

public class Session8 {
    void main() {
        long start = System.nanoTime();
        List<Integer> end = new ArrayList<>();
        for (int i = 0; i < 200_000; i++) {
            end.add(i);
        }
        long ms = (System.nanoTime() - start) / 1_000_000;

        System.out.println("took " + ms + " ms");

        long start2 = System.nanoTime();
        List<Integer> front = new ArrayList<>();
        for (int i = 0; i < 200_000; i++) {
            front.add(0, i);
        }
        long ms2 = (System.nanoTime() - start2) / 1_000_000;

        System.out.println("took " + ms2 + " ms");
        IO.println(" ** HasMap **");
        int javaHash = "java".hashCode();
        int phpHash = "php".hashCode();
        int springHash = "spring".hashCode();
        IO.println(javaHash);
        IO.println(phpHash);
        IO.println(springHash);
        int javabucket = (javaHash ^ (javaHash >>> 16)) & 15;
        int phpbucket = (phpHash ^ (phpHash >>> 16)) & 15;
        int springbucket = (springHash ^ (springHash >>> 16)) & 15;
        IO.println(javabucket);
        IO.println(phpbucket);
        IO.println(springbucket);

        IO.println(" ** SKU **");
        Set<Sku> skus = new HashSet<>();
        skus.add(new Sku("A1"));
        skus.add(new Sku("A1"));
        System.out.println(skus.size());                       // 1
        System.out.println(skus.contains(new Sku("A1")));      // true
        System.out.println(new Sku("A1").hashCode());          // will be same hashcode
        System.out.println(new Sku("A1").hashCode());

        IO.println(" ** Time for 100_000 **");

        List<Integer> list = new ArrayList<>();
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < 100_000; i++) {
            list.add(i);
            set.add(i);
        }
        long start3 = System.nanoTime();
        for (int i = 0; i < 10_000; i++) {
            list.contains(-1);
        }
        long ms3 = (System.nanoTime() - start3) / 1_000_000;
        System.out.println("list took " + ms3 + " ms");


        long start4 = System.nanoTime();
        for (int i = 0; i < 10_000; i++) {
            set.contains(-1);
        }
        long ms4 = (System.nanoTime() - start4) / 1_000_000;
        System.out.println("set took " + ms4 + " ms");

    }
}

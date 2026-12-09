package org.example;


import java.util.List;

public class Utils {

    public static <T> T lastOf(NonEmptyList<T> list) {

        return list.items().get(list.items().size() - 1);
    }
    public static <T extends Number> double sum(NonEmptyList<T> list) {
        double total = 0;
        for (T item : list.items()) {
            total += item.doubleValue();   // does not compile
        }
        return total;
    }
    public static <T extends Number> double maxOf(NonEmptyList<T> list) {

        double max = list.items().get(0).doubleValue();
        for (T item : list.items()) {
            if (max < item.doubleValue()) {
                max = item.doubleValue();
            }
        }
        return max;
    }

    public static double total(List<? extends Number> list) {
        double sum = 0;
        for (Number n : list) {
            sum += n.doubleValue();
        }
        return sum;
    }

    public static void fill(List<? super  Integer> list, int count) {
        for (int i = 0; i < count; i++) {
            list.add(i);
        }
    }


}

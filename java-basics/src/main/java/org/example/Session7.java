package org.example;

import java.util.*;

public class Session7 {
    void main() {

        List<String> listOfStrings = new ArrayList<>();

        listOfStrings.add("java");
        listOfStrings.add("php");

        listOfStrings.add("java");

        listOfStrings.add("spring");

        listOfStrings.add("php");

        System.out.println(listOfStrings); // expected ["java" ,"php ,"java", "spring","php]
        System.out.println(listOfStrings.size()); // 5
        System.out.println(listOfStrings.get(1)); // "php"

        Set<String> thatSet = new LinkedHashSet<>(listOfStrings);

        System.out.println(thatSet); // expected ["java" ,"php" , "spring"]
        System.out.println(thatSet.size()); // 3
        System.out.println(thatSet.add("java"));      //  false
        System.out.println(thatSet.add("laravel"));   // true

        List<String> listOfStrings2 = new ArrayList<>(thatSet);
        System.out.println(listOfStrings2); // expected ["java" ,"php" , "spring"]
        System.out.println(listOfStrings2.size()); // 4
        System.out.println(listOfStrings2.get(1)); // "php"
        System.out.println("--------------");

        Map<String, Integer> ages = new HashMap<>();
        ages.put("Ali", 30);
        ages.put("Sara", 25);
        ages.put("Ali", 31);

        System.out.println(ages.get("Ali")); // 31
        System.out.println(ages.get("Omar")); // null
        System.out.println(ages.getOrDefault("Omar", 0)); // 0 no default value
        System.out.println(ages.containsKey("Sara")); //will retun true

        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        Map<String, Integer> counts = new LinkedHashMap<>();
        for (String word : listOfStrings) {
            int oldCount = counts.getOrDefault(word, 0);
            int newCount = oldCount + 1;
            counts.put(word, newCount);
        }
        System.out.println(counts); // {java=2, php=2, spring=1}

        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

//        int x = counts.get("go");   // remove the // to test i


        Queue<String> queue = new ArrayDeque<>();
        queue.offer("doc1");
        queue.offer("doc2");
        queue.offer("doc3");

        System.out.println(queue.peek());
        while (!queue.isEmpty()) {
            System.out.println("printing " + queue.poll());
        }
        System.out.println(queue.poll());

        Deque<String> stack = new ArrayDeque<>();
        stack.push("type a");
        stack.push("type b");
        stack.push("delete b");

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        // entering  type a type b delete b
        // Out 1 - delete b 2 - type b 3 - type a

        TreeMap<String, Integer> scoreboard = new TreeMap<>();
        scoreboard.put("Sara", 100);
        scoreboard.put("Ali", 1);
        scoreboard.put("Omar",55);
        System.out.println(scoreboard); // Order Sara  then Omar  then ALi
    }


}

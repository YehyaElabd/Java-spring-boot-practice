package org.example;

public record Pair<K,V>(K key, V value) {
    // T is only a naming habit. Common letters are T (type), E (element), K (key) and V (value).
    public String describe() {
        return key + " = " + value ;
    }
}

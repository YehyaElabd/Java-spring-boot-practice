package org.example;

import java.util.List;

public record NonEmptyList<T> (List<T> items) {
    public NonEmptyList {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("List cannot be null or empty");
        }
        items = List.copyOf(items);
    }
} 

package org.example;

public class Product {
    private final String sku;     // final: can't be reassigned
    private final String name;
    private static int count = 0;

    public Product(String sku, String name) {
        this.sku = sku;
        this.name = name;
        count++;
    }

    // Overloading: same name, fewer parameters. this(...) calls the constructor above.
    public Product(String sku) {
        this(sku, "Unknown");
    }

    public String getSku() {
        return sku;
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof Product other)) return false;
        return sku.equals(other.sku) ;
    }

    @Override
    public int hashCode() {
        return sku.hashCode();
    }
    @Override
    public String toString() {
        return "Product: " + sku + " - " + name;
    }

    public static int getCount() { return count; }

}
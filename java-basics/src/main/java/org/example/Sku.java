package org.example;

public record Sku (String code){

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Sku other)) return false;
        return code.equals(other.code);
    }

}

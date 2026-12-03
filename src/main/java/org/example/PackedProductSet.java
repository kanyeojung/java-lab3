package org.example;

import java.util.Arrays;
import java.util.Objects;

public class PackedProductSet implements PackedProduct{
    private final String name;
    private final Packaging  packaging;
    private final PackedProduct[] products;

    public PackedProductSet(String name, Packaging  packaging, PackedProduct... products) {
        this.name = name;
        this.packaging = packaging;
        this.products = products.clone();
    }

    @Override
    public String getName() {
        return name;
    }

    public  Packaging getPackaging() {
        return packaging;
    }

    public PackedProduct[] getProducts() {
        return products.clone();
    }

    @Override
    public double getNetWeight() {
        double total = 0.0;

        for (PackedProduct product : products) {
            total += product.getGrossWeight();
        }

        return total;
    }

    @Override
    public double getGrossWeight() {
        return getNetWeight() + packaging.getWeight();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        PackedProductSet other = (PackedProductSet) obj;
        return Objects.equals(this.name, other.name) && Objects.equals(packaging, other.packaging) && Arrays.equals(products, other.products);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, packaging, Arrays.hashCode(products));
    }

    @Override
    public String toString() {
        return "PackedProductSet {name = " + name + ", packaging = " + packaging + ", products = " + Arrays.toString(products) + '}';
    }
}

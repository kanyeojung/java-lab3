package org.example;

import java.util.Arrays;
import java.util.Objects;

public class ProductBatch {
    private  final String description;
    private final PackedProduct[] products;

    public ProductBatch(String description, PackedProduct... products) {
        this.description = description;
        this.products = products.clone();
    }

    public String getDescription() {
        return description;
    }

    public PackedProduct[] getProducts() {
        return products.clone();
    }

    public double getWeight() {
        double total = 0.0;

        for (PackedProduct product : products) {
            total += product.getGrossWeight();
        }

        return total;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        ProductBatch other = (ProductBatch) obj;

        return Objects.equals(description, other.description) && Arrays.equals(products, other.products);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, Arrays.hashCode(products));
    }

    @Override
    public String toString() {
        return "ProductBatch {description = " + description + ", products = " + Arrays.toString(products) + "}";
    }
}

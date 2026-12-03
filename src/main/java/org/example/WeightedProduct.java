package org.example;

public class WeightedProduct extends Product{

    public WeightedProduct(String name, String description) {
        super(name, description);
    }

    @Override
    public String toString() {
        return "WeightProduct {name = + " + getName() + ", description = " + getDescription() + '}';
    }
}

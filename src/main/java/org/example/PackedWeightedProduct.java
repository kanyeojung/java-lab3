package org.example;
import java.util.Objects;

public class PackedWeightedProduct extends WeightedProduct implements PackedProduct{
    private final double weight;
    private final Packaging packaging;

    public PackedWeightedProduct(WeightedProduct product, double weight, Packaging packaging) {
        super(product.getName(), product.getDescription());
        this.weight = weight;
        this.packaging = packaging;
    }

    public WeightedProduct getProduct() {
        return new WeightedProduct(getName(), getDescription());
    }

    public double getWeight() {
        return weight;
    }

    public Packaging getPackaging() {
        return packaging;
    }

    @Override
    public double getNetWeight() {
        return weight;
    }

    @Override
    public double getGrossWeight() {
        return getNetWeight() + packaging.getWeight();
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }

        PackedWeightedProduct other = (PackedWeightedProduct) obj;
        return Double.compare(weight, other.weight) == 0 && Objects.equals(packaging, other.packaging);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), weight, packaging);
    }

    @Override
    public String toString() {
        return "PackedWeightedProduct {name = " + getName() + ", description = " + getDescription() + ", weight = " + weight + ", packaging = " + packaging + '}';
    }
}

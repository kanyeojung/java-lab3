package org.example;
import java.util.Objects;

public class PackedWeightedProduct implements PackedProduct{
    private final WeightedProduct product;
    private final double weight;
    private final Packaging packaging;

    public PackedWeightedProduct(WeightedProduct product,double weight, Packaging packaging) {
        this.product = product;
        this.weight = weight;
        this.packaging = packaging;
    }

    public WeightedProduct getProduct() {
        return product;
    }

    public double getWeight() {
        return weight;
    }

    public Packaging getPackaging() {
        return packaging;
    }

    @Override
    public String getName() {
        return product.getName();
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
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        PackedWeightedProduct other = (PackedWeightedProduct) obj;
        return Objects.equals(product, other.product) && Double.compare(weight, other.weight) == 0 && Objects.equals(packaging, other.packaging);
    }

    @Override
    public int hashCode() {
        return Objects.hash(product, weight, packaging);
    }

    @Override
    public String toString() {
        return "PackedWeightedProduct { product = " + product + ", weight = " + weight + ", packaging = " + packaging + '}';
    }
}

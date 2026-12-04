package org.example;

import java.util.Objects;

public class PackedPieceProduct extends PieceProduct implements PackedProduct {
    private final int quantity;
    private final Packaging packaging;

    public PackedPieceProduct(PieceProduct product, int quantity, Packaging packaging){
        super(product.getName(), product.getDescription(), product.getWeight());
        this.quantity = quantity;
        this.packaging = packaging;
    }

    public PieceProduct getProduct() {
        return new PieceProduct(getName(), getDescription(), getWeight());
    }

    public int getQuantity() {
        return quantity;
    }

    public Packaging getPackaging() {
        return packaging;
    }

    @Override
    public double getNetWeight(){
        return quantity * getWeight();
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

        PackedPieceProduct other = (PackedPieceProduct) obj;
        return quantity == other.quantity && Objects.equals(packaging, other.packaging);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), quantity, packaging);
    }

    @Override
    public String toString() {
        return "PackedPieceProduct {name = " + getName() + ", description = " + getDescription() + ", weight = " + getWeight() + ", quantity = " + quantity + ", packaging = " + packaging + " }";
    }
}

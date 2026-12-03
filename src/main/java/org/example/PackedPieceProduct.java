package org.example;

import java.util.Objects;

public class PackedPieceProduct implements PackedProduct {
    private final PieceProduct product;
    private final int quantity;
    private final Packaging packaging;

    public PackedPieceProduct(PieceProduct product, int quantity, Packaging packaging){
        this.product = product;
        this.quantity = quantity;
        this.packaging = packaging;
    }

    public PieceProduct getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public Packaging getPackaging() {
        return packaging;
    }

    @Override
    public String getName(){
        return product.getName();
    }

    @Override
    public double getNetWeight(){
        return quantity * product.getWeight();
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

        PackedPieceProduct other = (PackedPieceProduct) obj;
        return Objects.equals(product, other.product) && quantity == other.quantity && Objects.equals(packaging, other.packaging);
    }

    @Override
    public int hashCode() {
        return Objects.hash(product, quantity, packaging);
    }

    @Override
    public String toString() {
        return "PackedPieceProduct {product = " + product + ", quantity = " + quantity + ", packaging = " + packaging + " }";
    }
}

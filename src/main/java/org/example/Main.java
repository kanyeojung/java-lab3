package org.example;

public class Main {
    static void main() {
        WeightedProduct rice = new WeightedProduct("Рис", "Длиннозёрный");
        PackedWeightedProduct packedRice =
                new PackedWeightedProduct(rice, 2.0, new Packaging("Пакет", 0.125));

        PieceProduct apple = new PieceProduct("Яблоко", "Зелёное", 0.25);
        PackedPieceProduct packedApples =
                new PackedPieceProduct(apple, 4, new Packaging("Коробка", 0.125));

        PackedProductSet giftSet = new PackedProductSet(
                "Подарок", new Packaging("Подарочная коробка", 0.75),
                packedRice, packedApples
        );

        ProductBatch batch = new ProductBatch("Утренняя поставка", packedRice, giftSet);

        System.out.println(batch.getDescription());
        System.out.println(batch.getProducts().length);
        System.out.println(batch.getWeight());
    }
}

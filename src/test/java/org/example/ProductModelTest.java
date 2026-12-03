package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductModelTest {
    private static final double EPS = 1e-9;

    @Test
    void packagingStoresNameAndWeight() {
        Packaging box = new Packaging("Коробка", 0.125);

        assertEquals("Коробка", box.getName());
        assertEquals(0.125, box.getWeight(), EPS);
    }

    @Test
    void packagingEqualityUsesNameAndWeight() {
        Packaging box = new Packaging("Коробка", 0.125);

        assertEqualWithSameHash(box, new Packaging("Коробка", 0.125));
        assertNotEquals(box, new Packaging("Пакет", 0.125));
        assertNotEquals(box, new Packaging("Коробка", 0.25));
    }

    @Test
    void productStoresNameAndDescription() {
        Product rice = new Product("Рис", "Длиннозёрный");

        assertEquals("Рис", rice.getName());
        assertEquals("Длиннозёрный", rice.getDescription());
    }

    @Test
    void productEqualityUsesNameAndDescription() {
        Product rice = new Product("Рис", "Длиннозёрный");

        assertEqualWithSameHash(rice, new Product("Рис", "Длиннозёрный"));
        assertNotEquals(rice, new Product("Гречка", "Длиннозёрный"));
        assertNotEquals(rice, new Product("Рис", "Круглозёрный"));
        assertFalse(rice.equals(null));
        assertFalse(rice.equals("Рис"));
    }

    @Test
    void weightedProductInheritsProductBehavior() {
        WeightedProduct rice = new WeightedProduct("Рис", "Длиннозёрный");
        Product plainRice = new Product("Рис", "Длиннозёрный");

        assertEquals("Рис", rice.getName());
        assertEquals("Длиннозёрный", rice.getDescription());
        assertEqualWithSameHash(rice, new WeightedProduct("Рис", "Длиннозёрный"));
        assertNotEquals(rice, new WeightedProduct("Рис", "Круглозёрный"));
        assertNotEquals(rice, plainRice);
        assertNotEquals(plainRice, rice);
    }

    @Test
    void pieceProductStoresWeightAndComparesAllFields() {
        PieceProduct apple = new PieceProduct("Яблоко", "Зелёное", 0.25);

        assertEquals("Яблоко", apple.getName());
        assertEquals("Зелёное", apple.getDescription());
        assertEquals(0.25, apple.getWeight(), EPS);

        assertEqualWithSameHash(apple, new PieceProduct("Яблоко", "Зелёное", 0.25));
        assertNotEquals(apple, new PieceProduct("Груша", "Зелёное", 0.25));
        assertNotEquals(apple, new PieceProduct("Яблоко", "Красное", 0.25));
        assertNotEquals(apple, new PieceProduct("Яблоко", "Зелёное", 0.5));
    }

    @Test
    void packedWeightedProductCalculatesNetAndGrossWeight() {
        WeightedProduct rice = new WeightedProduct("Рис", "Длиннозёрный");
        Packaging bag = new Packaging("Пакет", 0.125);
        PackedWeightedProduct packedRice = new PackedWeightedProduct(rice, 2.0, bag);

        assertEquals(rice, packedRice.getProduct());
        assertEquals(bag, packedRice.getPackaging());
        assertEquals(2.0, packedRice.getWeight(), EPS);

        PackedProduct packed = packedRice;
        assertEquals("Рис", packed.getName());
        assertEquals(2.0, packed.getNetWeight(), EPS);
        assertEquals(2.125, packed.getGrossWeight(), EPS);
    }

    @Test
    void packedWeightedProductEqualityUsesProductWeightAndPackaging() {
        PackedWeightedProduct packedRice = createPackedRice();
        WeightedProduct rice = packedRice.getProduct();
        Packaging bag = packedRice.getPackaging();

        assertEqualWithSameHash(packedRice, createPackedRice());
        assertNotEquals(packedRice, new PackedWeightedProduct(rice, 3.0, bag));
        assertNotEquals(packedRice, new PackedWeightedProduct(
                new WeightedProduct("Гречка", "Крупа"), 2.0, bag));
        assertNotEquals(packedRice, new PackedWeightedProduct(
                rice, 2.0, new Packaging("Пакет", 0.25)));
    }

    @Test
    void packedPieceProductMultipliesWeightByQuantity() {
        PieceProduct apple = new PieceProduct("Яблоко", "Зелёное", 0.25);
        Packaging box = new Packaging("Коробка для яблок", 0.125);
        PackedPieceProduct packedApples = new PackedPieceProduct(apple, 4, box);

        assertEquals(apple, packedApples.getProduct());
        assertEquals(box, packedApples.getPackaging());
        assertEquals(4, packedApples.getQuantity());
        assertEquals("Яблоко", packedApples.getName());
        assertEquals(1.0, packedApples.getNetWeight(), EPS);
        assertEquals(1.125, packedApples.getGrossWeight(), EPS);
    }

    @Test
    void packedPieceProductEqualityUsesProductQuantityAndPackaging() {
        PackedPieceProduct packedApples = createPackedApples();
        PieceProduct apple = packedApples.getProduct();
        Packaging box = packedApples.getPackaging();

        assertEqualWithSameHash(packedApples, createPackedApples());
        assertNotEquals(packedApples, new PackedPieceProduct(apple, 3, box));
        assertNotEquals(packedApples, new PackedPieceProduct(
                new PieceProduct("Яблоко", "Зелёное", 0.5), 4, box));
        assertNotEquals(packedApples, new PackedPieceProduct(
                apple, 4, new Packaging("Коробка для яблок", 0.25)));
    }

    @Test
    void nestedSetCountsInnerPackagingInNetWeight() {
        PackedProductSet foodSet = createFoodSet();
        Packaging giftBox = new Packaging("Подарочная коробка", 0.5);
        PackedProductSet giftSet = new PackedProductSet("Подарок", giftBox, foodSet);

        assertEquals("Подарок", giftSet.getName());
        assertEquals(giftBox, giftSet.getPackaging());
        assertArrayEquals(new PackedProduct[]{foodSet}, giftSet.getProducts());

        assertEquals(3.25, foodSet.getNetWeight(), EPS);
        assertEquals(3.5, foodSet.getGrossWeight(), EPS);
        assertEquals(3.5, giftSet.getNetWeight(), EPS);
        assertEquals(4.0, giftSet.getGrossWeight(), EPS);
    }

    @Test
    void setEqualityUsesNamePackagingAndProductOrder() {
        PackedProductSet foodSet = createFoodSet();
        Packaging box = foodSet.getPackaging();
        PackedWeightedProduct rice = createPackedRice();
        PackedPieceProduct apples = createPackedApples();

        assertEqualWithSameHash(foodSet, createFoodSet());
        assertNotEquals(foodSet, new PackedProductSet("Другой набор", box, rice, apples));
        assertNotEquals(foodSet, new PackedProductSet(
                "Продукты", new Packaging("Коробка набора", 0.5), rice, apples));
        assertNotEquals(foodSet, new PackedProductSet("Продукты", box, rice));
        assertNotEquals(foodSet, new PackedProductSet("Продукты", box, apples, rice));
    }

    @Test
    void setCopiesArrayOnInputAndOutput() {
        PackedWeightedProduct rice = createPackedRice();
        PackedPieceProduct apples = createPackedApples();
        PackedProduct[] source = {rice};
        PackedProductSet set = new PackedProductSet(
                "Продукты", new Packaging("Коробка", 0.25), source);

        source[0] = apples;
        assertSame(rice, set.getProducts()[0], "Конструктор должен скопировать массив");

        PackedProduct[] returned = set.getProducts();
        returned[0] = apples;
        assertSame(rice, set.getProducts()[0], "Геттер должен вернуть копию массива");
    }

    @Test
    void batchSumsGrossWeightsAndSupportsEmptyBatch() {
        PackedWeightedProduct rice = createPackedRice();
        PackedProductSet giftSet = new PackedProductSet(
                "Подарок", new Packaging("Подарочная коробка", 0.5), createFoodSet());
        ProductBatch batch = new ProductBatch("Утренняя поставка", rice, giftSet);
        ProductBatch emptyBatch = new ProductBatch("Пустая поставка");

        assertEquals("Утренняя поставка", batch.getDescription());
        assertArrayEquals(new PackedProduct[]{rice, giftSet}, batch.getProducts());
        assertEquals(6.125, batch.getWeight(), EPS);

        assertEquals(0, emptyBatch.getProducts().length);
        assertEquals(0.0, emptyBatch.getWeight(), EPS);
    }

    @Test
    void batchEqualityUsesDescriptionAndProductOrder() {
        PackedWeightedProduct rice = createPackedRice();
        PackedPieceProduct apples = createPackedApples();
        ProductBatch batch = new ProductBatch("Поставка", rice, apples);

        assertEqualWithSameHash(batch, new ProductBatch(
                "Поставка", createPackedRice(), createPackedApples()));
        assertNotEquals(batch, new ProductBatch("Другая поставка", rice, apples));
        assertNotEquals(batch, new ProductBatch("Поставка", rice));
        assertNotEquals(batch, new ProductBatch("Поставка", apples, rice));
    }

    @Test
    void batchCopiesArrayOnInputAndOutput() {
        PackedWeightedProduct rice = createPackedRice();
        PackedPieceProduct apples = createPackedApples();
        PackedProduct[] source = {rice};
        ProductBatch batch = new ProductBatch("Поставка", source);

        source[0] = apples;
        assertSame(rice, batch.getProducts()[0], "Конструктор должен скопировать массив");

        PackedProduct[] returned = batch.getProducts();
        returned[0] = apples;
        assertSame(rice, batch.getProducts()[0], "Геттер должен вернуть копию массива");
    }

    private static PackedWeightedProduct createPackedRice() {
        WeightedProduct rice = new WeightedProduct("Рис", "Длиннозёрный");
        return new PackedWeightedProduct(rice, 2.0, new Packaging("Пакет", 0.125));
    }

    private static PackedPieceProduct createPackedApples() {
        PieceProduct apple = new PieceProduct("Яблоко", "Зелёное", 0.25);
        return new PackedPieceProduct(apple, 4, new Packaging("Коробка для яблок", 0.125));
    }

    private static PackedProductSet createFoodSet() {
        return new PackedProductSet(
                "Продукты",
                new Packaging("Коробка набора", 0.25),
                createPackedRice(),
                createPackedApples()
        );
    }

    private static void assertEqualWithSameHash(Object first, Object second) {
        assertEquals(first, second, "Объекты с одинаковыми данными должны быть равны");
        assertEquals(second, first, "Равенство должно работать в обе стороны");
        assertEquals(first.hashCode(), second.hashCode(), "Хеши равных объектов должны совпадать");
    }
}
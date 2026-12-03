package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProductServiceTest {

    @Test
    void countByFilterChecksOnlyTopLevelNames() {
        PackedProductSet hiddenRice = new PackedProductSet(
                "Крупы", new Packaging("Коробка", 0.25), packedRice("Рис бурый"));
        PackedProductSet namedSet = new PackedProductSet(
                "Рисовый набор", new Packaging("Коробка", 0.25), packedApple());
        ProductBatch batch = new ProductBatch(
                "Поставка", packedRice("Рис белый"), hiddenRice, namedSet);

        assertEquals(2, ProductService.countByFilter(batch, new BeginStringFilter("Рис")));
    }

    @Test
    void deepFilterFindsNestedProductsAndCountsSetOnce() {
        PackedProductSet grains = new PackedProductSet(
                "Крупы", new Packaging("Коробка", 0.25),
                packedApple(), packedRice("Рис белый"), packedRice("Рис бурый"));
        PackedProductSet gift = new PackedProductSet(
                "Подарок", new Packaging("Коробка", 0.5), grains);
        ProductBatch batch = new ProductBatch(
                "Поставка", gift, packedApple(), packedRice("Рис красный"));

        Filter filter = new BeginStringFilter("Рис");

        assertEquals(1, ProductService.countByFilter(batch, filter));
        assertEquals(2, ProductService.countByFilterDeep(batch, filter));
    }

    @Test
    void deepFilterChecksContentsOfNamedSet() {
        PackedProductSet set = new PackedProductSet(
                "Рисовый набор", new Packaging("Коробка", 0.25), packedApple());
        ProductBatch batch = new ProductBatch("Поставка", set);
        Filter filter = new BeginStringFilter("Рис");

        assertEquals(1, ProductService.countByFilter(batch, filter));
        assertEquals(0, ProductService.countByFilterDeep(batch, filter));
    }

    @Test
    void allWeightedAcceptsBatchWithOnlyWeightedProducts() {
        ProductBatch batch = new ProductBatch(
                "Поставка", packedRice("Рис белый"), packedRice("Рис бурый"));

        assertTrue(ProductService.checkAllWeighted(batch));
    }

    @Test
    void allWeightedRejectsPieceProductAfterWeightedProduct() {
        ProductBatch batch = new ProductBatch(
                "Поставка", packedRice("Рис"), packedApple());

        assertFalse(ProductService.checkAllWeighted(batch));
    }

    @Test
    void allWeightedRejectsSetEvenWithWeightedContents() {
        PackedProductSet set = new PackedProductSet(
                "Крупы", new Packaging("Коробка", 0.25), packedRice("Рис"));
        ProductBatch batch = new ProductBatch("Поставка", set);

        assertFalse(ProductService.checkAllWeighted(batch));
    }

    @Test
    void emptyBatchHasNoMatchesAndNoNonWeightedProducts() {
        ProductBatch batch = new ProductBatch("Пустая поставка");
        Filter filter = new ContainsStringFilter("Рис");

        assertEquals(0, ProductService.countByFilter(batch, filter));
        assertEquals(0, ProductService.countByFilterDeep(batch, filter));
        assertTrue(ProductService.checkAllWeighted(batch));
    }

    private static PackedWeightedProduct packedRice(String name) {
        WeightedProduct rice = new WeightedProduct(name, "Крупа");
        return new PackedWeightedProduct(rice, 2.0, new Packaging("Пакет", 0.125));
    }

    private static PackedPieceProduct packedApple() {
        PieceProduct apple = new PieceProduct("Яблоко", "Зелёное", 0.25);
        return new PackedPieceProduct(apple, 4, new Packaging("Коробка", 0.125));
    }
}
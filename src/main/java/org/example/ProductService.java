package org.example;

public class ProductService {

    public static int countByFilter(ProductBatch batch, Filter filter) {
        int count = 0;

        for (PackedProduct product : batch.getProducts()) {
            if (filter.apply(product.getName())) {
                count++;
            }
        }
        return count;
    }

    public static int countByFilterDeep(ProductBatch batch, Filter filter) {
        int count = 0;

        for (PackedProduct product : batch.getProducts()) {
            if (matchesDeep(product, filter)) {
                count++;
            }
        }
        return count;
    }

    private static boolean matchesDeep(PackedProduct product, Filter filter) {
        if (product instanceof PackedProductSet) {
            PackedProductSet set = (PackedProductSet) product;

            for (PackedProduct item : set.getProducts()) {
                if (matchesDeep(item, filter)) {
                    return true;
                }
            }
            return false;
        }
        return filter.apply(product.getName());
    }

    public static boolean checkAllWeighted(ProductBatch batch) {
        for (PackedProduct product : batch.getProducts()) {
            if (!(product instanceof PackedWeightedProduct)) {
                return false;
            }
        }
        return true;
    }
}

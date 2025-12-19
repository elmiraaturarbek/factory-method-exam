package factory;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class ProductFactory {

    private static final Map<String, Supplier<Product>> registry = new HashMap<>();


    public static void registerProduct(String type, Supplier<Product> supplier) {
        registry.put(type.toUpperCase(), supplier);
    }


    public static Product createProduct(String type) {
        Supplier<Product> supplier = registry.get(type.toUpperCase());

        if (supplier == null) {
            throw new IllegalArgumentException(
                    "Мұндай өнім түрі қолдау таппайды: " + type
            );
        }
        return supplier.get();
    }
}

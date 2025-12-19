package factory;

public class ProductC implements Product {

    static {
        ProductFactory.registerProduct("C", ProductC::new);
    }

    @Override
    public void use() {
        System.out.println("Product C қолданылды");
    }
}

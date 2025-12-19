package factory;

public class ProductA implements Product {

    static {
        ProductFactory.registerProduct("A", ProductA::new);
    }

    @Override
    public void use() {
        System.out.println("Product A қолданылды");
    }
}

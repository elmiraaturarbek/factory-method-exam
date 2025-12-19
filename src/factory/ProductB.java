package factory;

public class ProductB implements Product {

    static {
        ProductFactory.registerProduct("B", ProductB::new);
    }

    @Override
    public void use() {
        System.out.println("Product B қолданылды");
    }
}

package factory;

public class Main {

    public static void main(String[] args) {


        new ProductA();
        new ProductB();
        new ProductC();

        Product p1 = ProductFactory.createProduct("A");
        p1.use();

        Product p2 = ProductFactory.createProduct("B");
        p2.use();

        Product p3 = ProductFactory.createProduct("C");
        p3.use();


        Product p4 = ProductFactory.createProduct("D");
        p4.use();
    }
}

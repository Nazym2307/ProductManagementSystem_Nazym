public class Main {
    public static void main(String[] args) {

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");

        Product[] products = new Product[5];


        products[0] = new Product();
        products[0].setName("Drawing Tablet");
        products[0].setCategory("Technology");
        products[0].setPrice(85000.0);


        products[1] = new Product("Desk Lamp", "Home", 12500.0);


        products[2] = new Product();
        products[2].setName("Water Bottle");
        products[2].setCategory("Accessories");
        products[2].setPrice(6500.0);


        products[3] = new Product("Wireless Mouse", "Electronics", 14500.0);


        products[4] = new Product("Travel Bag", "Travel", 27000.0);

        System.out.println();

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}
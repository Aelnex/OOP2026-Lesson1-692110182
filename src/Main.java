// Task 6
public class Main {
    public static void main(String[] args) {
        // Task 6: create book
        Book book = new Book("978-0001", "Java Basics", "Suda", 2024);

        // Task 6: create shop and products
        Shop shop = new Shop("Campus Store");
        Product p1 = new Product("P001", "Notebook", 59.5, 20, "Stationery");
        Product p2 = new Product("P002", "Pen", 15.0, 50, "Stationery");
        Product p3 = new Product("P003", "Bag", 250.0, 2, "Accessories");

        // Task 6: add products to shop
        shop.addProduct(p1);
        shop.addProduct(p2);
        shop.addProduct(p3);

        // Task 6: print output
        book.printInfo();
        p1.printInfo();
        shop.printSummary();
    }
}

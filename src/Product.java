// Task 3
public class Product {
    // Task 3: fields
    String code;
    String name;
    double price;
    int stock;
    String category;

    // Task 4: constructors
    Product(String code, String name, double price, int stock, String category) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    Product(String code, String name, double price) {
        this(code, name, price, 0, "General");
    }

    Product() {
        this("P000", "Unnamed", 0.0);
    }

    // Task 3: methods
    void printInfo() {
        System.out.println(code + " " + name + " - " + price + " THB (stock: " + stock + ")");
    }

    boolean isInStock() {
        return stock > 0;
    }

    void sell(int quantity) {
        if (quantity > 0 && quantity <= stock) {
            stock -= quantity;
        }
    }

    double totalValue() {
        return price * stock;
    }
}

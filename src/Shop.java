// Task 5
public class Shop {
    // Task 5: fields
    String name;
    Product[] items;
    int count;

    // Task 5: constructor
    Shop(String name) {
        this.name = name;
        this.items = new Product[5];
        this.count = 0;
    }

    // Task 5: add product
    boolean addProduct(Product p) {
        if (count == items.length) {
            return false;
        }
        items[count] = p;
        count++;
        return true;
    }

    // Task 5: total stock value
    double totalStockValue() {
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum = sum + items[i].totalValue();
        }
        return sum;
    }

    // Task 5: find product by code
    Product findByCode(String code) {
        for (int i = 0; i < count; i++) {
            if (items[i].code.equals(code)) {
                return items[i];
            }
        }
        return null;
    }

    // Task 5: print all products
    void printAll() {
        for (int i = 0; i < count; i++) {
            items[i].printInfo();
        }
    }

    // Task 5: print summary
    void printSummary() {
        System.out.println("Shop: " + name + " (" + count + " products)");
        System.out.println("Total stock value: " + totalStockValue() + " THB");
    }
}

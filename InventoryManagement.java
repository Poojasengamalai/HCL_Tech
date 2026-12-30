import java.util.*;

interface Inventory{
    void addProduct(String name);
    void removeProduct(String name) throws ProductNotFoundException;
    void displayProduct();
}

class ProductNotFoundException extends Exception {
    ProductNotFoundException(String msg) {
        super(msg);
    }
}

class InventoryManager implements Inventory {

    ArrayList<String> products = new ArrayList<>();

    public void addProduct(String name) {
        products.add(name);
        System.out.println(name + " added successfully");
    }

    public void removeProduct(String name) throws ProductNotFoundException {
        if (products.contains(name)) {
            products.remove(name);
            System.out.println(name + " removed successfully");
        } else {
            throw new ProductNotFoundException("Product not found!");
        }
    }

    public void displayProducts() {
        System.out.println("Inventory: " + products);
    }

    @Override
    public void displayProduct() {
        throw new UnsupportedOperationException("Unimplemented method 'displayProduct'");
    }
}

public class InventoryManagement {
    public static void main(String[] args) {

        InventoryManager obj = new InventoryManager();

        obj.addProduct("Laptop");
        obj.addProduct("Mobile");
        obj.addProduct("Keyboard");

        obj.displayProducts();

        try {
            obj.removeProduct("Mobile");
            obj.removeProduct("Tablet");
        } 
        catch (ProductNotFoundException e) {
            System.out.println(e.getMessage());
        }

        obj.displayProducts();
    }
}

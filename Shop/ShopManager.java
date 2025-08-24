import java.util.*;

public class ShopManager {
    private Map<Integer, Product> catalog = new HashMap<>();

    public void addProduct(Product product) {
        catalog.put(product.getId(), product);
    }

    public Product getProduct(int id) {
        return catalog.get(id);
    }

    public Collection<Product> getAllProducts() {
        return catalog.values();
    }

    public boolean isAvailable(int id, int quantity) {
        Product p = catalog.get(id);
        return p != null && p.getStock() >= quantity;
    }

    public void reduceStock(int id, int quantity) {
        Product p = catalog.get(id);
        p.setStock(p.getStock() - quantity);
    }
}
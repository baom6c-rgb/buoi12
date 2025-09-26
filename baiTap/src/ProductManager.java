import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ProductManager {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void editProduct(int id, String newName, double newPrice) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setName(newName);
                p.setPrice(newPrice);
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm có id = " + id);
    }

    public void deleteProduct(int id) {
        products.removeIf(p -> p.getId() == id);
    }

    public void displayProducts() {
        for (Product p : products) {
            System.out.println(p);
        }
    }

    public void searchProductByName(String name) {
        boolean found = false;
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(name)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy sản phẩm tên: " + name);
        }
    }

    public void sortByPriceAsc() {
        Collections.sort(products, Comparator.comparingDouble(Product::getPrice));
    }

    public void sortByPriceDesc() {
        Collections.sort(products, (p1, p2) -> Double.compare(p2.getPrice(), p1.getPrice()));
    }
}

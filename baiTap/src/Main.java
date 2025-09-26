public class Main {
    public static void main(String[] args) {
        ProductManager manager = new ProductManager();

        manager.addProduct(new Product(1, "Laptop", 1500));
        manager.addProduct(new Product(2, "Phone", 800));
        manager.addProduct(new Product(3, "Tablet", 600));

        System.out.println("Danh sách sản phẩm ban đầu:");
        manager.displayProducts();

        manager.editProduct(2, "Smartphone", 900);
        System.out.println("\nDanh sách sau khi sửa sản phẩm id=2:");
        manager.displayProducts();

        manager.deleteProduct(3);
        System.out.println("\nDanh sách sau khi xóa sản phẩm id=3:");
        manager.displayProducts();

        System.out.println("\nTìm sản phẩm tên Smartphone:");
        manager.searchProductByName("Smartphone");

        System.out.println("\nTìm sản phẩm tên PC:");
        manager.searchProductByName("PC");

        manager.sortByPriceAsc();
        System.out.println("\nDanh sách sau khi sắp xếp tăng dần theo giá:");
        manager.displayProducts();

        manager.sortByPriceDesc();
        System.out.println("\nDanh sách sau khi sắp xếp giảm dần theo giá:");
        manager.displayProducts();
    }
}

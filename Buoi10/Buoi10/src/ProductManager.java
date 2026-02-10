import java.util.ArrayList;

public class ProductManager {
    ArrayList<Product> products = new ArrayList<>();

    public void add(Product product) {
        products.add(product);
    }

    public void update(int id, String name, int quantity, int price) {
        for(Product s: products) {
            if(s.getID() == id) {
                s.setName(name);
                s.setQuantity(quantity);
                s.setPrice(price);
            }
        }
        System.out.println("Không tìm thấy sản phẩm có id" + id);
    }

    public void getAll() {
        for(Product s:products) {
            System.out.println(s);
        }
    }

    public void remove(int id) {
        for(int i = 0; i<products.size(); i++) {
            if(products.get(i).getID()==id) {
                products.remove(i);
                return;
            }
        }
    }

    public void findByID(int id) {
        for(Product s:products) {
            if(s.getID()==id) {
                System.out.println(s);
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm");
    }

    public void findByKeyword(String keyword) {
        for(Product s:products) {
            if(s.getName().contains(keyword)) {
                System.out.println(s);
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm");
    }

    public void findByPriceRange(double minPrice, double maxPrice) {

        for(Product product:products) {
            if(product.getPrice() >= minPrice && product.getPrice() <= maxPrice) {
                System.out.println(product);
                return;
            }
        }

        System.out.println("Không tìm thấy sản phẩm trong khoảng giá");
    }

    public void findByMaxPrice() {
        Product maxProduct = products.getFirst();
        for(Product product:products) {
            if(product.getPrice() >= maxProduct.getPrice()) {
                maxProduct = product;
            }
        }

        System.out.println(maxProduct);
    }

    public void findByMinPrice() {
        Product minProduct = products.getFirst();
        for(Product product:products) {
            if(product.getPrice() <= minProduct.getPrice()) {
                minProduct = product;
            }
        }

        System.out.println(minProduct);
    }



}

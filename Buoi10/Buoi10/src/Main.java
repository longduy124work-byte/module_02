import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Product apple = new Product(1, "Apple", 1, 90.000);
        Product banana = new Product(2, "Banana", 1, 20.000);
        Product orange = new Product(3, "Orange", 2, 30.000);

        ProductManager manager = new ProductManager();
        manager.add(apple);
        manager.add(banana);
        manager.add(orange);
//        manager.remove(1);
//        manager.getAll();
//        manager.findByID(4);
//        manager.findByKeyword("Ba");
//        manager.findByPriceRange(50.000,70.000);
        manager.findByMaxPrice();
        manager.findByMinPrice();



    }
}
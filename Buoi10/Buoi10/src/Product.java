public class Product {
     private int id;
     private String name;
     private int quantity;
     private double price;

     public Product() {}

    public Product(int id, String name, int quantity, double price) {
         this.id = id;
         this.name = name;
         this.quantity = quantity;
         this.price = price;
    }

    public int getID() {
         return this.id;
    }

    public void setID(int id) {
         this.id = id;
    }

    public String getName() {
         return this.name;
    }

    public void setName(String name) {
         this.name = name;
    }

    public int getQuantity() {
         return this.quantity;
    }

    public void setQuantity(int quantity) {
         this.quantity = quantity;
    }

    public double getPrice() {
         return this.price;
    }

    public void setPrice(int price) {
         this.price = price;
    }

    @Override
    public String toString() {
         return "ID:" + this.id + " - " + "Name:" + this.name + " - " +  "Quantity:" + this.quantity +" - "+ "Price:" + this.price;
    }

}

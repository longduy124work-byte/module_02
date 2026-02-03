public class Rectangle {
    //Khai báo thuộc tính
    int height;
    int width;

    //Hàm khởi tạo
    public Rectangle(int heightInput, int widthInput) {
        this.height = heightInput;
        this.width = widthInput;
    }

    //Khai báo phương thức
    public void calArea() {
        int area = this.height * this.width;
        System.out.println("Chiều dài là: " + this.height);
        System.out.println("Chiều rộng là: " + this.width);
        System.out.println("Diện tích hình chữ nhật là: " + area);
    }

    public void calPerimeter() {
        int perimeter = (this.height + this.width)*2;
        System.out.println("Chiều dài là: " + this.height);
        System.out.println("Chiều rộng là: " + this.width);
        System.out.println("Chu vi hình chữ nhật là: " + perimeter);
    }

    public static void main(String[] args) {
        // tạo ra 1 đối tượng từ lớp Rectangle
        Rectangle rec1 = new Rectangle(30, 20);
        rec1.height = 50;
        rec1.calPerimeter();
    }
}


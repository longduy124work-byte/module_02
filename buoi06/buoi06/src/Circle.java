import static java.lang.Math.PI;

public class Circle {
    private int radius;
    private String color;

    public Circle() {

    }

    public Circle(int radius, String color) {
        this.radius = radius;
        this.color = color;
    }

    public int getRadius() {
        return radius;
    }

    public String color() {
        return color;
    }

    public double getArea() {
        return  radius*radius*PI; // (int) gọi là ép kiểu, vì vốn dĩ phép toán này trả ra double
    }

    @Override
    public String toString() {
        return getClass().getName() + "[radius = " + this.radius + ", area = " + this.getArea() ;
    }
}

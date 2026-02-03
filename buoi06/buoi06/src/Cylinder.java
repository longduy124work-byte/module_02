public class Cylinder extends Circle {
    private int height;

    public Cylinder() {

    }
    public Cylinder(int radius, String color, int height) {
        super(radius, color);
        this.height = height;
    }

   // Không cần khai lại getRadius() và getColor(), auto dùng lại được

    @Override
    public double getArea() {
        double baseArea = super.getArea(); //diện tích đáy
        int lateralArea = 2*super.getRadius()*height;
        return 2*baseArea + lateralArea;
    }

}

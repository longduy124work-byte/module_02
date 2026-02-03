public class Circle {
    public static void main(String[] args) {
        TestCircle circle1 = new TestCircle();
        System.out.println(circle1.getRadius());
    }

    public static class TestCircle { //java không cho 2 class trùng tên
        private double radius;
        private String color;

        public TestCircle() {
            this.radius = 1.0;
            this.color = "red";
        }

        public TestCircle(double radius, String color) {
            this.radius = radius;
            this.color = color;
        }

        public double getArea() {
            return radius * radius;
        }

        public double getRadius() {
            return radius;
        }
    }
}





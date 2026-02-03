import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        Circle circle1 = new Circle(5,"red");
//        System.out.println(circle1);
//
//        Cylinder c = new Cylinder(4, "green", 6);
//        System.out.println(c);

//        Point point1 = new Point(1.2f,7.2f);
//        point1.setXY(3.8f,8.9f);
        MovablePoint point2 = new MovablePoint(9f,9.8f,9.9f,5.7f);
        point2.move().move();
        System.out.println(point2);
    }
}
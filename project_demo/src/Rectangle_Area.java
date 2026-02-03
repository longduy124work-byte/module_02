import java.util.Locale;
import java.util.Scanner;

public class Rectangle_Area {
    public static void main(String[] args) {
        float width;
        float height;
        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US);
        System.out.println("Nhập chiều dài: ");
        height = input.nextFloat(); // Nhập chiều dài
        System.out.println("Nhập chiều rộng: ");
        width = input.nextFloat(); // Nhập chiều rộng

        float area = width * height;
        System.out.println("Diện tích hình chữ nhật là " + area);
    }
}

import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        //psvm + tab: code khởi tạo chương trình
        // main + tab: code khởi tạo chương trình
        // sout + tab: print

        // Kiểu hỗ trợ cho nhập xuất dữ liệu
        Scanner input = new Scanner(System.in); // System.in: Đại diện cho dữ liệu lấy từ bàn phím;
        System.out.println("Vui long nhap ten: ");
        String fullName = input.nextLine(); //phương thức của đối tượng input cho phép nhập chuỗi
        System.out.println("Full Name: " + fullName);
        System.out.println("Tuổi của bạn là: ");
        int age = input.nextInt(); // phương thức nextInt cho phép nhập số






    }
}

import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {

//        // Bài 2:
//        Scanner input = new Scanner(System.in);
//        System.out.println("Vui lòng nhập tuổi: ");
//        int age = input.nextInt();
//        if(age<16) {
//            System.out.println("Không đủ tuổi vào lớp 10");
//        } else {
//            System.out.println("Đủ tuổi vào lớp 10");
//        }

//        // Bài 3:
//        Scanner input = new Scanner(System.in);
//        System.out.println("Nhập số cần kiểm tra: ");
//        int num = input.nextInt();
//        if(num<0) {
//            System.out.println("Số nhỏ hơn 0");
//        } else {
//            System.out.println("Số lớn hơn 0");
//        }

        // Bài 4
        Scanner input = new Scanner(System.in);
        System.out.println("Nhập số đầu tiên: ");
        int num1 = input.nextInt();
        System.out.println("Nhập số thứ 2 ");
        int num2 = input.nextInt();
        System.out.println("Nhập số thứ 3: ");
        int num3 = input.nextInt();
        int maxNum = num1;
        if(num2>maxNum) {
            maxNum = num2;
        }
        if(num3>maxNum) {
            maxNum = num3;
        }

        System.out.println("Số lớn nhất là: " + maxNum);

    }
}

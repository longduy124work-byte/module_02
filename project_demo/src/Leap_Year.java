import java.util.Scanner;

public class Leap_Year {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Nhập năm: ");
        int year = input.nextInt();
        if(year % 4 == 0) {
            if(year % 100 == 0) {
                if(year % 400 == 0) {
                    System.out.printf("%d is a leap year", year); //printf để in ra với biến
                } else {
                    System.out.println("Không phải năm nhuận");
                }
            } else {
                System.out.println("Năm nhuận");
            }
        } else {
            System.out.println("Không phải năm nhuận");
        }
    }
}

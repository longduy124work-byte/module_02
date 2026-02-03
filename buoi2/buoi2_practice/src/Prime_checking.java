import java.util.Scanner;

public class Prime_checking {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Nhập số: ");
        int number = input.nextInt();
        boolean isPrime = true;

        if(number == 1 || number == 0) {
            System.out.println("Đây không phải là số nguyên tố");
        } else {
            for(int i = 2; i <= Math.sqrt(number); i++) {
                if(number % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if(isPrime) {
                System.out.printf("%d là số nguyên tố", number);
            } else {
                System.out.printf("%d đây không phải là số nguyên tố", number);
            }
        }
    }
}

import java.util.Scanner;

public class Menu_Draw {
    public static void main(String[] args) {
        System.out.println("Menu");
        System.out.println("1. Draw the triangle 1");
        System.out.println("2. Draw the square");
        System.out.println("3. Draw the rectangle");
        System.out.println("4. Draw the triangle 2 ");
        System.out.println("5. Draw the isosceles triangle");
        System.out.println("0. Exit");
        Scanner input = new Scanner(System.in);
        int choice = -1;
        System.out.println("Enter your choice: ");
        choice = input.nextInt();

        //Vẽ tam giác
        if(choice == 1) {
            for(int i = 0; i < 5; i++) {
                for(int j = 0; j <= i; j++) {
                    System.out.print("*"); // println sẽ xuống dòng sau khi in
                }
                System.out.println();
            }
        } else if(choice == 2) {
            for(int i = 0; i < 4; i++ ) {
                for(int j = 0; j < 10; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        } else if(choice == 3) {
            for(int i = 0; i < 7; i++ ) {
                for(int j = 0; j < 7; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        } else if(choice == 4) {
            for(int i = 0; i < 5; i++) {
                for(int j = 5; j > i; j--) {
                    System.out.print("*");
                }
                System.out.println();
            }
        } else if(choice == 5) {
            int height = 5;
            for(int i = 1; i <= height; i++) {
                for(int j = 1; j <= height-i; j++ ) {
                    System.out.print(".");
                }

                for(int k = 1; k <= 2*i -1; k++ ) {
                    System.out.print("*");
                }
                System.out.println();
            }
        } else {
            System.out.println("End");
        }

    }
}

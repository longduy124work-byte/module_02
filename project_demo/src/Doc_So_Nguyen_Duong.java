import java.util.Scanner;

public class Doc_So_Nguyen_Duong {
    public static void main(String[] args) {
        //Nhập số
        Scanner input = new Scanner(System.in);
        System.out.println("Nhập số: ");
        int number = input.nextInt();

        // Đọc số có 1 chữ số
        if (number > 0 && number < 10) {
            switch (number) {
                case 1:
                    System.out.println("one");
                    break;
                case 2:
                    System.out.println("two");
                    break;
                case 3:
                    System.out.println("three");
                    break;
                case 4:
                    System.out.println("four");
                    break;
                case 5:
                    System.out.println("five");
                    break;
                case 6:
                    System.out.println("six");
                    break;
                case 7:
                    System.out.println("seven");
                    break;
                case 8:
                    System.out.println("eight");
                    break;
                case 9:
                    System.out.println("nine");
                    break;
            }
        }

        // Đọc số có 2 chữ số (từ 10 đến 19)
        else if (number >= 10 && number < 20) {
            int unitDigit = number % 10;

            switch (unitDigit) {
                case 0:
                    System.out.println("ten");
                    break;
                case 1:
                    System.out.println("eleven");
                    break;
                case 2:
                    System.out.println("twelve");
                    break;
                case 3:
                    System.out.println("thirteen");
                    break;
                case 4:
                    System.out.println("fourteen");
                    break;
                case 5:
                    System.out.println("fifteen");
                    break;
                case 6:
                    System.out.println("sixteen");
                    break;
                case 7:
                    System.out.println("seventeen");
                    break;
                case 8:
                    System.out.println("eighteen");
                    break;
                case 9:
                    System.out.println("nineteen");
                    break;
            }
        }
        // Đọc số từ 20 đến 99
        else if (number >= 20 && number < 100) {
            int tenDigit = number / 10;
            int unitDigit = number % 10;
            String result = "";

            switch (tenDigit) {
                case 2:
                    result = "twenty";
                    break;
                case 3:
                    result = "thirty";
                    break;
                case 4:
                    result = "forty";
                    break;
                case 5:
                    result = "fifty";
                    break;
                case 6:
                    result = "sixty";
                    break;
                case 7:
                    result = "seventy";
                    break;
                case 8:
                    result = "eighty";
                    break;
                case 9:
                    result = "ninety";
                    break;
            }

            if (unitDigit != 0) {
                result += "";
                switch (unitDigit) {
                    case 1:
                        result += " one";
                        break;
                    case 2:
                        result += " two";
                        break;
                    case 3:
                        result += " three";
                        break;
                    case 4:
                        result += " four";
                        break;
                    case 5:
                        result += " five";
                        break;
                    case 6:
                        result += " six";
                        break;
                    case 7:
                        result += " seven";
                        break;
                    case 8:
                        result += " eight";
                        break;
                    case 9:
                        result += " nine";
                        break;

                }
                System.out.println(result);
            }
        }

        // Đọc số từ 100 đến 999
        else if(number >= 100 && number <999) {
            int hundredDigit = number / 100;
            int tenDigit = number / 100;
            int unitDigit = number % 100;
            String result = "";

            switch(hundredDigit) {
                case 1:
                    result = "one hundred";
                    break;
                case 2:
                    result = "two hundred";
                    break;
                case 3:
                    result = "three hundred";
                    break;
                case 4:
                    result = "four hundred";
                    break;
                case 5:
                    result = "five hundred";
                    break;
                case 6:
                    result = "six hundred";
                    break;
                case 7:
                    result = "seven hundred";
                    break;
                case 8:
                    result = "eight hundred";
                    break;
                case 9:
                    result = "nine hundred";
                    break;

            }
            if(tenDigit == 1) {



            }
        }

    }
}

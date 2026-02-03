import java.util.Scanner;

public class SearchElementArr {
    public static void main(String[] args) {
        String[] students = {"Lương Duy Long", "Nguyễn Văn Quang", "Nguyễn Thị Phương Thảo"};
        //nhập từ bàn phím
        Scanner input = new Scanner(System.in);
        System.out.println("Nhập tên học sinh: ");
        String name = input.nextLine();
        boolean found = false;

        for(int i = 0; i<students.length; i++) {
            if(name.equals(students[i])) { //so sánh chuỗi
                System.out.println("Học sinh này có số thứ tự " + (i+1));
                found = true;
                break;
            }
        }

        if(!found) {
            System.out.println("Không tìm thấy");
        }
    }
}

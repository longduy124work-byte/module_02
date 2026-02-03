import java.util.Arrays;

public class Student {
    String name;
    int age;
    int physics = 0;
    int math = 0;
    int chemistry = 0;
    int[] points = {physics, math, chemistry};

    //hàm khởi tạo
    public Student(String nameInput, int ageInput, int physicsInput, int mathInput, int chemistryInput) {
        this.name = nameInput;
        this.age = ageInput;
        this.physics = physicsInput;
        this.math = mathInput;
        this.chemistry = chemistryInput;
        this.points = new int[]{this.physics, this.math, this.chemistry};
    }

    //thay đổi thông tin
    public void changeInfo(String nameInput, int ageInput, int physicsInput, int mathInput, int chemistryInput) {
        System.out.println("Thông tin đã được cập nhật!");
        this.name = nameInput;
        this.age = ageInput;
        this.physics = physicsInput;
        this.math = mathInput;
        this.chemistry = chemistryInput;
        this.points = new int[]{this.physics, this.math, this.chemistry};
        showInfo();
    }

    public void showInfo() {
        System.out.println("Tên: " + this.name);
        System.out.println("Tuổi: " + this.age);
        System.out.println("Điểm: " + Arrays.toString(this.points));
    }

    public double calAvg() {
        return (double) (this.math + this.physics + this.chemistry)/3; //ép kiểu int thành double
    }

    public boolean compareAvg(Student other) {
        return this.calAvg() > other.calAvg();
    }

    public static void main(String[] agrs) {
        Student stu1 = new Student("Long", 23, 10, 10, 10);
        stu1.changeInfo("Long", 24, 10, 9, 8);

        Student stu2 = new Student("Thảo", 22, 10, 9, 9);
        stu2.showInfo();
        stu2.changeInfo("Thảo", 22, 9, 9, 9);
        if(stu1.compareAvg(stu2)) {
            System.out.println("Học sinh có điểm cao hơn là " + stu1.name);
        } else {
            System.out.println("Học sinh có điểm cao hơn là " + stu2.name);
        }
    }
}

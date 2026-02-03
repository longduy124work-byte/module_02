//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();

        Student s1 = new Student(1, "Long", "Male");
        Student s2 = new Student(2, "Phương", "Female");
        Student s3 = new Student(3, "Thảo", "Female");

        manager.add(s1);
        manager.add(s2);
        manager.add(s3);
        manager.updateStudent(3, "Hưng", "Nam");
        manager.deleteStudent(2, "Phương", "Female");
        manager.findById(1);
        manager.findByName("L");
        }
    }
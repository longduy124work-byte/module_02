import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    public void add(Student student) {
        students.add(student);
    }

    public void updateStudent(int id, String newName, String newGender) {
        for(Student s: students) {
            if(s.getId()==id) {
                s.setName(newName);
                s.setGender(newGender);
                return;
            }
        }
        System.out.println("Didn't find student with " + id + " id");
    }

    public void deleteStudent(int id, String currentName, String currentGender) {
        for(int i = 0; i<students.size(); i++) {
            if(students.get(i).getId() == id) {
                students.remove(i);
                return;
            }
        }
        System.out.println("Didn't find student with " + id + "id");
    }

    public void findById(int id) {
        for(Student s: students) {
            if(s.getId()==id) {
                System.out.println(s);
            }
        }

    }

    public Student findByName(String keyword) {
        for(Student s: students) {
            if(s.getName().contains(keyword)) {
                return s;
            }
        }

        return null;
    }

    public void showAll() {
        for(Student s: students) {
            System.out.println(s);
        }
    }
}

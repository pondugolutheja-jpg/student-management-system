import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            student.displayStudent();
        }
    }

    public void searchStudent(int id) {

        for (Student student : students) {

            if (student.id == id) {
                student.displayStudent();
                return;
            }

        }

        System.out.println("Student not found.");
    }

    public void deleteStudent(int id) {

        for (Student student : students) {

            if (student.id == id) {
                students.remove(student);
                System.out.println("Student deleted successfully!");
                return;
            }

        }

        System.out.println("Student not found.");
    }
}
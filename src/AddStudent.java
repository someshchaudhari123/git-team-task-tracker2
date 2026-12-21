
public class AddStudent {

    public static void addStudent(Student student) {
        if (student != null) {
            System.out.println("Student added successfully!");
            System.out.println("ID: " + student.getId());
            System.out.println("Name: " + student.getName());
            System.out.println("Email: " + student.getEmail());
        }
    }
}


public class DeleteStudent {

    public static Student deleteStudent(Student[] students, int deleteId) {

        if (students == null) {
            return null;
        }

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null && students[i].getId() == deleteId) {
                Student deletedStudent = students[i];
                students[i] = null;

                System.out.println("Student deleted successfully!");
                return deletedStudent;
            }
        }

        System.out.println("Student not found!");
        return null;
    }
}

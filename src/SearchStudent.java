
public class SearchStudent {

    public static Student searchStudent(Student[] students, int searchId) {

        if (students == null) {
            return null;
        }

        for (Student student : students) {
            if (student != null && student.getId() == searchId) {
                return student;
            }
        }

        return null;
    }
}

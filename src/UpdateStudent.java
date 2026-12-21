public class UpdateStudent {

    public static void updateStudent(Student student, String newName) {

        if (student != null && newName != null && !newName.trim().isEmpty()) {
            student.setName(newName);
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Invalid student or name.");
        }
    }
}
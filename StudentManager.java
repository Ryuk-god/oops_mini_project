import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentManager {
    private Map<String, Student> studentDb;

    public StudentManager() {
        this.studentDb = new HashMap<>();
    }

    public void addNewStudent(Student student) {
        if (studentDb.containsKey(student.getStudId())) {
            System.out.println("Error: Student with ID " + student.getStudId() + " already exists.");
        } else {
            studentDb.put(student.getStudId(), student);
            System.out.println("Student " + student.getName() + " added successfully.");
        }
    }

    public Student findStudentById(String studId) {
        return studentDb.get(studId);
    }

    public List<Student> findStudentsByName(String name) {
        List<Student> foundStudents = new ArrayList<>();
        for (Student student : studentDb.values()) {
            if (student.getName().equalsIgnoreCase(name)) {
                foundStudents.add(student);
            }
        }
        return foundStudents;
    }

    public void updateStudentDetails(String studId, String newName) {
        Student student = findStudentById(studId);
        if (student != null) {
            student.setName(newName);
            System.out.println("Student's name updated to " + newName + ".");
        } else {
            System.out.println("Student with that ID not found.");
        }
    }

    public void displayReportCard(String studId) {
        Student student = findStudentById(studId);
        if (student == null) {
            System.out.println("Cannot generate report: Student with ID " + studId + " not found.");
            return;
        }

        System.out.println("\n*****************************************");
        System.out.println("        STUDENT REPORT CARD");
        System.out.println("*****************************************");
        System.out.println("  Name: " + student.getName());
        System.out.println("  ID:   " + student.getStudId());
        System.out.println("-----------------------------------------");
        System.out.println("  GRADES");
        Map<String, String> grades = student.getGrades();
        if (grades.isEmpty()) {
            System.out.println("    No grades recorded.");
        } else {
            for (Map.Entry<String, String> entry : grades.entrySet()) {
                System.out.printf("    - Course %-10s: %s\n", entry.getKey(), entry.getValue());
            }
        }
        System.out.println("-----------------------------------------");
        System.out.println("  ATTENDANCE");
        Map<String, String> attendance = student.getAttendance();
        if (attendance.isEmpty()) {
            System.out.println("    No attendance recorded.");
        } else {
            for (Map.Entry<String, String> entry : attendance.entrySet()) {
                System.out.printf("    - Date %-12s: %s\n", entry.getKey(), entry.getValue());
            }
        }
        System.out.println("*****************************************\n");
    }
}


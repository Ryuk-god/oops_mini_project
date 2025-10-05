import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        // Pre-load some data to make the app usable from the start
        Student s1 = new Student("S001", "Priya Sharma");
        s1.enrollInCourse("CS101");
        s1.assignGrade("CS101", "A+");
        s1.markAttendance("2025-10-01", "Present");
        manager.addNewStudent(s1);

        Student s2 = new Student("S002", "Rohan Verma");
        s2.enrollInCourse("CS101");
        s2.assignGrade("CS101", "C+");
        manager.addNewStudent(s2);

        while (true) {
            System.out.println("\n--- Student Management System Menu ---");
            System.out.println("1. Add New Student");
            System.out.println("2. Update Student Details");
            System.out.println("3. Search for a Student");
            System.out.println("4. Manage Courses and Grades");
            System.out.println("5. Mark Attendance");
            System.out.println("6. Generate Report Card");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();
                    manager.addNewStudent(new Student(id, name));
                    break;
                case 2:
                    System.out.print("Enter Student ID to update: ");
                    String updateId = scanner.nextLine();
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    manager.updateStudentDetails(updateId, newName);
                    break;
                case 3:
                    System.out.print("Search by (ID/Name): ");
                    String searchType = scanner.nextLine();
                    if (searchType.equalsIgnoreCase("ID")) {
                        System.out.print("Enter Student ID: ");
                        Student student = manager.findStudentById(scanner.nextLine());
                        System.out.println(student != null ? "Found: " + student : "Student not found.");
                    } else {
                        System.out.print("Enter Student Name: ");
                        List<Student> students = manager.findStudentsByName(scanner.nextLine());
                        if (!students.isEmpty()) {
                            System.out.println("Found students:");
                            students.forEach(System.out::println);
                        } else {
                            System.out.println("No students found with that name.");
                        }
                    }
                    break;
                case 4:
                    System.out.print("Enter Student ID: ");
                    Student courseStudent = manager.findStudentById(scanner.nextLine());
                    if (courseStudent == null) {
                        System.out.println("Student not found.");
                        break;
                    }
                    System.out.print("(E)nroll in course or (A)ssign grade? ");
                    String action = scanner.nextLine();
                    if (action.equalsIgnoreCase("E")) {
                        System.out.print("Enter Course ID: ");
                        courseStudent.enrollInCourse(scanner.nextLine());
                        System.out.println("Enrolled successfully.");
                    } else if (action.equalsIgnoreCase("A")) {
                        System.out.print("Enter Course ID: ");
                        String courseId = scanner.nextLine();
                        System.out.print("Enter Grade: ");
                        String grade = scanner.nextLine();
                        if (!courseStudent.assignGrade(courseId, grade)) {
                            System.out.println("Error: Student not enrolled in that course.");
                        } else {
                             System.out.println("Grade assigned.");
                        }
                    }
                    break;
                case 5:
                    System.out.print("Enter Student ID: ");
                    Student attendStudent = manager.findStudentById(scanner.nextLine());
                    if (attendStudent != null) {
                        System.out.print("Enter Date (YYYY-MM-DD): ");
                        String date = scanner.nextLine();
                        System.out.print("Enter Status (Present/Absent): ");
                        String status = scanner.nextLine();
                        attendStudent.markAttendance(date, status);
                        System.out.println("Attendance marked.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;
                case 6:
                    System.out.print("Enter Student ID for report: ");
                    manager.displayReportCard(scanner.nextLine());
                    break;
                case 7:
                    System.out.println("Exiting program. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        }
    }
}


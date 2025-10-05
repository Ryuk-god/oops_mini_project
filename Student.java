import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Student {
    private String studId;
    private String name;
    private List<String> courses;
    private Map<String, String> grades;
    private Map<String, String> attendance;

    public Student(String studId, String name) {
        this.studId = studId;
        this.name = name;
        this.courses = new ArrayList<>();
        this.grades = new LinkedHashMap<>();
        this.attendance = new LinkedHashMap<>();
    }

    public String getStudId() {
        return studId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void enrollInCourse(String courseId) {
        if (!courses.contains(courseId)) {
            courses.add(courseId);
        }
    }

    public List<String> getCourses() {
        return courses;
    }

    public boolean assignGrade(String courseId, String grade) {
        if (courses.contains(courseId)) {
            grades.put(courseId, grade);
            return true;
        }
        return false;
    }

    public Map<String, String> getGrades() {
        return grades;
    }

    public void markAttendance(String date, String status) {
        attendance.put(date, status);
    }

    public Map<String, String> getAttendance() {
        return attendance;
    }
    
    @Override
    public String toString() {
        return "Student ID: " + studId + ", Name: " + name;
    }
}


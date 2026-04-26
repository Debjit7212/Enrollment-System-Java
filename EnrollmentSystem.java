import java.io.*;
import java.util.*;

public class EnrollmentSystem {
    private HashMap<String, Course> courses = new HashMap<>();
    private final String FILE_NAME = "data.ser";

    public void addCourse(String code, String title, int cap) {
        courses.put(code, new Course(code, title, cap));
    }

    public void showCourses() {
        if (courses.isEmpty()) System.out.println("No courses available.");
        courses.values().forEach(System.out::println);
    }

    public void enroll(String studentName, String code) {
        Course c = courses.get(code);
        if (c != null && c.getEnrolled().size() < c.getCapacity()) {
            c.getEnrolled().add(studentName);
            System.out.println("Success! Enrolled in " + c.getTitle());
        } else {
            System.out.println("Error: Course full or does not exist.");
        }
    }

    public void save() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(courses);
        } catch (IOException e) { System.out.println("Error saving."); }
    }

    public void load() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            courses = (HashMap<String, Course>) ois.readObject();
        } catch (Exception e) { courses = new HashMap<>(); }
    }
}
import java.io.Serializable;
import java.util.ArrayList;

public class Course implements Serializable {
    private String code, title;
    private int capacity;
    private ArrayList<String> enrolledStudents = new ArrayList<>();

    public Course(String code, String title, int capacity) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
    }

    public String getCode() { return code; }
    public String getTitle() { return title; }
    public int getCapacity() { return capacity; }
    public ArrayList<String> getEnrolled() { return enrolledStudents; }

    @Override
    public String toString() {
        return String.format("[%s] %s (%d/%d enrolled)", code, title, enrolledStudents.size(), capacity);
    }
}
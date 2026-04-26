import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EnrollmentSystem system = new EnrollmentSystem();
        system.load(); // Load data on start
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Course System ---\n1. Admin: Add Course\n2. View Courses\n3. Student: Enroll\n4. Exit");
            int choice = sc.nextInt(); sc.nextLine(); 

            if (choice == 1) {
                System.out.print("Code: "); String c = sc.nextLine();
                System.out.print("Title: "); String t = sc.nextLine();
                System.out.print("Capacity: "); int cap = sc.nextInt();
                system.addCourse(c, t, cap);
            } else if (choice == 2) {
                system.showCourses();
            } else if (choice == 3) {
                System.out.print("Your Name: "); String name = sc.nextLine();
                System.out.print("Course Code: "); String code = sc.nextLine();
                system.enroll(name, code);
            } else if (choice == 4) {
                system.save();
                System.out.println("Data saved. Bye!");
                break;
            }
        }
    }
}
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Student {
    private int id;
    private String name;
    
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
    
    public int getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
}

class AttendanceManager {
    private Map<Student, Integer> attendanceRecords;
    
    public AttendanceManager() {
        attendanceRecords = new HashMap<>();
    }
    
    public void addStudent(Student student) {
        attendanceRecords.putIfAbsent(student, 0);
    }
    
    public void markAttendance(int studentId) {
        for (Student s : attendanceRecords.keySet()) {
            if (s.getId() == studentId) {
                attendanceRecords.put(s, attendanceRecords.get(s) + 1);
                System.out.println("Attendance marked for " + s.getName());
                return;
            }
        }
        System.out.println("Student with ID " + studentId + " not found.");
    }
    
    public void displayAttendance() {
        System.out.println("\nAttendance Records:");
        for (Student s : attendanceRecords.keySet()) {
            System.out.println(s.getName() + " (ID: " + s.getId() + ") - Days Present: " + attendanceRecords.get(s));
        }
    }
}

public class Main {
    public static void main(String[] args) {
        AttendanceManager manager = new AttendanceManager();
        
        manager.addStudent(new Student(1, "Alice"));
        manager.addStudent(new Student(2, "Bob"));
        manager.addStudent(new Student(3, "Charlie"));
        
        Scanner scanner = new Scanner(System.in);
        int choice;
        
        do {
            System.out.println("\n1. Mark Attendance");
            System.out.println("2. Display Attendance");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            
            choice = scanner.nextInt();
            
            switch(choice) {
                case 1:
                    System.out.print("Enter Student ID to mark attendance: ");
                    int id = scanner.nextInt();
                    manager.markAttendance(id);
                    break;
                case 2:
                    manager.displayAttendance();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while(choice != 3);
        
        scanner.close();
    }
}

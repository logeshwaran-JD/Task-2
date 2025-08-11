package just;
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private int id;
    private String name;
    private double marks;
    
    
    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
    
   
    public int getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public double getMarks() {
        return marks;
    }
    
   
    public void setId(int id) {
        this.id = id;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setMarks(double marks) {
        this.marks = marks;
    }
    
    // toString method for easy display
    @Override
    public String toString() {
        return String.format("ID: %d, Name: %s, Marks: %.2f", id, name, marks);
    }
}

public class StudentCRUDSystem {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== Student Management System ===");
        
        while (true) {
            displayMenu();
            int choice = getChoice();
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    viewStudentById();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    System.out.println("Thank you for using Student Management System!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            
            System.out.println(); // Empty line for better readability
        }
    }
    
 
    private static void displayMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. View Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }
    
    
    private static int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
  
    private static void addStudent() {
        System.out.println("\n--- Add Student ---");
        
        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            
          
            if (findStudentById(id) != null) {
                System.out.println("Error: Student with ID " + id + " already exists!");
                return;
            }
            
            System.out.print("Enter Student Name: ");
            String name = scanner.nextLine().trim();
            
            if (name.isEmpty()) {
                System.out.println("Error: Name cannot be empty!");
                return;
            }
            
            System.out.print("Enter Student Marks: ");
            double marks = Double.parseDouble(scanner.nextLine());
            
            if (marks < 0 || marks > 100) {
                System.out.println("Error: Marks should be between 0 and 100!");
                return;
            }
            
            Student student = new Student(id, name, marks);
            students.add(student);
            System.out.println("Student added successfully!");
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid numeric values!");
        }
    }
    
   
    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        
        System.out.println("Total Students: " + students.size());
        System.out.println("----------------------------------------");
        
        for (Student student : students) {
            System.out.println(student);
        }
    }
    
    private static void viewStudentById() {
        System.out.println("\n--- View Student by ID ---");
        
        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            
            Student student = findStudentById(id);
            if (student != null) {
                System.out.println("Student found:");
                System.out.println(student);
            } else {
                System.out.println("No student found with ID: " + id);
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid ID!");
        }
    }
    
    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        
        try {
            System.out.print("Enter Student ID to update: ");
            int id = Integer.parseInt(scanner.nextLine());
            
            Student student = findStudentById(id);
            if (student == null) {
                System.out.println("No student found with ID: " + id);
                return;
            }
            
            System.out.println("Current student details:");
            System.out.println(student);
            System.out.println();
            
            System.out.print("Enter new name (or press Enter to keep current): ");
            String newName = scanner.nextLine().trim();
            if (!newName.isEmpty()) {
                student.setName(newName);
            }
            
            System.out.print("Enter new marks (or press Enter to keep current): ");
            String marksInput = scanner.nextLine().trim();
            if (!marksInput.isEmpty()) {
                double newMarks = Double.parseDouble(marksInput);
                if (newMarks >= 0 && newMarks <= 100) {
                    student.setMarks(newMarks);
                } else {
                    System.out.println("Warning: Marks should be between 0 and 100. Keeping current marks.");
                }
            }
            
            System.out.println("Student updated successfully!");
            System.out.println("Updated details: " + student);
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid numeric values!");
        }
    }
  
    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        
        try {
            System.out.print("Enter Student ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine());
            
            Student student = findStudentById(id);
            if (student == null) {
                System.out.println("No student found with ID: " + id);
                return;
            }
            
            System.out.println("Student to be deleted:");
            System.out.println(student);
            System.out.print("Are you sure you want to delete this student? (yes/no): ");
            
            String confirmation = scanner.nextLine().trim().toLowerCase();
            if (confirmation.equals("yes") || confirmation.equals("y")) {
                students.remove(student);
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Delete operation cancelled.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid ID!");
        }
    }
    
    private static Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }
}
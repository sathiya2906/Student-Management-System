
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        loadStudents();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> viewStudents();
                    case 3 -> searchStudent();
                    case 4 -> updateStudent();
                    case 5 -> deleteStudent();
                    case 6 -> {
                        saveStudents();
                        System.out.println("Thank you!");
                    }
                    default -> System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                choice = 0;
            }

        } while (choice != 6);
    }

    static void addStudent() {
        try {
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(sc.nextLine());

            if (findStudent(id) != null) {
                System.out.println("Student ID already exists!");
                return;
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            students.add(new Student(id, name, age, department));
            saveStudents();

            System.out.println("Student added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID or Age!");
        }
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for (Student s : students) {
            s.displayDetails();
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student ID: ");
        try {
            int id = Integer.parseInt(sc.nextLine());
            Student s = findStudent(id);

            if (s != null) {
                s.displayDetails();
            } else {
                System.out.println("Student not found!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID!");
        }
    }

    static void updateStudent() {
        System.out.print("Enter Student ID to update: ");

        try {
            int id = Integer.parseInt(sc.nextLine());
            Student s = findStudent(id);

            if (s == null) {
                System.out.println("Student not found!");
                return;
            }

            System.out.print("Enter new Name: ");
            s.name = sc.nextLine();

            System.out.print("Enter new Age: ");
            s.age = Integer.parseInt(sc.nextLine());

            System.out.print("Enter new Department: ");
            s.department = sc.nextLine();

            saveStudents();
            System.out.println("Student updated successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid age!");
        }
    }

    static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");

        try {
            int id = Integer.parseInt(sc.nextLine());
            Student s = findStudent(id);

            if (s != null) {
                students.remove(s);
                saveStudents();
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID!");
        }
    }

    static Student findStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                return s;
            }
        }
        return null;
    }

    static void saveStudents() {
        try (PrintWriter writer = new PrintWriter("students.txt")) {
            for (Student s : students) {
                writer.println(s.id + "|" + s.name + "|" +
                        s.age + "|" + s.department);
            }
        } catch (IOException e) {
            System.out.println("Error saving student records!");
        }
    }

    static void loadStudents() {
        File file = new File("students.txt");

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|", -1);

                if (data.length == 4) {
                    students.add(new Student(
                            Integer.parseInt(data[0]),
                            data[1],
                            Integer.parseInt(data[2]),
                            data[3]
                    ));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading student records!");
        }
    }
}

import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    String course;
    int[] marks = new int[5];

    Student(int rollNo, String name, String course) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
    }

    int getTotal() {
        int total = 0;
        for (int mark : marks) total += mark;
        return total;
    }

    double getPercentage() { return getTotal() / 5.0; }

    String getGrade() {
        double p = getPercentage();
        if (p >= 90) return "A+";
        else if (p >= 80) return "A";
        else if (p >= 70) return "B";
        else if (p >= 60) return "C";
        else if (p >= 50) return "D";
        else if (p >= 40) return "E";
        else return "F";
    }

    boolean isPass() {
        for (int mark : marks) if (mark < 33) return false;
        return true;
    }

    void display() {
        System.out.println("\n----- STUDENT REPORT CARD -----");
        System.out.println("Roll Number : " + rollNo);
        System.out.println("Name        : " + name);
        System.out.println("Course      : " + course);
        String[] subjects = {"Java", "Mathematics", "DBMS", "Computer Networks", "Operating Systems"};
        for (int i = 0; i < 5; i++) System.out.println(subjects[i] + " : " + marks[i]);
        System.out.println("Total       : " + getTotal() + "/500");
        System.out.printf("Percentage   : %.2f%%\n", getPercentage());
        System.out.println("Grade       : " + getGrade());
        System.out.println("Result      : " + (isPass() ? "PASS" : "FAIL"));
        System.out.println("------------------------------");
    }
}


public class StudentGradeManagement {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();
    static String[] subjects = {"Java", "Mathematics", "DBMS", "Computer Networks", "Operating Systems"};

    static Student findStudent(int roll) {
        for (Student s : students) if (s.rollNo == roll) return s;
        return null;
    }

    static void addStudent() {
        System.out.print("Enter Roll Number: ");
        int roll = Integer.parseInt(sc.nextLine());
        if (findStudent(roll) != null) {
            System.out.println("Roll number already exists!");
            return;
        }
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Course/Class: ");
        String course = sc.nextLine();
        students.add(new Student(roll, name, course));
        System.out.println("Student added successfully!");
    }

    static void enterMarks() {
        System.out.print("Enter Roll Number: ");
        int roll = Integer.parseInt(sc.nextLine());
        Student s = findStudent(roll);
        if (s == null) {
            System.out.println("Student not found!");
            return;
        }
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter marks in " + subjects[i] + " (0-100): ");
            int mark = Integer.parseInt(sc.nextLine());
            if (mark < 0 || mark > 100) {
                System.out.println("Invalid marks! Enter between 0 and 100.");
                i--;
            } else s.marks[i] = mark;
        }
        System.out.println("Marks saved successfully!");
    }

    static void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        System.out.println("\n--- STUDENT LIST ---");
        for (Student s : students) {
            System.out.println("Roll: " + s.rollNo + " | Name: " + s.name + " | Course: " + s.course + " | Percentage: " + s.getPercentage() + "%");
        }
    }

    static void searchStudent() {
        System.out.print("Enter Roll Number: ");
        int roll = Integer.parseInt(sc.nextLine());
        Student s = findStudent(roll);
        if (s == null) System.out.println("Student not found!");
        else s.display();
    }

    static void deleteStudent() {
        System.out.print("Enter Roll Number to delete: ");
        int roll = Integer.parseInt(sc.nextLine());
        Student s = findStudent(roll);
        if (s == null) System.out.println("Student not found!");
        else {
            students.remove(s);
            System.out.println("Student deleted successfully!");
        }
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n================================");
            System.out.println(" STUDENT GRADE MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. Enter / Update Marks");
            System.out.println("3. View All Students");
            System.out.println("4. Search Student Report Card");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1: addStudent(); break;
                case 2: enterMarks(); break;
                case 3: viewAllStudents(); break;
                case 4: searchStudent(); break;
                case 5: deleteStudent(); break;
                case 6: System.out.println("Exiting application. Goodbye!"); break;
                default: System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 6);
    }
}

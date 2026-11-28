import java.util.Scanner;

class Student {
    int studentId;
    String name;
    String department;
    double marks;

    void getDetails() {
        

        System.out.print("Enter Student ID: ");
        studentId = 1;

        System.out.print("Enter Student Name: ");
        name = "Swathi";

        System.out.print("Enter Department: ");
        department = "DS";
        System.out.print("Enter Marks: ");
        marks = 20;
    }

    void displayDetails() {
        System.out.println("\n----- Student Details -----");
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Department : " + department);
        System.out.println("Marks      : " + marks);
    }

    public static void main(String[] args) {
        Student s = new Student();

        s.getDetails();
        s.displayDetails();
    }
}
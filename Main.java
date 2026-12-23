import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = input.nextLine();

        System.out.print("Enter Marks: ");
        int marks = input.nextInt();

        Student student = new Student(name, marks);

        String grade;
        if (student.marks >= 80) {
            grade = "A";
        } else if (student.marks >= 70) {
            grade = "B";
        } else if (student.marks >= 60) {
            grade = "C";
        } else {
            grade = "Fail";
        }

        double percentage = (student.marks / 100.0) * 100;
        String status = (student.marks >= 50) ? "Pass" : "Fail";

        System.out.println("Student: " + student.name);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);
        System.out.println("Status: " + status);

        input.close();
    }
}
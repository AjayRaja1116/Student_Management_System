
package com.student.app;

import com.student.model.Student;
import com.student.service.StudentService;

import java.util.Scanner;

public class App {

    private static Scanner sc = new Scanner(System.in);
    private static StudentService service = new StudentService();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Search by Department");
            System.out.println("7. Sort Students");
            System.out.println("8. Count Total Students");
            System.out.println("9. View Students with Pagination");
            System.out.println("10. Exit");

            choice = getIntInput("Enter your choice: ");

            switch (choice) {

                case 1:

                    System.out.println("\n--- ADD STUDENT ---");

                    Student newStudent = getStudentDetails();

                    if (service.addStudent(newStudent)) {
                        System.out.println("Student added successfully!");
                    } else {
                        System.out.println("Student could not be added!");
                    }

                    break;

                case 2:

                    System.out.println("\n--- VIEW STUDENTS ---");
                    service.viewStudents();

                    break;

                case 3:

                    System.out.println("\n--- SEARCH STUDENT ---");

                    int searchId = getIntInput("Enter Student ID: ");

                    if (!service.searchStudent(searchId)) {
                        System.out.println("Student search unsuccessful!");
                    }

                    break;

                case 4:

                    System.out.println("\n--- UPDATE STUDENT ---");

                    Student updateStudent = getStudentDetails();

                    if (service.updateStudent(updateStudent)) {
                        System.out.println("Student updated successfully!");
                    } else {
                        System.out.println("Student could not be updated!");
                    }

                    break;

                case 5:

                    System.out.println("\n--- DELETE STUDENT ---");

                    int deleteId = getIntInput("Enter Student ID: ");

                    System.out.print("Are you sure you want to delete? (Y/N): ");

                    String confirm = sc.nextLine();

                    if (confirm.equalsIgnoreCase("Y")) {

                        if (service.deleteStudent(deleteId)) {
                            System.out.println("Student deleted successfully!");
                        } else {
                            System.out.println("Student could not be deleted!");
                        }

                    } else {
                        System.out.println("Deletion cancelled!");
                    }

                    break;

                case 6:

                    System.out.println("\n--- SEARCH BY DEPARTMENT ---");

                    String department = getTextInput("Enter Department: ");

                    if (!service.searchByDepartment(department)) {
                        System.out.println("Department search unsuccessful!");
                    }

                    break;

                case 7:

                    System.out.println("\n--- SORT STUDENTS ---");
                    System.out.println("1. Sort by ID");
                    System.out.println("2. Sort by Name");

                    int sortChoice = getIntInput("Enter your choice: ");

                    if (sortChoice == 1) {

                        if (service.sortStudents("id")) {
                            System.out.println("Students sorted by ID successfully!");
                        }

                    } else if (sortChoice == 2) {

                        if (service.sortStudents("name")) {
                            System.out.println("Students sorted by Name successfully!");
                        }

                    } else {
                        System.out.println("Invalid sorting choice!");
                    }

                    break;

                case 8:

                    System.out.println("\n--- TOTAL STUDENTS ---");

                    int total = service.countStudents();

                    if (total >= 0) {
                        System.out.println("Total Students: " + total);
                    } else {
                        System.out.println("Unable to count students!");
                    }

                    break;

                case 9:

                    System.out.println("\n--- STUDENT PAGINATION ---");

                    int page = getIntInput("Enter Page Number: ");
                    int pageSize = getIntInput("Enter Records Per Page: ");

                    if (service.viewStudentsByPage(page, pageSize)) {
                        System.out.println("Page displayed successfully!");
                    } else {
                        System.out.println("Unable to display page!");
                    }

                    break;

                case 10:

                    System.out.println(
                        "Thank you for using Student Management System!"
                    );

                    break;

                default:

                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 10);

        sc.close();
    }

    // Get Integer Input
    private static int getIntInput(String message) {

        while (true) {

            System.out.print(message);

            try {

                int value = Integer.parseInt(sc.nextLine());

                if (value <= 0) {
                    System.out.println("Enter a positive number!");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number.");
            }
        }
    }

    // Get Text Input
    private static String getTextInput(String message) {

        while (true) {

            System.out.print(message);

            String input = sc.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty!");
        }
    }

    // Get Age Input
    private static int getAgeInput() {

        while (true) {

            int age = getIntInput("Enter Age: ");

            if (age > 0 && age <= 100) {
                return age;
            }

            System.out.println("Age must be between 1 and 100!");
        }
    }

    // Get Email Input
    private static String getEmailInput() {

        while (true) {

            String email = getTextInput("Enter Email: ");

            if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                return email;
            }

            System.out.println("Invalid email format!");
        }
    }

    // Get Student Details
    private static Student getStudentDetails() {

        int id = getIntInput("Enter Student ID: ");
        String name = getTextInput("Enter Name: ");
        int age = getAgeInput();
        String department = getTextInput("Enter Department: ");
        String email = getEmailInput();

        return new Student(id, name, age, department, email);
    }
}

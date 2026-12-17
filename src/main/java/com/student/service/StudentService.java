
package com.student.service;

import com.student.dao.StudentDAO;
import com.student.model.Student;

public class StudentService {

    private StudentDAO studentDAO = new StudentDAO();

    // Add Student
    public boolean addStudent(Student student) {

        if (student.getId() <= 0) {
            System.out.println("ID must be positive!");
            return false;
        }

        if (student.getName() == null ||
            student.getName().trim().isEmpty()) {

            System.out.println("Name cannot be empty!");
            return false;
        }

        if (student.getAge() <= 0 || student.getAge() > 100) {
            System.out.println("Invalid age!");
            return false;
        }

        if (student.getDepartment() == null ||
            student.getDepartment().trim().isEmpty()) {

            System.out.println("Department cannot be empty!");
            return false;
        }

        if (student.getEmail() == null ||
            !student.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            System.out.println("Invalid email!");
            return false;
        }

        return studentDAO.addStudent(student);
    }

    // View Students
    public boolean viewStudents() {
        return studentDAO.viewStudents();
    }

    // Search Student
    public boolean searchStudent(int id) {

        if (id <= 0) {
            System.out.println("ID must be positive!");
            return false;
        }

        return studentDAO.searchStudent(id);
    }

    // Update Student
    public boolean updateStudent(Student student) {

        if (student.getId() <= 0) {
            System.out.println("ID must be positive!");
            return false;
        }

        if (student.getName() == null ||
            student.getName().trim().isEmpty()) {

            System.out.println("Name cannot be empty!");
            return false;
        }

        if (student.getAge() <= 0 || student.getAge() > 100) {
            System.out.println("Invalid age!");
            return false;
        }

        if (student.getDepartment() == null ||
            student.getDepartment().trim().isEmpty()) {

            System.out.println("Department cannot be empty!");
            return false;
        }

        if (student.getEmail() == null ||
            !student.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            System.out.println("Invalid email!");
            return false;
        }

        return studentDAO.updateStudent(student);
    }

    // Delete Student
    public boolean deleteStudent(int id) {

        if (id <= 0) {
            System.out.println("ID must be positive!");
            return false;
        }

        return studentDAO.deleteStudent(id);
    }

    // Search by Department
    public boolean searchByDepartment(String department) {

        if (department == null ||
            department.trim().isEmpty()) {

            System.out.println("Department cannot be empty!");
            return false;
        }

        return studentDAO.searchByDepartment(department);
    }

    // Sort Students
    public boolean sortStudents(String sortBy) {

        if (sortBy == null ||
            (!sortBy.equalsIgnoreCase("id") &&
             !sortBy.equalsIgnoreCase("name"))) {

            System.out.println("Sort by ID or Name only!");
            return false;
        }

        return studentDAO.sortStudents(sortBy);
    }

    // Count Total Students
    public int countStudents() {
        return studentDAO.countStudents();
    }

    // View Students with Pagination
    public boolean viewStudentsByPage(int page, int pageSize) {

        if (page <= 0 || pageSize <= 0) {
            System.out.println("Page number and page size must be positive!");
            return false;
        }

        return studentDAO.viewStudentsByPage(page, pageSize);
    }
}

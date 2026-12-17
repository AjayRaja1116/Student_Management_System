
package com.student.dao;

import com.student.model.Student;
import java.sql.*;

public class StudentDAO {

    // Add Student
    public boolean addStudent(Student student) {

        String sql = "INSERT INTO students (id, name, age, department, email) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getDepartment());
            ps.setString(5, student.getEmail());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error adding student!");
            e.printStackTrace();
            return false;
        }
    }

    // View Students
    public boolean viewStudents() {

        String sql = "SELECT * FROM students ORDER BY id ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            displayStudents(rs);
            return true;

        } catch (SQLException e) {
            System.out.println("Error viewing students!");
            e.printStackTrace();
            return false;
        }
    }

    // Search Student
    public boolean searchStudent(int id) {

        String sql = "SELECT * FROM students WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    displayStudent(rs);
                    return true;
                }

                System.out.println("Student not found!");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Error searching student!");
            e.printStackTrace();
            return false;
        }
    }

    // Update Student
    public boolean updateStudent(Student student) {

        String sql = "UPDATE students SET name=?, age=?, department=?, email=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setInt(2, student.getAge());
            ps.setString(3, student.getDepartment());
            ps.setString(4, student.getEmail());
            ps.setInt(5, student.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error updating student!");
            e.printStackTrace();
            return false;
        }
    }

    // Delete Student
    public boolean deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error deleting student!");
            e.printStackTrace();
            return false;
        }
    }

    // Search by Department
    public boolean searchByDepartment(String department) {

        String sql = "SELECT * FROM students WHERE department = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, department);

            try (ResultSet rs = ps.executeQuery()) {
                displayStudents(rs);
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Error searching department!");
            e.printStackTrace();
            return false;
        }
    }

    // Sort Students by ID or Name
    public boolean sortStudents(String sortBy) {

        String orderBy;

        if (sortBy.equalsIgnoreCase("id")) {
            orderBy = "id";
        } else if (sortBy.equalsIgnoreCase("name")) {
            orderBy = "name";
        } else {
            System.out.println("Invalid sorting option!");
            return false;
        }

        String sql = "SELECT * FROM students ORDER BY " + orderBy + " ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            displayStudents(rs);
            return true;

        } catch (SQLException e) {
            System.out.println("Error sorting students!");
            e.printStackTrace();
            return false;
        }
    }

    // Count Total Students
    public int countStudents() {

        String sql = "SELECT COUNT(*) FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("Error counting students!");
            e.printStackTrace();
        }

        return -1;
    }

    // View Students with Pagination
    public boolean viewStudentsByPage(int page, int pageSize) {

        int offset = (page - 1) * pageSize;

        String sql = "SELECT * FROM students ORDER BY id ASC LIMIT ? OFFSET ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, pageSize);
            ps.setInt(2, offset);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n--- STUDENT PAGE " + page + " ---");

                displayStudents(rs);

                return true;
            }

        } catch (SQLException e) {
            System.out.println("Error displaying student page!");
            e.printStackTrace();
            return false;
        }
    }

    // Display Multiple Students
    private void displayStudents(ResultSet rs) throws SQLException {

        System.out.printf(
            "%-10s %-20s %-10s %-20s %-30s%n",
            "ID", "NAME", "AGE", "DEPARTMENT", "EMAIL"
        );

        System.out.println(
            "------------------------------------------------------------------------------------------"
        );

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.printf(
                "%-10d %-20s %-10d %-20s %-30s%n",
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("age"),
                rs.getString("department"),
                rs.getString("email")
            );
        }

        if (!found) {
            System.out.println("No students found!");
        }
    }

    // Display Single Student
    private void displayStudent(ResultSet rs) throws SQLException {

        System.out.println("Student ID: " + rs.getInt("id"));
        System.out.println("Name: " + rs.getString("name"));
        System.out.println("Age: " + rs.getInt("age"));
        System.out.println("Department: " + rs.getString("department"));
        System.out.println("Email: " + rs.getString("email"));
    }
}

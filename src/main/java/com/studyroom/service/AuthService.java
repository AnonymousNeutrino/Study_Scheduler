
package com.studyroom.service;

import com.studyroom.dao.StudentDAO;
import com.studyroom.model.Student;
import com.studyroom.util.PasswordUtil;

import java.sql.SQLException;
import java.util.Locale;

public class AuthService {

    private final StudentDAO studentDAO = new StudentDAO();

    // ================= REGISTER STUDENT =================

    public String register(
            String fullName,
            String email,
            String course,
            String password) throws SQLException {

        // Validate full name
        if (fullName == null || fullName.isBlank()) {
            return "Name cannot be empty.";
        }

        if (fullName.trim().length() > 100) {
            return "Name cannot exceed 100 characters.";
        }

        // Validate email
        if (email == null ||
            !email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            return "Please enter a valid email address.";
        }

        // Validate course
        if (course != null && course.length() > 100) {
            return "Course cannot exceed 100 characters.";
        }

        // Validate password
        if (password == null || password.length() < 8) {
            return "Password must contain at least 8 characters.";
        }

        // Normalize email
        String normalizedEmail =
                email.trim().toLowerCase(Locale.ROOT);

        // Check duplicate email
        if (studentDAO.emailExists(normalizedEmail)) {
            return "An account with this email already exists.";
        }

        // Create student object
        Student student = new Student(
                fullName.trim(),
                normalizedEmail,
                course == null ? "" : course.trim()
        );

        // Hash password before storing it
        String passwordHash =
                PasswordUtil.hashPassword(password);

        try {

            boolean registered =
                    studentDAO.registerStudent(
                            student,
                            passwordHash
                    );

            if (registered) {
                return "Registration successful! You can now login.";
            }

            return "Registration failed. Please try again.";

        } catch (SQLException e) {

            // MySQL duplicate entry error
            if ("23000".equals(e.getSQLState())) {
                return "An account with this email already exists.";
            }

            throw e;
        }
    }

    // ================= LOGIN STUDENT =================

    public Student login(
            String email,
            String password) throws SQLException {

        if (email == null || email.isBlank()) {
            return null;
        }

        if (password == null || password.isEmpty()) {
            return null;
        }

        String normalizedEmail =
                email.trim().toLowerCase(Locale.ROOT);

        // Get stored password hash
        String storedHash =
                studentDAO.getPasswordHash(normalizedEmail);

        if (storedHash == null) {
            return null;
        }

        // Verify entered password
        boolean passwordCorrect =
                PasswordUtil.verifyPassword(
                        password,
                        storedHash
                );

        if (!passwordCorrect) {
            return null;
        }

        // Return student details
        return studentDAO.findByEmail(normalizedEmail);
    }

    // ================= GET STUDENT PROFILE =================

    public Student getProfile(int studentId) throws SQLException {

        if (studentId <= 0) {
            return null;
        }

        return studentDAO.findById(studentId);
    }
}

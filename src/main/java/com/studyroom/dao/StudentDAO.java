
package com.studyroom.dao;

import com.studyroom.model.Student;
import com.studyroom.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

    // Check whether an email already exists
    public boolean emailExists(String email) throws SQLException {

        String sql =
            "SELECT student_id FROM students WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Register a new student
    public boolean registerStudent(
            Student student, String passwordHash)
            throws SQLException {

        String sql =
            "INSERT INTO students "
          + "(full_name, email, course, password_hash) "
          + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getFullName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());
            ps.setString(4, passwordHash);

            return ps.executeUpdate() == 1;
        }
    }

    // Find student using email
    public Student findByEmail(String email) throws SQLException {

        String sql =
            "SELECT student_id, full_name, email, course "
          + "FROM students WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Student(
                        rs.getInt("student_id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("course")
                    );
                }
            }
        }

        return null;
    }

    // Retrieve stored password hash for authentication
    public String getPasswordHash(String email)
            throws SQLException {

        String sql =
            "SELECT password_hash FROM students WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getString("password_hash");
                }
            }
        }

        return null;
    }

    // Find student using ID
    public Student findById(int studentId) throws SQLException {

        String sql =
            "SELECT student_id, full_name, email, course "
          + "FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Student(
                        rs.getInt("student_id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("course")
                    );
                }
            }
        }

        return null;
    }
}

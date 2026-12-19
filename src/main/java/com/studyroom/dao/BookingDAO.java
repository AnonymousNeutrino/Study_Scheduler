
package com.studyroom.dao;

import com.studyroom.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookingDAO {

    // Book a seat in a study session
    public String bookSession(int sessionId, int studentId)
            throws SQLException {

        String sessionSql = """
            SELECT max_participants, status
            FROM study_sessions
            WHERE session_id = ?
            FOR UPDATE
            """;

        String duplicateSql = """
            SELECT booking_id
            FROM bookings
            WHERE session_id = ?
              AND student_id = ?
              AND status = 'Booked'
            """;

        String countSql = """
            SELECT COUNT(*) AS total
            FROM bookings
            WHERE session_id = ?
              AND status = 'Booked'
            """;

        String insertSql = """
            INSERT INTO bookings (session_id, student_id, status)
            VALUES (?, ?, 'Booked')
            """;

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                int maxParticipants;
                String status;

                // Lock session row to prevent simultaneous overbooking
                try (PreparedStatement ps =
                         con.prepareStatement(sessionSql)) {

                    ps.setInt(1, sessionId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            con.rollback();
                            return "Study session not found.";
                        }

                        maxParticipants =
                                rs.getInt("max_participants");

                        status = rs.getString("status");
                    }
                }

                if (!"Scheduled".equalsIgnoreCase(status)) {
                    con.rollback();
                    return "This session is not available for booking.";
                }

                // Check duplicate booking
                try (PreparedStatement ps =
                         con.prepareStatement(duplicateSql)) {

                    ps.setInt(1, sessionId);
                    ps.setInt(2, studentId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (rs.next()) {
                            con.rollback();
                            return "You have already booked this session.";
                        }
                    }
                }

                // Count active bookings
                int currentBookings;

                try (PreparedStatement ps =
                         con.prepareStatement(countSql)) {

                    ps.setInt(1, sessionId);

                    try (ResultSet rs = ps.executeQuery()) {
                        rs.next();
                        currentBookings = rs.getInt("total");
                    }
                }

                // Check capacity
                if (currentBookings >= maxParticipants) {
                    con.rollback();
                    return "Sorry, this session is full.";
                }

                // Insert booking
                try (PreparedStatement ps =
                         con.prepareStatement(insertSql)) {

                    ps.setInt(1, sessionId);
                    ps.setInt(2, studentId);
                    ps.executeUpdate();
                }

                con.commit();

                return "Session booked successfully!";

            } catch (SQLException e) {

                con.rollback();
                throw e;

            } finally {

                con.setAutoCommit(true);
            }
        }
    }

    // Cancel an existing booking
    public String cancelBooking(int sessionId, int studentId)
            throws SQLException {

        String sql = """
            UPDATE bookings
            SET status = 'Cancelled'
            WHERE session_id = ?
              AND student_id = ?
              AND status = 'Booked'
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sessionId);
            ps.setInt(2, studentId);

            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated > 0) {
                return "Booking cancelled successfully!";
            }

            return "No active booking found for this session.";
        }
    }
}

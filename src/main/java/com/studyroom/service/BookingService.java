
package com.studyroom.service;

import com.studyroom.dao.BookingDAO;

import java.sql.SQLException;

public class BookingService {

    private final BookingDAO bookingDAO = new BookingDAO();

    // Book a study session
    public String bookSession(int sessionId, int studentId)
            throws SQLException {

        if (sessionId <= 0) {
            return "Invalid session ID.";
        }

        if (studentId <= 0) {
            return "Invalid student ID.";
        }

        return bookingDAO.bookSession(sessionId, studentId);
    }

    // Cancel a booking
    public String cancelBooking(int sessionId, int studentId)
            throws SQLException {

        if (sessionId <= 0) {
            return "Invalid session ID.";
        }

        if (studentId <= 0) {
            return "Invalid student ID.";
        }

        return bookingDAO.cancelBooking(sessionId, studentId);
    }
}

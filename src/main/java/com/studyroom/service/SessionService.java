
package com.studyroom.service;

import com.studyroom.dao.SessionDAO;
import com.studyroom.model.StudySession;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class SessionService {

    private final SessionDAO sessionDAO = new SessionDAO();

    public boolean createSession(
            int roomId,
            int hostId,
            String topic,
            LocalDate date,
            LocalTime startTime,
            LocalTime endTime,
            int maxParticipants) throws SQLException {

        if (roomId <= 0 || hostId <= 0) {
            throw new IllegalArgumentException("Invalid room or student ID.");
        }

        if (topic == null || topic.trim().isEmpty()) {
            throw new IllegalArgumentException("Topic cannot be empty.");
        }

        if (topic.length() > 150) {
            throw new IllegalArgumentException("Topic cannot exceed 150 characters.");
        }

        if (date == null || date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Session date cannot be in the past.");
        }

        if (startTime == null || endTime == null || !endTime.isAfter(startTime)) {
            throw new IllegalArgumentException("End time must be after start time.");
        }

        if (maxParticipants <= 0) {
            throw new IllegalArgumentException("Maximum participants must be greater than zero.");
        }

        StudySession session = new StudySession(
                roomId,
                hostId,
                topic.trim(),
                date,
                startTime,
                endTime,
                maxParticipants
        );

        return sessionDAO.createSession(session);
    }

    public List<StudySession> getAllSessions() throws SQLException {
        return sessionDAO.getAllSessions();
    }

    public List<StudySession> getMyBookings(int studentId) throws SQLException {

        if (studentId <= 0) {
            throw new IllegalArgumentException("Invalid student ID.");
        }

        return sessionDAO.getMyBookings(studentId);
    }
}

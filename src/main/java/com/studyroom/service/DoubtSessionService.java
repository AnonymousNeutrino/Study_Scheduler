
package com.studyroom.service;

import com.studyroom.dao.DoubtSessionDAO;
import com.studyroom.model.DoubtSession;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class DoubtSessionService {

    private final DoubtSessionDAO doubtDAO = new DoubtSessionDAO();

    public boolean createDoubt(
            int studentId,
            String subject,
            String question,
            LocalDate preferredDate,
            LocalTime preferredTime) throws SQLException {

        if (studentId <= 0) {
            throw new IllegalArgumentException("Invalid student ID.");
        }

        if (subject == null || subject.trim().isEmpty()) {
            throw new IllegalArgumentException("Subject cannot be empty.");
        }

        if (subject.length() > 100) {
            throw new IllegalArgumentException("Subject cannot exceed 100 characters.");
        }

        if (question == null || question.trim().isEmpty()) {
            throw new IllegalArgumentException("Question cannot be empty.");
        }

        if (preferredDate != null && preferredDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Preferred date cannot be in the past.");
        }

        DoubtSession doubt = new DoubtSession(
                studentId,
                subject.trim(),
                question.trim(),
                preferredDate,
                preferredTime
        );

        return doubtDAO.createDoubt(doubt);
    }
public List<DoubtSession> getOpenDoubts() throws SQLException {

    System.out.println("DEBUG: DoubtSessionService called.");

    List<DoubtSession> doubts = doubtDAO.getOpenDoubts();

    System.out.println("DEBUG: Doubts received from DAO: " + doubts.size());

    return doubts;

    }

    public List<DoubtSession> getMyDoubts(int studentId) throws SQLException {

        if (studentId <= 0) {
            throw new IllegalArgumentException("Invalid student ID.");
        }

        return doubtDAO.getMyDoubts(studentId);
    }

    public String offerHelp(int doubtId, int helperId) throws SQLException {

        if (doubtId <= 0 || helperId <= 0) {
            throw new IllegalArgumentException("Invalid doubt or student ID.");
        }

        return doubtDAO.offerHelp(doubtId, helperId);
    }

    public String resolveDoubt(int doubtId, int studentId) throws SQLException {

        if (doubtId <= 0 || studentId <= 0) {
            throw new IllegalArgumentException("Invalid doubt or student ID.");
        }

        return doubtDAO.resolveDoubt(doubtId, studentId);
    }
}

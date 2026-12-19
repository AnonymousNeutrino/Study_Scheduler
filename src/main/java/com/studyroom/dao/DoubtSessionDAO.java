
package com.studyroom.dao;

import com.studyroom.model.DoubtSession;
import com.studyroom.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoubtSessionDAO {

    // CREATE A NEW DOUBT
    public boolean createDoubt(DoubtSession doubt) throws SQLException {

        String sql = """
                INSERT INTO doubt_sessions
                (student_id, subject, question, preferred_date,
                 preferred_time, status)
                VALUES (?, ?, ?, ?, ?, 'Open')
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, doubt.getStudentId());
            ps.setString(2, doubt.getSubject());
            ps.setString(3, doubt.getQuestion());

            if (doubt.getPreferredDate() != null) {
                ps.setDate(4, Date.valueOf(doubt.getPreferredDate()));
            } else {
                ps.setNull(4, Types.DATE);
            }

            if (doubt.getPreferredTime() != null) {
                ps.setTime(5, Time.valueOf(doubt.getPreferredTime()));
            } else {
                ps.setNull(5, Types.TIME);
            }

            return ps.executeUpdate() > 0;
        }
    }

    // VIEW ALL OPEN DOUBTS
    public List<DoubtSession> getOpenDoubts() throws SQLException {

        List<DoubtSession> doubts = new ArrayList<>();

        String sql = """
                SELECT doubt_id, student_id, helper_id, subject,
                       question, preferred_date, preferred_time, status
                FROM doubt_sessions
                WHERE status = 'Open'
                ORDER BY doubt_id DESC
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                doubts.add(mapDoubt(rs));
            }
        }

        return doubts;
    }

    // VIEW DOUBTS POSTED BY A PARTICULAR STUDENT
    public List<DoubtSession> getMyDoubts(int studentId)
            throws SQLException {

        List<DoubtSession> doubts = new ArrayList<>();

        String sql = """
                SELECT doubt_id, student_id, helper_id, subject,
                       question, preferred_date, preferred_time, status
                FROM doubt_sessions
                WHERE student_id = ?
                ORDER BY doubt_id DESC
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    doubts.add(mapDoubt(rs));
                }
            }
        }

        return doubts;
    }

    // OFFER HELP FOR AN OPEN DOUBT
    public String offerHelp(int doubtId, int helperId)
            throws SQLException {

        String sql = """
                UPDATE doubt_sessions
                SET helper_id = ?, status = 'In Progress'
                WHERE doubt_id = ?
                  AND status = 'Open'
                  AND helper_id IS NULL
                  AND student_id <> ?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, helperId);
            ps.setInt(2, doubtId);
            ps.setInt(3, helperId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                return "You have successfully offered help!";
            }

            return "Doubt not available or you cannot help with your own doubt.";
        }
    }

    // MARK A DOUBT AS RESOLVED
    public String resolveDoubt(int doubtId, int studentId)
            throws SQLException {

        String sql = """
                UPDATE doubt_sessions
                SET status = 'Resolved'
                WHERE doubt_id = ?
                  AND (student_id = ? OR helper_id = ?)
                  AND status = 'In Progress'
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, doubtId);
            ps.setInt(2, studentId);
            ps.setInt(3, studentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                return "Doubt marked as resolved!";
            }

            return "Doubt not found or you are not allowed to resolve it.";
        }
    }

    // MAP DATABASE RECORD TO DOUBT OBJECT
    private DoubtSession mapDoubt(ResultSet rs) throws SQLException {

        DoubtSession doubt = new DoubtSession();

        doubt.setDoubtId(rs.getInt("doubt_id"));
        doubt.setStudentId(rs.getInt("student_id"));

        // Correctly handle NULL helper_id.
        Object helperValue = rs.getObject("helper_id");

        if (helperValue == null) {
            doubt.setHelperId(null);
        } else {
            doubt.setHelperId(((Number) helperValue).intValue());
        }

        doubt.setSubject(rs.getString("subject"));
        doubt.setQuestion(rs.getString("question"));

        Date preferredDate = rs.getDate("preferred_date");

        if (preferredDate != null) {
            doubt.setPreferredDate(preferredDate.toLocalDate());
        }

        Time preferredTime = rs.getTime("preferred_time");

        if (preferredTime != null) {
            doubt.setPreferredTime(preferredTime.toLocalTime());
        }

        doubt.setStatus(rs.getString("status"));

        return doubt;
    }
}

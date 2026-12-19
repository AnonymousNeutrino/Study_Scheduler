
package com.studyroom.dao;

import com.studyroom.model.StudySession;
import com.studyroom.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SessionDAO {

    public boolean createSession(StudySession session) throws SQLException {

        String checkSql = """
            SELECT COUNT(*)
            FROM room_members
            WHERE room_id = ? AND student_id = ?
            """;

        String insertSql = """
            INSERT INTO study_sessions
            (room_id, host_id, topic, session_date, start_time,
             end_time, max_participants, status)
            VALUES (?, ?, ?, ?, ?, ?, ?, 'Scheduled')
            """;

        try (Connection con = DBConnection.getConnection()) {

            try (PreparedStatement checkStmt = con.prepareStatement(checkSql)) {

                checkStmt.setInt(1, session.getRoomId());
                checkStmt.setInt(2, session.getHostId());

                try (ResultSet rs = checkStmt.executeQuery()) {
                    if (rs.next() && rs.getInt(1) == 0) {
                        return false;
                    }
                }
            }

            try (PreparedStatement stmt = con.prepareStatement(insertSql)) {

                stmt.setInt(1, session.getRoomId());
                stmt.setInt(2, session.getHostId());
                stmt.setString(3, session.getTopic());
                stmt.setDate(4, java.sql.Date.valueOf(session.getSessionDate()));
                stmt.setTime(5, java.sql.Time.valueOf(session.getStartTime()));
                stmt.setTime(6, java.sql.Time.valueOf(session.getEndTime()));
                stmt.setInt(7, session.getMaxParticipants());

                return stmt.executeUpdate() > 0;
            }
        }
    }

    public List<StudySession> getAllSessions() throws SQLException {

        List<StudySession> sessions = new ArrayList<>();

        String sql = """
            SELECT s.*,
                   COUNT(b.booking_id) AS current_bookings
            FROM study_sessions s
            LEFT JOIN bookings b
                ON s.session_id = b.session_id
                AND b.status = 'Booked'
            WHERE s.status = 'Scheduled'
            GROUP BY s.session_id
            ORDER BY s.session_date, s.start_time
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                StudySession session = new StudySession();

                session.setSessionId(rs.getInt("session_id"));
                session.setRoomId(rs.getInt("room_id"));
                session.setHostId(rs.getInt("host_id"));
                session.setTopic(rs.getString("topic"));
                session.setSessionDate(rs.getDate("session_date").toLocalDate());
                session.setStartTime(rs.getTime("start_time").toLocalTime());
                session.setEndTime(rs.getTime("end_time").toLocalTime());
                session.setMaxParticipants(rs.getInt("max_participants"));
                session.setCurrentBookings(rs.getInt("current_bookings"));
                session.setStatus(rs.getString("status"));

                sessions.add(session);
            }
        }

        return sessions;
    }

    public List<StudySession> getMyBookings(int studentId) throws SQLException {

        List<StudySession> sessions = new ArrayList<>();

        String sql = """
            SELECT s.*,
                   (SELECT COUNT(*)
                    FROM bookings b
                    WHERE b.session_id = s.session_id
                    AND b.status = 'Booked') AS current_bookings
            FROM bookings myb
            JOIN study_sessions s
                ON myb.session_id = s.session_id
            WHERE myb.student_id = ?
              AND myb.status = 'Booked'
            ORDER BY s.session_date, s.start_time
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, studentId);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    StudySession session = new StudySession();

                    session.setSessionId(rs.getInt("session_id"));
                    session.setRoomId(rs.getInt("room_id"));
                    session.setHostId(rs.getInt("host_id"));
                    session.setTopic(rs.getString("topic"));
                    session.setSessionDate(rs.getDate("session_date").toLocalDate());
                    session.setStartTime(rs.getTime("start_time").toLocalTime());
                    session.setEndTime(rs.getTime("end_time").toLocalTime());
                    session.setMaxParticipants(rs.getInt("max_participants"));
                    session.setCurrentBookings(rs.getInt("current_bookings"));
                    session.setStatus(rs.getString("status"));

                    sessions.add(session);
                }
            }
        }

        return sessions;
    }
}

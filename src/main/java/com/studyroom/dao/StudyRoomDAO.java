package com.studyroom.dao;
import com.studyroom.model.StudyRoom;
import com.studyroom.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudyRoomDAO {

    // Create a room and automatically add its creator as a member
    public boolean createRoom(StudyRoom room) throws SQLException {

        String insertRoom = """
            INSERT INTO study_rooms
            (room_name, description, capacity, created_by)
            VALUES (?, ?, ?, ?)
            """;

        String insertMember = """
            INSERT INTO room_members (room_id, student_id)
            VALUES (?, ?)
            """;

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                int roomId;

                try (PreparedStatement ps =
                         con.prepareStatement(
                             insertRoom,
                             Statement.RETURN_GENERATED_KEYS)) {

                    ps.setString(1, room.getRoomName());
                    ps.setString(2, room.getDescription());
                    ps.setInt(3, room.getCapacity());
                    ps.setInt(4, room.getCreatedBy());

                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (!rs.next()) {
                            throw new SQLException(
                                "Room ID could not be generated."
                            );
                        }

                        roomId = rs.getInt(1);
                    }
                }

                try (PreparedStatement ps =
                         con.prepareStatement(insertMember)) {

                    ps.setInt(1, roomId);
                    ps.setInt(2, room.getCreatedBy());
                    ps.executeUpdate();
                }

                con.commit();
                return true;

            } catch (SQLException e) {
                con.rollback();
                throw e;

            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    // Display all study rooms with their current member count
    public List<StudyRoom> getAllRooms() throws SQLException {

        List<StudyRoom> rooms = new ArrayList<>();

        String sql = """
            SELECT sr.room_id, sr.room_name, sr.description,
                   sr.capacity, sr.created_by,
                   COUNT(rm.student_id) AS current_members
            FROM study_rooms sr
            LEFT JOIN room_members rm
                ON sr.room_id = rm.room_id
            GROUP BY sr.room_id, sr.room_name, sr.description,
                     sr.capacity, sr.created_by
            ORDER BY sr.room_id DESC
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                StudyRoom room = new StudyRoom();

                room.setRoomId(rs.getInt("room_id"));
                room.setRoomName(rs.getString("room_name"));
                room.setDescription(rs.getString("description"));
                room.setCapacity(rs.getInt("capacity"));
                room.setCreatedBy(rs.getInt("created_by"));
                room.setCurrentMembers(
                    rs.getInt("current_members")
                );

                rooms.add(room);
            }
        }

        return rooms;
    }

    // Join a room while checking duplicate membership and capacity
    public String joinRoom(int roomId, int studentId)
            throws SQLException {

        String lockRoom = """
            SELECT capacity
            FROM study_rooms
            WHERE room_id = ?
            FOR UPDATE
            """;

        String checkMember = """
            SELECT id
            FROM room_members
            WHERE room_id = ? AND student_id = ?
            """;

        String countMembers = """
            SELECT COUNT(*) AS total
            FROM room_members
            WHERE room_id = ?
            """;

        String insertMember = """
            INSERT INTO room_members (room_id, student_id)
            VALUES (?, ?)
            """;

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                int capacity;

                try (PreparedStatement ps =
                         con.prepareStatement(lockRoom)) {

                    ps.setInt(1, roomId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            con.rollback();
                            return "Room not found.";
                        }

                        capacity = rs.getInt("capacity");
                    }
                }

                try (PreparedStatement ps =
                         con.prepareStatement(checkMember)) {

                    ps.setInt(1, roomId);
                    ps.setInt(2, studentId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            con.rollback();
                            return "You have already joined this room.";
                        }
                    }
                }

                int totalMembers;

                try (PreparedStatement ps =
                         con.prepareStatement(countMembers)) {

                    ps.setInt(1, roomId);

                    try (ResultSet rs = ps.executeQuery()) {
                        rs.next();
                        totalMembers = rs.getInt("total");
                    }
                }

                if (totalMembers >= capacity) {
                    con.rollback();
                    return "This room is already full.";
                }

                try (PreparedStatement ps =
                         con.prepareStatement(insertMember)) {

                    ps.setInt(1, roomId);
                    ps.setInt(2, studentId);
                    ps.executeUpdate();
                }

                con.commit();
                return "Successfully joined the study room!";

            } catch (SQLException e) {
                con.rollback();
                throw e;

            } finally {
                con.setAutoCommit(true);
            }
        }
    }
}

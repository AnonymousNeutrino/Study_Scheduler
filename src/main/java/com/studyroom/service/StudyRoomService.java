
package com.studyroom.service;

import com.studyroom.dao.StudyRoomDAO;
import com.studyroom.model.StudyRoom;

import java.sql.SQLException;
import java.util.List;

public class StudyRoomService {

    private final StudyRoomDAO roomDAO = new StudyRoomDAO();

    public boolean createRoom(String name, String description,
                              int capacity, int studentId)
            throws SQLException {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                "Room name cannot be empty."
            );
        }

        if (name.length() > 100) {
            throw new IllegalArgumentException(
                "Room name cannot exceed 100 characters."
            );
        }

        if (description != null && description.length() > 255) {
            throw new IllegalArgumentException(
                "Description cannot exceed 255 characters."
            );
        }

        if (capacity <= 0) {
            throw new IllegalArgumentException(
                "Capacity must be greater than zero."
            );
        }

        if (studentId <= 0) {
            throw new IllegalArgumentException(
                "Invalid student ID."
            );
        }

        StudyRoom room = new StudyRoom(
            name.trim(),
            description == null ? "" : description.trim(),
            capacity,
            studentId
        );

        return roomDAO.createRoom(room);
    }

    public List<StudyRoom> getAllRooms() throws SQLException {
        return roomDAO.getAllRooms();
    }

    public String joinRoom(int roomId, int studentId)
            throws SQLException {

        if (roomId <= 0) {
            return "Invalid room ID.";
        }

        return roomDAO.joinRoom(roomId, studentId);
    }
}

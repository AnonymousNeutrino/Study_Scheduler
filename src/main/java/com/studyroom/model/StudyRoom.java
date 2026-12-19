
package com.studyroom.model;

public class StudyRoom {

    private int roomId;
    private String roomName;
    private String description;
    private int capacity;
    private int createdBy;
    private int currentMembers;

    public StudyRoom() {
    }

    public StudyRoom(String roomName, String description,
                     int capacity, int createdBy) {
        this.roomName = roomName;
        this.description = description;
        this.capacity = capacity;
        this.createdBy = createdBy;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(int createdBy) {
        this.createdBy = createdBy;
    }

    public int getCurrentMembers() {
        return currentMembers;
    }

    public void setCurrentMembers(int currentMembers) {
        this.currentMembers = currentMembers;
    }
}

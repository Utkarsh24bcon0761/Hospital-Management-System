package hospital.model;

import java.io.Serializable;

/**
 * Room class - models a hospital room.
 * Demonstrates: Encapsulation, Enums, toString override, Serializable
 * Syllabus Topics: Classes, Encapsulation, Enum, Unit 4 Serialization
 */
public class Room implements Serializable {
    private static final long serialVersionUID = 1004L;

    private int roomNumber;
    private RoomType type;
    private RoomStatus status;
    private double dailyCharge;
    private String assignedPatientId;
    private int floorNumber;

    public enum RoomType {
        GENERAL, PRIVATE, ICU, EMERGENCY, OPERATION_THEATRE
    }

    public enum RoomStatus {
        AVAILABLE, OCCUPIED, UNDER_MAINTENANCE
    }

    public Room() {
        this.roomNumber = 0;
        this.type = RoomType.GENERAL;
        this.status = RoomStatus.AVAILABLE;
        this.dailyCharge = 500.0;
        this.assignedPatientId = "";
        this.floorNumber = 1;
    }

    public Room(int roomNumber, RoomType type, double dailyCharge, int floorNumber) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.status = RoomStatus.AVAILABLE;
        this.dailyCharge = dailyCharge;
        this.assignedPatientId = "";
        this.floorNumber = floorNumber;
    }

    public boolean isAvailable() {
        return status == RoomStatus.AVAILABLE;
    }

    public void assignToPatient(String patientId) {
        this.assignedPatientId = patientId;
        this.status = RoomStatus.OCCUPIED;
    }

    public void vacate() {
        this.assignedPatientId = "";
        this.status = RoomStatus.AVAILABLE;
    }

    public String toFileString() {
        return roomNumber + "," + type.name() + "," + status.name() + ","
             + dailyCharge + "," + (assignedPatientId.isEmpty() ? "NONE" : assignedPatientId) + "," + floorNumber;
    }

    // Getters and Setters
    public int getRoomNumber() { return roomNumber; }
    public void setRoomNumber(int roomNumber) { this.roomNumber = roomNumber; }

    public RoomType getType() { return type; }
    public void setType(RoomType type) { this.type = type; }

    public RoomStatus getStatus() { return status; }
    public void setStatus(RoomStatus status) { this.status = status; }

    public double getDailyCharge() { return dailyCharge; }
    public void setDailyCharge(double dailyCharge) { this.dailyCharge = dailyCharge; }

    public String getAssignedPatientId() { return assignedPatientId; }
    public void setAssignedPatientId(String assignedPatientId) { this.assignedPatientId = assignedPatientId; }

    public int getFloorNumber() { return floorNumber; }
    public void setFloorNumber(int floorNumber) { this.floorNumber = floorNumber; }

    @Override
    public String toString() {
        return "Room " + roomNumber + " | Type: " + type.name() + " | Floor: " + floorNumber
             + " | Status: " + status.name() + " | Charge: Rs." + dailyCharge + "/day"
             + (assignedPatientId.isEmpty() ? "" : " | Patient: " + assignedPatientId);
    }
}

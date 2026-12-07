package hospital.exception;

/**
 * Exception thrown when a requested room is not available.
 * Syllabus Topic: Exception Handling, User-defined Exceptions
 */
public class RoomNotAvailableException extends HospitalException {
    private int roomNumber;

    public RoomNotAvailableException(int roomNumber) {
        super("Room " + roomNumber + " is currently not available.", "ROOM_409");
        this.roomNumber = roomNumber;
    }

    public RoomNotAvailableException(String message) {
        super(message, "ROOM_409");
        this.roomNumber = -1;
    }

    public int getRoomNumber() {
        return roomNumber;
    }
}

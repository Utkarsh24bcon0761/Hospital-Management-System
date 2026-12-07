package hospital.service;

import hospital.exception.*;
import hospital.interfaces.Manageable;
import hospital.model.Room;
import hospital.util.FileHandler;

import java.util.*;

/**
 * RoomService - manages hospital rooms.
 * Demonstrates: Collections, Exception handling, Enum usage, Wrapper classes
 * Syllabus Topics: Collections, Exception Handling, Wrapper Classes, Enums
 */
public class RoomService implements Manageable<Room> {
    private Map<Integer, Room> roomMap;   // Integer (Wrapper class) as key
    private List<Room> roomList;
    private static final String DATA_FILE = "data/rooms.txt";

    public RoomService() {
        this.roomMap  = new HashMap<>();
        this.roomList = new ArrayList<>();
        loadFromFile();
        if (roomList.isEmpty()) {
            initializeDefaultRooms();
        }
    }

    private void initializeDefaultRooms() {
        // Using Integer wrapper class as key
        addRoom(new Room(101, Room.RoomType.GENERAL,  500.0,  1));
        addRoom(new Room(102, Room.RoomType.GENERAL,  500.0,  1));
        addRoom(new Room(103, Room.RoomType.GENERAL,  500.0,  1));
        addRoom(new Room(201, Room.RoomType.PRIVATE, 1500.0,  2));
        addRoom(new Room(202, Room.RoomType.PRIVATE, 1500.0,  2));
        addRoom(new Room(301, Room.RoomType.ICU,     5000.0,  3));
        addRoom(new Room(302, Room.RoomType.ICU,     5000.0,  3));
        addRoom(new Room(401, Room.RoomType.EMERGENCY, 3000.0, 4));
        addRoom(new Room(501, Room.RoomType.OPERATION_THEATRE, 10000.0, 5));
        saveToFile();
    }

    private void addRoom(Room room) {
        roomMap.put(Integer.valueOf(room.getRoomNumber()), room); // Wrapper class usage
        roomList.add(room);
    }

    @Override
    public void add(Room room) {
        if (roomMap.containsKey(Integer.valueOf(room.getRoomNumber()))) {
            System.err.println("[ERROR] Room " + room.getRoomNumber() + " already exists.");
            return;
        }
        addRoom(room);
        System.out.println("[SUCCESS] Room added: " + room.getRoomNumber());
        saveToFile();
    }

    @Override
    public void remove(String roomNumberStr) {
        try {
            int roomNumber = Integer.parseInt(roomNumberStr);  // Wrapper class Integer
            Room room = roomMap.get(Integer.valueOf(roomNumber));
            if (room == null) throw new HospitalException("Room " + roomNumber + " not found.");
            roomMap.remove(Integer.valueOf(roomNumber));
            roomList.remove(room);
            System.out.println("[SUCCESS] Room removed: " + roomNumber);
            saveToFile();
        } catch (HospitalException | NumberFormatException e) {
            System.err.println("[ERROR] " + e.getMessage());
        }
    }

    @Override
    public Room findById(String roomNumberStr) {
        try {
            int roomNumber = Integer.parseInt(roomNumberStr);
            return roomMap.get(Integer.valueOf(roomNumber));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @Override
    public void update(Room room) {
        roomMap.put(Integer.valueOf(room.getRoomNumber()), room);
        for (int i = 0; i < roomList.size(); i++) {
            if (roomList.get(i).getRoomNumber() == room.getRoomNumber()) {
                roomList.set(i, room);
                break;
            }
        }
        saveToFile();
    }

    @Override
    public void displayAll() {
        System.out.println("\n==============================================================");
        System.out.println("                         ALL ROOMS                            ");
        System.out.println("==============================================================");
        for (Room r : roomList) {
            System.out.println("  " + r);
        }
        System.out.println("  Total: " + roomList.size() + " room(s)");
    }

    public Room allocateRoom(int roomNumber, String patientId) throws RoomNotAvailableException {
        Room room = roomMap.get(Integer.valueOf(roomNumber));
        if (room == null) throw new RoomNotAvailableException("Room " + roomNumber + " does not exist.");
        if (!room.isAvailable()) throw new RoomNotAvailableException(roomNumber);
        room.assignToPatient(patientId);
        update(room);
        System.out.println("[SUCCESS] Room " + roomNumber + " allocated to Patient " + patientId);
        return room;
    }

    public void vacateRoom(int roomNumber) throws HospitalException {
        Room room = roomMap.get(Integer.valueOf(roomNumber));
        if (room == null) throw new HospitalException("Room " + roomNumber + " does not exist.");
        room.vacate();
        update(room);
        System.out.println("[SUCCESS] Room " + roomNumber + " is now available.");
    }

    public List<Room> getAvailableRooms() {
        List<Room> available = new ArrayList<>();
        for (Room r : roomList) {
            if (r.isAvailable()) available.add(r);
        }
        return available;
    }

    public List<Room> getRoomsByType(Room.RoomType type) {
        List<Room> result = new ArrayList<>();
        for (Room r : roomList) {
            if (r.getType() == type) result.add(r);
        }
        return result;
    }

    public int getTotalRooms() { return roomList.size(); }
    public List<Room> getAllRooms() { return Collections.unmodifiableList(roomList); }

    public void saveToFile() {
        FileHandler.ensureDirectoryExists("data");
        List<String> lines = new ArrayList<>();
        for (Room r : roomList) lines.add(r.toFileString());
        FileHandler.writeLines(DATA_FILE, lines);
    }

    public void loadFromFile() {
        roomMap.clear();
        roomList.clear();
        List<String> lines = FileHandler.readLines(DATA_FILE);
        for (String line : lines) {
            Room r = FileHandler.parseRoom(line);
            if (r != null) {
                roomMap.put(Integer.valueOf(r.getRoomNumber()), r);
                roomList.add(r);
            }
        }
        if (!roomList.isEmpty()) {
            System.out.println("[INFO] Loaded " + roomList.size() + " rooms from file.");
        }
    }
}

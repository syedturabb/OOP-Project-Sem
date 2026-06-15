import java.io.*;
import java.util.Scanner;

// Room class representing individual hotel rooms
class Room {
    private int roomNumber;
    private boolean isReserved;
    
    // Default constructor
    public Room() {
        this.roomNumber = 0;
        this.isReserved = false;
    }
    
    // Parameterized constructor
    public Room(int number) {
        this.roomNumber = number;
        this.isReserved = false;
    }
    
    // Getter for room number
    public int getRoomNumber() {
        return roomNumber;
    }
    
    // Getter for reservation status
    public boolean getStatus() {
        return isReserved;
    }
    
    // Reserve the room
    public void reserve() {
        isReserved = true;
    }
    
    // Cancel the reservation
    public void cancelReservation() {
        isReserved = false;
    }
    
    // Save room data to file
    public void saveToFile(PrintWriter writer) {
        writer.println(roomNumber + " " + (isReserved ? 1 : 0));
    }
    
    // Load room data from file
    public void loadFromFile(Scanner scanner) {
        if (scanner.hasNextInt() && scanner.hasNextInt()) {
            roomNumber = scanner.nextInt();
            isReserved = (scanner.nextInt() == 1);
        }
    }
}

// Reservation class for managing room reservations
class Reservation {
    private Room[] rooms;
    private int totalRooms;
    
    // Parameterized constructor with default value of 100 rooms
    public Reservation(int roomCount) {
        this.totalRooms = roomCount;
        this.rooms = new Room[totalRooms];
        for (int i = 0; i < totalRooms; i++) {
            rooms[i] = new Room(i + 1);
        }
    }
    
    // Default constructor with 100 rooms
    public Reservation() {
        this(100);
    }
    
    // Initialize rooms from file or create new file
    public void initializeRooms() {
        File file = new File("rooms.txt");
        
        if (!file.exists()) {
            // Create new file with all rooms
            try (PrintWriter writer = new PrintWriter(new FileWriter("rooms.txt"))) {
                for (int i = 0; i < totalRooms; i++) {
                    rooms[i].saveToFile(writer);
                }
            } catch (IOException e) {
                System.out.println("Error creating rooms file: " + e.getMessage());
            }
        } else {
            // Load existing room data from file
            try (Scanner scanner = new Scanner(new File("rooms.txt"))) {
                for (int i = 0; i < totalRooms && scanner.hasNextInt(); i++) {
                    rooms[i].loadFromFile(scanner);
                }
            } catch (FileNotFoundException e) {
                System.out.println("Error reading rooms file: " + e.getMessage());
            }
        }
    }
    
    // Reserve a room by room number
    public void reserveRoom() {
        Scanner scanner = new Scanner(System.in);
        int roomNumber;
        
        do {
            System.out.print("Enter room number to reserve (1-" + totalRooms + "): ");
            try {
                roomNumber = Integer.parseInt(scanner.nextLine());
                if (roomNumber < 1 || roomNumber > totalRooms) {
                    System.out.println("We have only " + totalRooms + " rooms in our hotel.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid room number.");
                roomNumber = 0;
            }
        } while (roomNumber < 1 || roomNumber > totalRooms);
        
        Room room = rooms[roomNumber - 1];
        if (!room.getStatus()) {
            room.reserve();
            System.out.println("Room " + roomNumber + " is reserved.");
        } else {
            System.out.println("Room " + roomNumber + " is already reserved.");
        }
        
        saveRoomData();
    }
    
    // Display status of all rooms
    public void showRoomStatus() {
        for (int i = 0; i < totalRooms; i++) {
            String status = rooms[i].getStatus() ? "Not available" : "Available";
            System.out.print("Room " + (i + 1) + ": " + status + "\t");
            if ((i + 1) % 5 == 0) {
                System.out.println();
            }
        }
        System.out.println();
    }
    
    // Save all room data to file
    public void saveRoomData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("rooms.txt"))) {
            for (int i = 0; i < totalRooms; i++) {
                rooms[i].saveToFile(writer);
            }
        } catch (IOException e) {
            System.out.println("Error saving room data: " + e.getMessage());
        }
    }
    
    // Get a specific room by room number
    public Room getRoom(int roomNumber) {
        return rooms[roomNumber - 1];
    }
}

// Cancellation class for managing room cancellations
class Cancellation {
    
    // Cancel a room reservation
    public void cancelRoom(Reservation reservation) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter room number to cancel (1-100): ");
        
        int roomNumber;
        try {
            roomNumber = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid room number.");
            return;
        }
        
        if (roomNumber < 1 || roomNumber > 100) {
            System.out.println("We have only 100 rooms in our hotel.");
            return;
        }
        
        Room room = reservation.getRoom(roomNumber);
        
        if (room.getStatus()) {
            room.cancelReservation();
            System.out.println("Room " + roomNumber + " reservation is cancelled.");
        } else {
            System.out.println("Room " + roomNumber + " is not reserved.");
        }
        
        reservation.saveRoomData();
    }
}

import java.util.Scanner;

// Main Hotel Management System class
public class MainHotel {
    
    public void showBuffetOptions() {
        Scanner scanner = new Scanner(System.in);
        int menuChoice;
        
        System.out.println("Here is our buffet list:");
        System.out.println("1. Appetizer for 5$");
        System.out.println("2. Sandwiches for 6$");
        System.out.println("3. Continental food for 7$");
        System.out.println("4. Chinese for 9$");
        System.out.println("5. Desserts for 8$");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
        
        try {
            menuChoice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
            return;
        }
        
        while (menuChoice < 1 || menuChoice > 6) {
            System.out.print("Invalid choice. Please enter a valid choice (1-6): ");
            try {
                menuChoice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
                return;
            }
        }
        
        switch (menuChoice) {
            case 1:
                MenuProcessor.processMenu(new Appetizer());
                break;
            case 2:
                MenuProcessor.processMenu(new Sandwiches());
                break;
            case 3:
                MenuProcessor.processMenu(new Continental());
                break;
            case 4:
                MenuProcessor.processMenu(new Chinese());
                break;
            case 5:
                MenuProcessor.processMenu(new Desserts());
                break;
            case 6:
                return;
            default:
                System.out.println("Invalid choice.");
                break;
        }
    }
    
    public void start() {
        Scanner scanner = new Scanner(System.in);
        Hotel hotel = new Hotel();
        hotel.displayFront();
        
        Reservation roomManagement = new Reservation();  // Composition
        Cancellation cancelManager = new Cancellation();
        Manager manager = new Manager();
        int choice;
        
        do {
            roomManagement.initializeRooms();
            
            System.out.println("\n1. Reserve a room");
            System.out.println("2. Cancel a room");
            System.out.println("3. Buffet option");
            System.out.println("4. Show room status");
            System.out.println("5. Login as manager");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
                choice = -1;
            }
            
            while (choice < 1 || choice > 6) {
                System.out.print("Please enter a valid choice (1-6): ");
                try {
                    choice = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input.");
                    choice = -1;
                }
            }
            
            switch (choice) {
                case 1:
                    roomManagement.reserveRoom();
                    break;
                case 2:
                    cancelManager.cancelRoom(roomManagement);
                    break;
                case 3:
                    showBuffetOptions();
                    break;
                case 4:
                    roomManagement.showRoomStatus();
                    break;
                case 5:
                    manager.login();
                    break;
                case 6:
                    System.out.println("Exiting the program.");
                    break;
            }
        } while (choice != 6);
        
        scanner.close();
    }
}


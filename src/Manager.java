import java.io.*;
import java.util.Scanner;

// Manager class for administrative tasks
public class Manager {
    private String system_username;
    private int system_password;
    
    // Constructor initializing default credentials
    public Manager() {
        system_username = "user";
        system_password = 123456;
    }
    
    // Login method to authenticate manager
    public boolean login() {
        Scanner scanner = new Scanner(System.in);
        String username;
        int password;
        boolean isLoggedIn = false;
        
        System.out.print("Enter username: ");
        username = scanner.nextLine();
        
        System.out.print("Enter password: ");
        try {
            password = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid password format.");
            return false;
        }
        
        // Check if username and password match
        if (username.equals(system_username) && password == system_password) {
            System.out.println("\t\t\t\tWelcome Manager!");
            isLoggedIn = true;
            displayOptions();
        } else {
            System.out.println("Wrong username or password.");
        }
        
        return isLoggedIn;
    }
    
    // Display manager menu options
    public void displayOptions() {
        Scanner scanner = new Scanner(System.in);
        int choice;
        
        do {
            System.out.println("\nManager Menu:");
            System.out.println("1. Show Room Status");
            System.out.println("2. Add New Employee");
            System.out.println("3. Logout");
            System.out.print("Enter your choice: ");
            
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid choice.");
                choice = -1;
            }
            
            switch (choice) {
                case 1:
                    showRoomStatus();
                    break;
                case 2:
                    addEmployee();
                    break;
                case 3:
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid choice. Please choose again.");
            }
        } while (choice != 3);
    }
    
    // Display room status from file
    public void showRoomStatus() {
        int[] rooms = new int[101];
        
        try (Scanner scanner = new Scanner(new File("rooms.txt"))) {
            for (int i = 1; i <= 100 && scanner.hasNextInt(); i++) {
                rooms[i] = scanner.nextInt();
            }
            
            for (int i = 1; i <= 100; i++) {
                if (rooms[i] == 1) {
                    System.out.print("Room " + i + ": Not Available\t");
                } else {
                    System.out.print("Room " + i + ": Available\t");
                }
                if (i % 5 == 0) {
                    System.out.println();
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: Unable to open file!");
        }
    }
    
    // Add new employee information
    public void addEmployee() {
        Scanner scanner = new Scanner(System.in);
        String name;
        int id;
        long phone;
        
        System.out.print("Enter the name of the new employee: ");
        name = scanner.nextLine();
        
        System.out.print("Enter an ID for the new employee: ");
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
            return;
        }
        
        System.out.print("Enter the phone number of the new employee: ");
        try {
            phone = Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid phone number format.");
            return;
        }
        
        // Create Employes directory if it doesn't exist
        File employeeDir = new File("Employes");
        if (!employeeDir.exists()) {
            employeeDir.mkdir();
        }
        
        // Save employee information to separate files
        try (
            PrintWriter namesWriter = new PrintWriter(new FileWriter("Employes/names.txt", true));
            PrintWriter idsWriter = new PrintWriter(new FileWriter("Employes/ids.txt", true));
            PrintWriter phonesWriter = new PrintWriter(new FileWriter("Employes/phone_nums.txt", true))
        ) {
            namesWriter.println(name);
            idsWriter.println(id);
            phonesWriter.println(phone);
            
            System.out.println("\nEmployee added successfully.");
        } catch (IOException e) {
            System.out.println("Error: Unable to open file(s) to save employee information!");
        }
    }
}

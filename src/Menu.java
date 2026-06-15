import java.util.Scanner;

// Abstract Menu class - serves as base for all menu types
public abstract class Menu {
    protected float total;
    protected float price;
    public int h;
    
    // Pure abstract methods to enforce implementation in derived classes
    public abstract void showMenu();
    public abstract float calculateBill(float quantity);
}

// Appetizer class inheriting from Menu
class Appetizer extends Menu {
    
    public Appetizer() {
        price = 5;
    }
    
    @Override
    public void showMenu() {
        System.out.println("\nIn Appetizer, we have:");
        System.out.println("1. Buffalo wings");
        System.out.println("2. Sweet and Sour Wings");
        System.out.println("3. Chicken Spring Rolls");
    }
    
    @Override
    public float calculateBill(float quantity) {
        total = quantity * price;
        System.out.println("Your Bill is: $" + total);
        return total;
    }
}

// Sandwiches class inheriting from Menu
class Sandwiches extends Menu {
    
    public Sandwiches() {
        price = 6;
    }
    
    @Override
    public void showMenu() {
        System.out.println("\nIn Sandwiches, we have:");
        System.out.println("1. Egg Sandwich");
        System.out.println("2. Chicken Sandwich");
        System.out.println("3. Cheese Sandwich");
    }
    
    @Override
    public float calculateBill(float quantity) {
        total = quantity * price;
        System.out.println("Your Bill is: $" + total);
        return total;
    }
}

// Continental class inheriting from Menu
class Continental extends Menu {
    
    public Continental() {
        price = 7;
    }
    
    @Override
    public void showMenu() {
        System.out.println("\nIn Continental, we have:");
        System.out.println("1. Creamy White Chicken Lasagna");
        System.out.println("2. Spaghetti Pasta with Marinara Sauce");
        System.out.println("3. Peri Peri Chicken");
    }
    
    @Override
    public float calculateBill(float quantity) {
        total = quantity * price;
        System.out.println("Your Bill is: $" + total);
        return total;
    }
}

// Chinese class inheriting from Menu
class Chinese extends Menu {
    
    public Chinese() {
        price = 9;
    }
    
    @Override
    public void showMenu() {
        System.out.println("\nIn Chinese, we have:");
        System.out.println("1. Egg Fried Rice");
        System.out.println("2. Beef Chili Dry");
        System.out.println("3. Vegetable Fried Rice");
    }
    
    @Override
    public float calculateBill(float quantity) {
        total = quantity * price;
        System.out.println("Your Bill is: $" + total);
        return total;
    }
}

// Desserts class inheriting from Menu
class Desserts extends Menu {
    
    public Desserts() {
        price = 8;
    }
    
    @Override
    public void showMenu() {
        System.out.println("\nIn Desserts, we have:");
        System.out.println("1. Cream Caramel");
        System.out.println("2. Chocolate Lava");
        System.out.println("3. Fruit Trifle");
    }
    
    @Override
    public float calculateBill(float quantity) {
        total = quantity * price;
        System.out.println("Your Bill is: $" + total);
        return total;
    }
}

// Utility function to process menu selections
class MenuProcessor {
    static void processMenu(Menu menu) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        float quantity;
        
        menu.showMenu();
        
        do {
            System.out.print("Enter your choice: ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
                if (choice < 1 || choice > 3) {
                    System.out.println("Invalid choice. Please choose a number between 1 and 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please choose a number between 1 and 3.");
                choice = 0;
            }
        } while (choice < 1 || choice > 3);
        
        System.out.print("How many would you like to order? ");
        try {
            quantity = Float.parseFloat(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity. Setting to 1.");
            quantity = 1;
        }
        
        menu.calculateBill(quantity);
    }
}

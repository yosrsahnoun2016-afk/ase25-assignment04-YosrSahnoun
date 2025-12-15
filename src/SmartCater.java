
import java.util.*;

// Represents a meal with a name and list of ingredients
class Meal {
    String name;
    List<String> ingredients;

    // Constructor to create a meal
    Meal(String name, List<String> ingredients) {
        this.name = name;
        this.ingredients = ingredients;
    }

    // Display meal information
    void display() {
        System.out.println("- " + name + " (Ingredients: " + String.join(", ", ingredients) + ")");
    }
}

// Represents a user order for a meal
class Order {
    Meal meal;
    String status;

    // Constructor to create a new order with default status
    Order(Meal meal) {
        this.meal = meal;
        this.status = "CREATED";
    }
    // Display order information
    void display() {
        System.out.println("Order for " + meal.name + " | Status: " + status);
    }
}
public class SmartCater {

    // In-memory list of meals available
    static List<Meal> meals = new ArrayList<>();
    // In-memory list of user orders
    static List<Order> orders = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Initialize sample meals
        initializeMeals();
        boolean running = true;

        System.out.println("Welcome to SmartCater!");
        // Main menu loop
        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1. View Meals");
            System.out.println("2. Place Order");
            System.out.println("3. View Orders");
            System.out.println("4. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    viewMeals();
                    break;
                case "2":
                    placeOrder();
                    break;
                case "3":
                    viewOrders();
                    break;
                case "4":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }

        System.out.println("Goodbye!");
    }

    // Initialize sample meals with their ingredients
    static void initializeMeals() {
        List<String> pastaIngredients = List.of("Rice", "Vegetables", "Soy Sauce", "Egg");
        List<String> saladIngredients = List.of("Lettuce", "Tomato", "Avocado", "Dressing");
        List<String> veganBurgerIngredients = List.of("Vegan Patty", "Bun", "Lettuce", "Mayo");

        meals.add(new Meal("Rice", pastaIngredients));
        meals.add(new Meal("Salad", saladIngredients));
        meals.add(new Meal("Vegan Burger", veganBurgerIngredients));
    }
    // Display all available meals with their ingredients
    static void viewMeals() {
        System.out.println("\nAvailable Meals:");
        for (Meal meal : meals) {
            meal.display();
        }
    }
    // Prompt the user to select a meal and place an order
    static void placeOrder() {
        System.out.println("\nSelect a meal to order:");
        for (int i = 0; i < meals.size(); i++) {
            System.out.println((i + 1) + ". " + meals.get(i).name);
        }
        System.out.print("Enter meal number: ");
        try {
            int mealIndex = Integer.parseInt(scanner.nextLine()) - 1;
            if (mealIndex < 0 || mealIndex >= meals.size()) {
                System.out.println("Invalid meal number.");
                return;
            }
            Meal selectedMeal = meals.get(mealIndex);
            Order newOrder = new Order(selectedMeal);
            orders.add(newOrder);
            System.out.println("Order placed successfully for " + selectedMeal.name + "!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }
    // Display all orders placed in the current session
    static void viewOrders() {
        System.out.println("\nCurrent Orders:");
        if (orders.isEmpty()) {
            System.out.println("No orders yet.");
            return;
        }
        for (Order order : orders) {
            order.display();
        }
    }
}

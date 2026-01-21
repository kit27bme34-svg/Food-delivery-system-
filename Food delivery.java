import java.util.ArrayList;
import java.util.Scanner;

class FoodItem {
    int id;
    String name;
    double price;

    FoodItem(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

class Restaurant {
    String name;
    ArrayList<FoodItem> menu = new ArrayList<>();

    Restaurant(String name) {
        this.name = name;
    }

    void addFood(FoodItem food) {
        menu.add(food);
    }

    void showMenu() {
        System.out.println("\n--- Menu ---");
        for (FoodItem f : menu) {
            System.out.println(f.id + ". " + f.name + " - ₹" + f.price);
        }
    }

    FoodItem getFoodById(int id) {
        for (FoodItem f : menu) {
            if (f.id == id) {
                return f;
            }
        }
        return null;
    }
}

class Order {
    ArrayList<FoodItem> items = new ArrayList<>();

    void addItem(FoodItem item) {
        items.add(item);
    }

    void generateBill() {
        double total = 0;
        System.out.println("\n--- Bill ---");
        for (FoodItem item : items) {
            System.out.println(item.name + " - ₹" + item.price);
            total += item.price;
        }
        System.out.println("--------------------");
        System.out.println("Total Amount: ₹" + total);
        System.out.println("Thank you for ordering!");
    }
}

public class FoodDeliveryApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Restaurant restaurant = new Restaurant("Food Hub");

        restaurant.addFood(new FoodItem(1, "Burger", 120));
        restaurant.addFood(new FoodItem(2, "Pizza", 250));
        restaurant.addFood(new FoodItem(3, "Sandwich", 100));
        restaurant.addFood(new FoodItem(4, "Cold Drink", 50));

        Order order = new Order();

        System.out.println("Welcome to " + restaurant.name);
        restaurant.showMenu();

        char choice;
        do {
            System.out.print("\nEnter Food ID to order: ");
            int id = sc.nextInt();

            FoodItem item = restaurant.getFoodById(id);
            if (item != null) {
                order.addItem(item);
                System.out.println(item.name + " added to cart.");
            } else {
                System.out.println("Invalid Food ID!");
            }

            System.out.print("Do you want to order more? (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        order.generateBill();
        sc.close();
    }
}

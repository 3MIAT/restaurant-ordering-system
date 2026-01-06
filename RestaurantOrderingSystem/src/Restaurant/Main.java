/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Restaurant;
import decorators.ExtraCheeseDecorator;
import decorators.SauceDecorator;
import decorators.ToppingsDecorator;
import facade.RestaurantFacade;
import factories.MenuItemFactory;
import factories.abstractfactory.MenuFactory;
import models.MenuItem;
import models.Order;
import models.OrderType;
import strategies.CreditCardPayment;
import strategies.Discount.ChickenDiscountStrategy;
import strategies.Discount.DiscountStrategy;
import strategies.Discount.MeatDiscountStrategy;
import strategies.Discount.NoDiscountStrategy;
import strategies.Discount.PizzaDiscountStrategy;
import strategies.PaymentStrategy;
import java.util.Scanner;
import strategies.CashPayment;
import strategies.MobileWalletPayment;
/**
 *
 * @author mahmoud
 */

/**
 * Main Application - Demonstrates all design patterns
 */

public class Main {

    /**
     * @param args the command line arguments
     */
    private static final Scanner scanner = new Scanner(System.in);
    private static final RestaurantFacade restaurant = new RestaurantFacade();
    
    public static void main(String[] args) {

    
        displayWelcome();
        
        boolean continueOrdering = true;
        
        while (continueOrdering) {
            try {
                // Step 1: Select Order Type
                OrderType orderType = selectOrderType();
                Order order = restaurant.createOrder(orderType);
                
                // Step 2: Select Menu Type
                MenuFactory menuFactory = selectMenuType();
                
                // Step 3: Add Items to Order
                addItemsToOrder(order, menuFactory);
                
                // Step 4: Review Order
                if (order.getItems().isEmpty()) {
                    System.out.println("\n❌ No items in order. Order cancelled.");
                    continue;
                }
                
                reviewOrder(order);
                
                // Step 5: Select Discount
                DiscountStrategy discount = selectDiscount();
                
                // Step 6: Select Payment Method
                PaymentStrategy payment = selectPaymentMethod();
                
                // Step 7: Confirm and Process Order
                if (confirmOrder()) {
                    restaurant.processCompleteOrder(order, payment, discount);
                    System.out.println("\n✅ Thank you for your order!");
                } else {
                    System.out.println("\n❌ Order cancelled.");
                }
                
                // Ask if user wants to place another order
                continueOrdering = askContinue();
                
            } catch (Exception e) {
                System.out.println("\n❌ Error: " + e.getMessage());
                System.out.println("Let's start over...\n");
            }
        }
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("Thank you for using our Restaurant System!");
        System.out.println("Have a great day! 👋");
        System.out.println("=".repeat(60));
        scanner.close();
    }
    
    private static void displayWelcome() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🍽️  WELCOME TO RESTAURANT ORDERING SYSTEM  🍽️");
        System.out.println("=".repeat(60));
        System.out.println("Place your order!");
        System.out.println("=".repeat(60));
    }
    
    private static OrderType selectOrderType() {
        System.out.println("\n📋 SELECT ORDER TYPE:");
        System.out.println("1. Dine-in");
        System.out.println("2. Delivery");
        System.out.println("3. Takeaway");
        System.out.print("\nEnter your choice (1-3): ");
        
        int choice = getIntInput(1, 3);
        
        OrderType type;
        type = switch (choice) {
            case 1 -> OrderType.DINE_IN;
            case 2 -> OrderType.DELIVERY;
            case 3 -> OrderType.TAKEAWAY;
            default -> OrderType.DINE_IN;
        };
        
        System.out.println("✅ Selected: " + type.getDisplayName());
        return type;
    }
    
    private static MenuFactory selectMenuType() {
        System.out.println("\n🍴 SELECT MENU TYPE:");
        System.out.println("1. Vegetarian Menu");
        System.out.println("2. Non-Vegetarian Menu");
        System.out.println("3. Kids Menu");
        System.out.print("\nEnter your choice (1-3): ");
        
        int choice = getIntInput(1, 3);
        
        MenuFactory factory;
        String menuName;
        switch (choice) {
            case 1 -> {
                factory = restaurant.getMenuFactory("vegetarian");
                menuName = "Vegetarian";
            }
            case 2 -> {
                factory = restaurant.getMenuFactory("non-vegetarian");
                menuName = "Non-Vegetarian";
            }
            case 3 -> {
                factory = restaurant.getMenuFactory("kids");
                menuName = "Kids";
            }
            default -> {
                factory = restaurant.getMenuFactory("vegetarian");
                menuName = "Vegetarian";
            }
        }
        
        System.out.println("✅ Selected: " + menuName + " Menu");
        return factory;
    }
    
    private static void addItemsToOrder(Order order, MenuFactory menuFactory) {
        boolean addingItems = true;
        
        while (addingItems) {
            System.out.println("\n🍽️  ADD ITEMS TO YOUR ORDER:");
            System.out.println("1. Add Main Dish");
            System.out.println("2. Add Side Dish");
            System.out.println("3. Done adding items");
            System.out.print("\nEnter your choice (1-3): ");
            
            int choice = getIntInput(1, 3);
            
            switch (choice) {
                case 1 -> addDishToOrder(order, menuFactory.createMainDishFactory(), "Main Dish");
                case 2 -> addDishToOrder(order, menuFactory.createSideDishFactory(), "Side Dish");
                case 3 -> addingItems = false;
            }
        }
    }
    
    private static void addDishToOrder(Order order, MenuItemFactory factory, String dishType) {
        System.out.println("\n📖 SELECT " + dishType.toUpperCase() + " VARIANT:");
        
        // Display variants based on factory type
        String factoryName = factory.getClass().getSimpleName();
        String[] variants = getVariantsForFactory(factoryName);
        
        for (int i = 0; i < variants.length; i++) {
            System.out.println((i + 1) + ". " + variants[i]);
        }
        System.out.print("\nEnter your choice (1-" + variants.length + "): ");
        
        int choice = getIntInput(1, variants.length);
        MenuItem item = factory.createItem(variants[choice - 1]);
        
        System.out.println("\n✅ Selected: " + item.getName() + " - $" + String.format("%.2f", item.getPrice()));
        
        // Ask for customizations
        item = addCustomizations(item);
        
        order.addItem(item);
        System.out.println("✅ Item added to order!");
    }
    
    private static String[] getVariantsForFactory(String factoryName) {
        return switch (factoryName) {
            case "PizzaFactory" -> new String[]{"Italian", "Eastern", "Classic"};
            case "BurgerFactory" -> new String[]{"Classic", "Cheese", "Deluxe"};
            case "SaladFactory" -> new String[]{"Caesar", "Greek", "Garden"};
            case "ChickenFactory" -> new String[]{"Grilled", "Fried", "Roasted"};
            case "MeatFactory" -> new String[]{"Steak", "Ribs", "Lamb"};
            default -> new String[]{"Classic"};
        };
    }
    
    private static MenuItem addCustomizations(MenuItem item) {
        boolean addingCustomizations = true;
        
        while (addingCustomizations) {
            System.out.println("\n🎨 CUSTOMIZE YOUR ITEM:");
            System.out.println("1. Add Extra Cheese (+$2.00)");
            System.out.println("2. Add Sauce (+$1.50)");
            System.out.println("3. Add Topping (+$1.00)");
            System.out.println("4. No more customizations");
            System.out.print("\nEnter your choice (1-4): ");
            
            int choice = getIntInput(1, 4);
            
            switch (choice) {
                case 1 -> {
                    item = new ExtraCheeseDecorator(item);
                    System.out.println("✅ Added Extra Cheese!");
                }
                case 2 -> {
                    System.out.print("Enter sauce type (e.g., BBQ, Pepper, Ranch): ");
                    String sauce = scanner.nextLine().trim();
                    if (sauce.isEmpty()) sauce = "Special";
                    item = new SauceDecorator(item, sauce);
                    System.out.println("✅ Added " + sauce + " Sauce!");
                }
                case 3 -> {
                    System.out.print("Enter topping (e.g., Olives, Mushrooms, Bacon): ");
                    String topping = scanner.nextLine().trim();
                    if (topping.isEmpty()) topping = "Special";
                    item = new ToppingsDecorator(item, topping);
                    System.out.println("✅ Added " + topping + "!");
                }
                case 4 -> addingCustomizations = false;
            }
            
            if (addingCustomizations && choice != 4) {
                System.out.println("\nCurrent item: " + item.getName() + " - $" + String.format("%.2f", item.getPrice()));
            }
        }
        
        return item;
    }
    
    private static void reviewOrder(Order order) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("📋 ORDER REVIEW");
        System.out.println("=".repeat(60));
        System.out.println("Order Type: " + order.getOrderType().getDisplayName());
        System.out.println("\nItems in your order:");
        
        int index = 1;
        for (MenuItem item : order.getItems()) {
            System.out.printf("%d. %s - $%.2f (%s)%n", 
                index++, item.getName(), item.getPrice(), item.getCategory());
        }
        
        double subtotal = order.calculateSubtotal();
        System.out.printf("\nSubtotal: $%.2f%n", subtotal);
        System.out.println("=".repeat(60));
    }
    
    private static DiscountStrategy selectDiscount() {
        System.out.println("\n💰 SELECT DISCOUNT (if applicable):");
        System.out.println("1. No Discount");
        System.out.println("2. Chicken Discount (15% off Chicken dishes)");
        System.out.println("3. Meat Discount (20% off Meat dishes)");
        System.out.println("4. Pizza Discount (10% off Pizza)");
        System.out.print("\nEnter your choice (1-4): ");
        
        int choice = getIntInput(1, 4);
        
        DiscountStrategy discount;
        discount = switch (choice) {
            case 2 -> new ChickenDiscountStrategy();
            case 3 -> new MeatDiscountStrategy();
            case 4 -> new PizzaDiscountStrategy();
            default -> new NoDiscountStrategy();
        };
        
        System.out.println("✅ Selected: " + discount.getDescription());
        return discount;
    }
    
    private static PaymentStrategy selectPaymentMethod() {
        System.out.println("\n💳 SELECT PAYMENT METHOD:");
        System.out.println("1. Cash");
        System.out.println("2. Credit Card");
        System.out.println("3. Mobile Wallet");
        System.out.print("\nEnter your choice (1-3): ");
        
        int choice = getIntInput(1, 3);
        
        PaymentStrategy payment;
        switch (choice) {
            case 1 -> {
                payment = new CashPayment();
                System.out.println("✅ Selected: Cash Payment");
            }
            case 2 -> {
                System.out.print("Enter credit card number: ");
                String cardNumber = scanner.nextLine().trim();
                if (cardNumber.isEmpty() || cardNumber.length() < 4) {
                    cardNumber = "1234567812345678";
                }
                payment = new CreditCardPayment(cardNumber);
                System.out.println("✅ Selected: Credit Card Payment");
            }
            case 3 -> {
                System.out.print("Enter wallet ID (e.g., phone number): ");
                String walletId = scanner.nextLine().trim();
                if (walletId.isEmpty()) {
                    walletId = "user@wallet";
                }
                payment = new MobileWalletPayment(walletId);
                System.out.println("✅ Selected: Mobile Wallet Payment");
            }
            default -> payment = new CashPayment();
        }
        
        return payment;
    }
    
    private static boolean confirmOrder() {
        System.out.println("\n" + "=".repeat(60));
        System.out.print("🔔 Confirm and place order? (yes/no): ");
        String response = scanner.nextLine().trim().toLowerCase();
        return response.equals("yes") || response.equals("y");
    }
    
    private static boolean askContinue() {
        System.out.println("\n" + "=".repeat(60));
        System.out.print("📝 Would you like to place another order? (yes/no): ");
        String response = scanner.nextLine().trim().toLowerCase();
        return response.equals("yes") || response.equals("y");
    }
    
    private static int getIntInput(int min, int max) {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.print("Invalid choice. Please enter a number between " + min + " and " + max + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
}

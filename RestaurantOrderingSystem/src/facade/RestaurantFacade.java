/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package facade;

import factories.abstractfactory.KidsMenuFactory;
import factories.abstractfactory.MenuFactory;
import factories.abstractfactory.NonVegetarianMenuFactory;
import factories.abstractfactory.VegetarianMenuFactory;
import models.Order;
import models.OrderType;
import observers.KitchenObserver;
import observers.WaiterObserver;
import strategies.Discount.DiscountStrategy;
import strategies.PaymentStrategy;
import workflow.OrderingWorkflow;
import workflow.StandardOrderingWorkflow;

/**
 * RestaurantFacade - Simplified interface for restaurant operations
 * 
 * This class implements the Facade Pattern, providing a simplified interface
 * to the complex restaurant subsystems (factories, observers, workflow).
 * Clients interact only with this facade instead of multiple subsystems.
 * 
 * Design Pattern: Facade Pattern
 * SOLID Principles:
 *   - Single Responsibility: Coordinates subsystems but doesn't contain business logic
 *   - Dependency Inversion: Depends on abstractions (interfaces) not concrete classes
 * 
 * Benefits:
 *   - Reduces complexity for clients
 *   - Loose coupling between subsystems
 *   - Easy to modify internal implementations without affecting clients
 * 
 * Subsystems coordinated:
 *   - Observer system (Kitchen, Waiter)
 *   - Factory system (Menu creation)
 *   - Workflow system (Order processing)
 * 
 * @author Mahmoud
 */

public class RestaurantFacade {
    private final KitchenObserver kitchen;
    private final WaiterObserver waiter;
    private final OrderingWorkflow workflow;
    
    public RestaurantFacade() {
        this.kitchen = new KitchenObserver();
        this.waiter = new WaiterObserver();
        this.workflow = new StandardOrderingWorkflow();
    }
    
     /**
     * Simplified method to create orders with observers attached
     * Hides complexity of observer registration
     * 
     * @param orderType type of order (dine-in, delivery, takeaway)
     * @return fully configured Order object
     */
    public Order createOrder(OrderType orderType) {
        Order order = new Order(orderType);
        order.attachObserver(kitchen);
        order.attachObserver(waiter);
        return order;
    }
    
    /**
     * Get menu factory based on menu type
     * @param menuType
     * @return 
     */
    public MenuFactory getMenuFactory(String menuType) {
        return switch (menuType.toLowerCase()) {
            case "vegetarian" -> new VegetarianMenuFactory();
            case "non-vegetarian" -> new NonVegetarianMenuFactory();
            case "kids" -> new KidsMenuFactory();
            default -> new VegetarianMenuFactory();
        };
    }
    
    /**
     * Process complete order workflow
     * @param order
     * @param payment
     * @param discount
     */
    public void processCompleteOrder(Order order, PaymentStrategy payment, 
                                    DiscountStrategy discount) {
        workflow.processOrder(order, payment, discount);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package observers;

import java.util.List;
import models.MenuItem;

/**
 * OrderObserver - Observer interface for order notifications
 * 
 * This interface implements the Observer Pattern, allowing different systems
 * (Kitchen, Waiter, etc.) to be notified when orders are placed without
 * tight coupling to the Order class.
 * 
 * Design Pattern: Observer Pattern
 * SOLID Principles:
 *   - Open/Closed: New observers can be added without modifying Order class
 *   - Dependency Inversion: Order depends on this interface, not concrete observers
 * 
 * Real-world benefit: Kitchen and waiter systems can react to orders
 * independently without the Order class knowing their implementation details.
 * 
 * @author Mahmoud
 */

public interface OrderObserver {
    /**
     * Called when a new order is placed
     * @param orderId unique identifier for the order
     * @param items list of menu items in the order
     */
    void update(int orderId, List<MenuItem> items);    
}

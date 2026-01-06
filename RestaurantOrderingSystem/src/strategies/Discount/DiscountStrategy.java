/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package strategies.Discount;

import java.util.List;
import models.MenuItem;

/**
 * DiscountStrategy - Strategy interface for discount calculations
 * 
 * This interface implements the Strategy Pattern for discount calculations.
 * Different discount strategies (category-based, promotional, seasonal) can
 * be applied without modifying the order processing logic.
 * 
 * Design Pattern: Strategy Pattern
 * SOLID Principles:
 *   - Single Responsibility: Each strategy only handles one discount type
 *   - Open/Closed: New discount strategies can be added easily
 * 
 * Marketing benefit: Restaurant can easily run promotions by adding new
 * discount strategies without changing core business logic.
 * 
 * @author Mahmoud
 */
public interface DiscountStrategy {
    /**
     * Calculates discount amount based on this strategy's rules
     * @param items list of menu items to calculate discount for
     * @return discount amount in dollars
     */
    double calculateDiscount(List<MenuItem> items);
    
    /**
     * Returns human-readable description of this discount
     * @return discount description (e.g., "15% off Chicken dishes")
     */
    String getDescription();
}
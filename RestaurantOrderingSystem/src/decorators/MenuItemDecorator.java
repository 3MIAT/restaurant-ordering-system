/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decorators;

import models.MenuItem;

/**
 * MenuItemDecorator - Abstract decorator for menu items
 * 
 * This class implements the Decorator Pattern, allowing us to add features
 * to menu items dynamically without modifying the original classes. Customers
 * can stack multiple add-ons (cheese, sauce, toppings) on any menu item.
 * 
 * Design Pattern: Decorator Pattern (Abstract Decorator)
 * SOLID Principles:
 *   - Open/Closed: Open for extension (new decorators), closed for modification
 *   - Single Responsibility: Only handles decoration delegation
 * 
 * @author Mahmoud
 */

public abstract class MenuItemDecorator implements MenuItem {
    protected MenuItem wrappedItem;
    
    /**
     * Constructor wraps an existing menu item
     * @param item the menu item to decorate
     */
    public MenuItemDecorator(MenuItem item) {
        this.wrappedItem = item;
    }
    
    // Default implementation delegates to wrapped item
    // Concrete decorators override these to add their functionality
    
    @Override
    public String getName() {
        return wrappedItem.getName();
    }
    
    @Override
    public double getPrice() {
        return wrappedItem.getPrice();
    }
    
    @Override
    public String getCategory() {
        return wrappedItem.getCategory();
    }
}

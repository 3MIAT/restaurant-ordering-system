/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factories;

import models.MenuItem;


/**
 * Factory Method Pattern - Abstract Creator
 * Defines interface for creating menu items with variants
 */

/**
 * MenuItemFactory - Abstract creator for menu items
 * 
 * This abstract class defines the Factory Method Pattern. Each subclass
 * (PizzaFactory, BurgerFactory, etc.) implements the creation logic for
 * their specific menu items with different variants.
 * 
 * Design Pattern: Factory Method Pattern
 * SOLID Principles:
 *   - Dependency Inversion: Depends on MenuItem abstraction, not concrete classes
 *   - Open/Closed: New item types can be added without modifying existing code
 * 
 * Example Usage:
 *   MenuItemFactory factory = new PizzaFactory();
 *   MenuItem pizza = factory.createItem("Italian");
 * 
 * @author Mahmoud
 */

public abstract class MenuItemFactory {
    /**
     * Factory method to create menu items
     * @param variant the variant type (e.g., "Italian", "Classic")
     * @return MenuItem instance
     */
    public abstract MenuItem createItem(String variant);
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package models;


/**
 * MenuItem Interface - Base component for all menu items
 * 
 * This interface is the foundation of our menu system and serves as the
 * Component in the Decorator Pattern. It allows us to treat both simple
 * menu items and decorated items uniformly.
 * 
 * Design Pattern: Decorator Pattern (Component)
 * SOLID Principle: Interface Segregation - Only essential methods
 * 
 * @author Mahmoud
 * @version 1.0
 */

public interface MenuItem {
    /**
     * Get the name of the menu item
     * @return item name
     */
    String getName();
    /**
     * Get the price of the menu item
     * @return item price
     */
    double getPrice();
    /**
     * Get the category of the menu item 
     * @return item category (Pizza, Burger, Chicken, Meat, Salad)
     */
    String getCategory();
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package factories.abstractfactory;

import factories.MenuItemFactory;

/**
 * MenuFactory - Abstract factory for menu families
 * 
 * This interface implements the Abstract Factory Pattern, creating families
 * of related menu items. Each menu type (Vegetarian, Non-Vegetarian, Kids)
 * produces compatible main dishes and side dishes together.
 * 
 * Design Pattern: Abstract Factory Pattern
 * SOLID Principles:
 *   - Single Responsibility: Only responsible for creating factory families
 *   - Dependency Inversion: Clients depend on this interface, not concrete factories
 * 
 * Example:
 *   MenuFactory vegMenu = new VegetarianMenuFactory();
 *   MenuItemFactory mainFactory = vegMenu.createMainDishFactory(); // Returns PizzaFactory
 *   MenuItemFactory sideFactory = vegMenu.createSideDishFactory(); // Returns SaladFactory
 * 
 * @author Mahmoud
 */
public interface MenuFactory {
    /**
     * Creates factory for main dish items
     * @return factory that produces main dishes for this menu type
     */
    MenuItemFactory createMainDishFactory();
    
    /**
     * Creates factory for side dish items
     * @return factory that produces side dishes for this menu type
     */
    MenuItemFactory createSideDishFactory();
    
    /**
     * Returns the display name of this menu type
     * @return menu type name (e.g., "Vegetarian Menu")
     */
    String getMenuType();
}

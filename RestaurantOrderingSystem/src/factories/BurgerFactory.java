/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factories;

import models.Burger;
import models.MenuItem;

/**
 *
 * @author mahmoud
 */
public class BurgerFactory extends MenuItemFactory {
    @Override
    public MenuItem createItem(String variant) {
        return switch (variant.toLowerCase()) {
            case "classic" -> new Burger("Classic Burger", 8.99);
            case "cheese" -> new Burger("Cheese Burger", 9.99);
            case "deluxe" -> new Burger("Deluxe Burger", 11.99);
            default -> new Burger("Classic Burger", 8.99);
        };
    }
}

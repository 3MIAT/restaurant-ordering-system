/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factories;

import models.ChickenDish;
import models.MenuItem;

/**
 *
 * @author mahmoud
 */
public class ChickenFactory extends MenuItemFactory {
    @Override
    public MenuItem createItem(String variant) {
        return switch (variant.toLowerCase()) {
            case "grilled" -> new ChickenDish("Grilled Chicken", 13.99);
            case "fried" -> new ChickenDish("Fried Chicken", 12.99);
            case "roasted" -> new ChickenDish("Roasted Chicken", 14.99);
            default -> new ChickenDish("Grilled Chicken", 13.99);
        };
    }
}

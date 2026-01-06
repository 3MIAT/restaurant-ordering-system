/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factories;

import models.MenuItem;
import models.Pizza;

/**
 *
 * @author mahmoud
 */
public class PizzaFactory extends MenuItemFactory {
    @Override
    public MenuItem createItem(String variant) {
        return switch (variant.toLowerCase()) {
            case "italian" -> new Pizza("Italian Pizza", 12.99);
            case "eastern" -> new Pizza("Eastern Pizza", 11.99);
            case "classic" -> new Pizza("Classic Pizza", 10.99);
            default -> new Pizza("Classic Pizza", 10.99);
        };
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factories;

import models.MeatDish;
import models.MenuItem;

/**
 *
 * @author mahmoud
 */
public class MeatFactory extends MenuItemFactory {
    @Override
    public MenuItem createItem(String variant) {
        return switch (variant.toLowerCase()) {
            case "steak" -> new MeatDish("Steak", 18.99);
            case "ribs" -> new MeatDish("BBQ Ribs", 16.99);
            case "lamb" -> new MeatDish("Lamb Chops", 19.99);
            default -> new MeatDish("Steak", 18.99);
        };
    }
}

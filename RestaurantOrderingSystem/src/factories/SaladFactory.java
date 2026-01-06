/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factories;

import models.MenuItem;
import models.Salad;

/**
 *
 * @author mahmoud
 */
public class SaladFactory extends MenuItemFactory {
    @Override
    public MenuItem createItem(String variant) {
        return switch (variant.toLowerCase()) {
            case "caesar" -> new Salad("Caesar Salad", 7.99);
            case "greek" -> new Salad("Greek Salad", 8.99);
            case "garden" -> new Salad("Garden Salad", 6.99);
            default -> new Salad("Garden Salad", 6.99);
        };
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategies.Discount;

import java.util.List;
import models.MenuItem;

/**
 *
 * @author mahmoud
 */
public class ChickenDiscountStrategy implements DiscountStrategy {
    @Override
    public double calculateDiscount(List<MenuItem> items) {
        return items.stream()
                .filter(item -> "Chicken".equals(item.getCategory()))
                .mapToDouble(item -> item.getPrice() * 0.15)
                .sum();
    }
    
    @Override
    public String getDescription() {
        return "15% off on Chicken dishes";
    }
}

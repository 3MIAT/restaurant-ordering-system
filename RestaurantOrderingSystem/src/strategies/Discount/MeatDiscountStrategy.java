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
public class MeatDiscountStrategy implements DiscountStrategy {
    @Override
    public double calculateDiscount(List<MenuItem> items) {
        return items.stream()
                .filter(item -> "Meat".equals(item.getCategory()))
                .mapToDouble(item -> item.getPrice() * 0.20)
                .sum();
    }
    
    @Override
    public String getDescription() {
        return "20% off on Meat dishes";
    }
}

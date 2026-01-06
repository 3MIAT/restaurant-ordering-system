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
public class NoDiscountStrategy implements DiscountStrategy {
    @Override
    public double calculateDiscount(List<MenuItem> items) {
        return 0.0;
    }
    
    @Override
    public String getDescription() {
        return "No discount applied";
    }
}

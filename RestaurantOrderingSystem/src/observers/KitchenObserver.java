/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observers;

import java.util.List;
import models.MenuItem;

/**
 *
 * @author mahmoud
 */
public class KitchenObserver implements OrderObserver {
    @Override
    public void update(int orderId, List<MenuItem> items) {
        System.out.println("\n[KITCHEN] New Order #" + orderId + " received!");
        System.out.println("Items to prepare:");
        for (MenuItem item : items) {
            System.out.println("  - " + item.getName());
        }
    }
}

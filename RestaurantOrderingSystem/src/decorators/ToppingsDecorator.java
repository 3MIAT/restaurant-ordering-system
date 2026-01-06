/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decorators;

import models.MenuItem;

/**
 *
 * @author mahmoud
 */
public class ToppingsDecorator extends MenuItemDecorator {
    private final String topping;
    
    public ToppingsDecorator(MenuItem item, String topping) {
        super(item);
        this.topping = topping;
    }
    
    @Override
    public String getName() {
        return wrappedItem.getName() + " + " + topping;
    }
    
    @Override
    public double getPrice() {
        return wrappedItem.getPrice() + 1.00;
    }
}

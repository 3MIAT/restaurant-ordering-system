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
public class ExtraCheeseDecorator extends MenuItemDecorator{
    public ExtraCheeseDecorator(MenuItem item) {
        super(item);
    }
    
    @Override
    public String getName() {
        return wrappedItem.getName() + " + Extra Cheese";
    }
    
    @Override
    public double getPrice() {
        return wrappedItem.getPrice() + 2.00;
    }
}

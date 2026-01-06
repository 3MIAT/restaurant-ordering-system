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
public class SauceDecorator extends MenuItemDecorator {
    private final String sauceType;
    
    public SauceDecorator(MenuItem item, String sauceType) {
        super(item);
        this.sauceType = sauceType;
    }
    
    @Override
    public String getName() {
        return wrappedItem.getName() + " + " + sauceType + " Sauce";
    }
    
    @Override
    public double getPrice() {
        return wrappedItem.getPrice() + 1.50;
    }
}

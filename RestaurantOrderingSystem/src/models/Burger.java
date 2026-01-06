/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author mahmoud
 */
public class Burger implements MenuItem {
    private final String name;
    private final double price;
    
    public Burger(String name, double price) {
        this.name = name;
        this.price = price;
    }
    
    @Override
    public String getName() {
        return name;
    }
    
    @Override
    public double getPrice() {
        return price;
    }
    
    @Override
    public String getCategory() {
        return "Burger";
    }
    
    @Override
    public String toString() {
        return String.format("%s - $%.2f [%s]", name, price, getCategory());
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author mahmoud
 */
public class Pizza implements MenuItem {
    private final String name;
    private final double price;
   
    public Pizza(String name, double price)
    {
        this.name = name;
        this.price = price;
    }
    
    @Override
    public String getName(){
        return name;
    }
    
    @Override
    public double getPrice() {
        return price;
    }
    
    @Override
    public String getCategory() {
        return "Pizza";
    }
    
    @Override
    public String toString(){
        return String.format("%s - $%.2f [%s]", name, price, getCategory());
    }
}

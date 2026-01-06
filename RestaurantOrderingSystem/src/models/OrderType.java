/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package models;

/**
 *
 * @author mahmoud
 */
/**
 * Enumeration for different order types
 */
public enum OrderType {
    DINE_IN("Dine-in"),
    DELIVERY("Delivery"),
    TAKEAWAY("Takeaway");
    
    private final String displayName;
    
    OrderType(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
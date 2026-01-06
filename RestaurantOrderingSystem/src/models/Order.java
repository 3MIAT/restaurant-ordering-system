/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.ArrayList;
import java.util.List;
import observers.OrderObserver;

/**
 * Order - Represents a customer order and manages observers
 * 
 * This class is the Subject in the Observer Pattern. It maintains a list
 * of observers and notifies them when the order is placed. This demonstrates
 * loose coupling between the order and notification systems.
 * 
 * Design Pattern: Observer Pattern (Subject)
 * SOLID Principles:
 *   - Single Responsibility: Manages order items and observer notification
 *   - Open/Closed: New observers can be added without modifying this class
 * 
 * @author Mahmoud
 */
public class Order {
    private static int orderCounter = 1000;
    
    private final int orderId;
    private final List<MenuItem> items;
    private final OrderType orderType;
    private final List<OrderObserver> observers;
    
    /**
     * Constructor creates new order with unique ID
     * @param orderType type of order (dine-in, delivery, takeaway)
     */
    
    public Order(OrderType orderType) {
        this.orderId = ++orderCounter;
        this.items = new ArrayList<>();
        this.orderType = orderType;
        this.observers = new ArrayList<>();
    }
    
    /**
     * Adds item to order
     * @param item menu item to add (can be decorated with add-ons)
     */
    
    public void addItem(MenuItem item) {
        items.add(item);
    }
    
    public List<MenuItem> getItems() {
        return new ArrayList<>(items);
    }
    
    public int getOrderId() {
        return orderId;
    }
    
    public OrderType getOrderType() {
        return orderType;
    }
    
    public void attachObserver(OrderObserver observer) {
        observers.add(observer);
    }
    
    public void notifyObservers() {
        for (OrderObserver observer : observers) {
            observer.update(orderId, items);
        }
    }
    
    public double calculateSubtotal() {
        return items.stream().mapToDouble(MenuItem::getPrice).sum();
    }
}

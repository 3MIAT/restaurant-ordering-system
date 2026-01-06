/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package workflow;

import models.MenuItem;
import models.Order;
import strategies.Discount.DiscountStrategy;
import strategies.PaymentStrategy;

/**
 * OrderingWorkflow - Abstract class defining order processing template
 * 
 * This class implements the Template Method Pattern, defining the skeleton
 * of the order processing algorithm. The workflow steps are fixed, but
 * specific implementations can customize certain steps.
 * 
 * Design Pattern: Template Method Pattern
 * SOLID Principles:
 *   - Open/Closed: Workflow is fixed but allows customization through inheritance
 *   - Template Method: Prevents code duplication across different workflow types
 * 
 * Workflow Steps:
 *   1. Display menu
 *   2. Show order items
 *   3. Select order type
 *   4. Calculate totals
 *   5. Apply taxes
 *   6. Apply discounts
 *   7. Generate receipt
 *   8. Process payment
 *   9. Place order
 * 
 * @author Mahmoud
 */

public abstract class OrderingWorkflow {
    /**
     * Template method - defines the order processing algorithm
     * This method is final to prevent subclasses from changing the workflow
     * 
     * @param order the customer's order
     * @param payment selected payment strategy
     * @param discount selected discount strategy
     */
    public final void processOrder(Order order, PaymentStrategy payment, DiscountStrategy discount) {
        displayMenu();
        showOrderItems(order);
        selectOrderType(order);
        double subtotal = calculateTotals(order);
        double tax = applyTaxes(subtotal);
        double discountAmount = applyDiscounts(order, discount);
        double finalTotal = subtotal + tax - discountAmount;
        generateReceipt(order, subtotal, tax, discountAmount, finalTotal, discount);
        processPayment(payment, finalTotal);
        placeOrder(order);
    }
    
    // Abstract method - subclasses must implement
    protected abstract void displayMenu();
    
    // Concrete methods with default implementation
    protected void showOrderItems(Order order) {
        System.out.println("\n--- Order Items ---");
        int idx = 1;
        for (MenuItem item : order.getItems()) {
            System.out.printf("%d. %s - $%.2f (%s)%n", 
                idx++, item.getName(), item.getPrice(), item.getCategory());
        }
    }
    
    protected void selectOrderType(Order order) {
        System.out.println("\nOrder Type: " + order.getOrderType().getDisplayName());
    }
    
    protected double calculateTotals(Order order) {
        double subtotal = order.calculateSubtotal();
        System.out.printf("%nSubtotal: $%.2f%n", subtotal);
        return subtotal;
    }
    
    protected double applyTaxes(double subtotal) {
        double tax = subtotal * 0.08;
        System.out.printf("Tax (8%%): $%.2f%n", tax);
        return tax;
    }
    
    protected double applyDiscounts(Order order, DiscountStrategy discount) {
        double discountAmount = discount.calculateDiscount(order.getItems());
        if (discountAmount > 0) {
            System.out.printf("Discount (%s): -$%.2f%n", 
                discount.getDescription(), discountAmount);
        }
        return discountAmount;
    }
    
    protected void generateReceipt(Order order, double subtotal, double tax, 
                                   double discount, double total, DiscountStrategy discountStrategy) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("RECEIPT - Order #" + order.getOrderId());
        System.out.println("=".repeat(50));
        System.out.println("Order Type: " + order.getOrderType().getDisplayName());
        System.out.println("\nItems:");
        for (MenuItem item : order.getItems()) {
            System.out.printf("  %s: $%.2f%n", item.getName(), item.getPrice());
        }
        System.out.printf("%nSubtotal: $%.2f%n", subtotal);
        System.out.printf("Tax: $%.2f%n", tax);
        if (discount > 0) {
            System.out.printf("Discount: -$%.2f%n", discount);
        }
        System.out.printf("%nTOTAL: $%.2f%n", total);
        System.out.println("=".repeat(50));
    }
    
    protected void processPayment(PaymentStrategy payment, double amount) {
        System.out.println("\nProcessing payment...");
        payment.pay(amount);
    }
    
    protected void placeOrder(Order order) {
        System.out.println("\nPlacing order #" + order.getOrderId() + "...");
        order.notifyObservers();
        System.out.println("\nOrder #" + order.getOrderId() + " successfully placed!");
    }

    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package strategies;

/**
 * PaymentStrategy - Strategy interface for payment methods
 * 
 * This interface implements the Strategy Pattern, allowing different payment
 * algorithms (Cash, Credit Card, Mobile Wallet) to be used interchangeably
 * at runtime without changing the checkout code.
 * 
 * Design Pattern: Strategy Pattern
 * SOLID Principles:
 *   - Open/Closed: New payment methods can be added without modifying existing code
 *   - Liskov Substitution: Any payment strategy can substitute another
 * 
 * Business benefit: Easy to add new payment methods (crypto, bank transfer)
 * as business requirements evolve.
 * 
 * @author Mahmoud
 */
public interface PaymentStrategy {
    /**
     * Processes payment using this strategy's algorithm
     * @param amount total amount to be paid
     * @return true if payment successful, false otherwise
     */
    boolean pay(double amount);
    
    /**
     * Returns the name of this payment method for display
     * @return payment type (e.g., "Cash", "Credit Card")
     */
    String getPaymentType();
}

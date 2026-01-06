/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategies;

/**
 *
 * @author mahmoud
 */
public class CashPayment implements PaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.printf("Paid $%.2f in Cash%n", amount);
        return true;
    }
    
    @Override
    public String getPaymentType() {
        return "Cash";
    }
}

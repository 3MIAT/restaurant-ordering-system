/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategies;

/**
 *
 * @author mahmoud
 */
public class MobileWalletPayment implements PaymentStrategy {
    private final String walletId;
    
    public MobileWalletPayment(String walletId) {
        this.walletId = walletId;
    }
    
    @Override
    public boolean pay(double amount) {
        System.out.printf("Paid $%.2f using Mobile Wallet (%s)%n", amount, walletId);
        return true;
    }
    
    @Override
    public String getPaymentType() {
        return "Mobile Wallet";
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package workflow;

/**
 *
 * @author mahmoud
 */
public class StandardOrderingWorkflow extends OrderingWorkflow {
    @Override
    protected void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("RESTAURANT MENU");
        System.out.println("=".repeat(50));
    }
}

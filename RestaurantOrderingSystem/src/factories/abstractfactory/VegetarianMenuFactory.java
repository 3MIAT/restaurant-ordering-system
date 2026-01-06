/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factories.abstractfactory;

import factories.MenuItemFactory;
import factories.PizzaFactory;
import factories.SaladFactory;

/**
 *
 * @author mahmoud
 */
public class VegetarianMenuFactory implements MenuFactory {
    @Override
    public MenuItemFactory createMainDishFactory() {
        return new PizzaFactory();
    }
    
    @Override
    public MenuItemFactory createSideDishFactory() {
        return new SaladFactory();
    }
    
    @Override
    public String getMenuType() {
        return "Vegetarian Menu";
    }
}

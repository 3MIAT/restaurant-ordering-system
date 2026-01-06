/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factories.abstractfactory;

import factories.ChickenFactory;
import factories.MeatFactory;
import factories.MenuItemFactory;

/**
 *
 * @author mahmoud
 */
public class NonVegetarianMenuFactory implements MenuFactory {
    @Override
    public MenuItemFactory createMainDishFactory() {
        return new MeatFactory();
    }
    
    @Override
    public MenuItemFactory createSideDishFactory() {
        return new ChickenFactory();
    }
    
    @Override
    public String getMenuType() {
        return "Non-Vegetarian Menu";
    }
}

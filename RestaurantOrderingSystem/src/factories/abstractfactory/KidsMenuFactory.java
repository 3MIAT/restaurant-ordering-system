/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factories.abstractfactory;

import factories.BurgerFactory;
import factories.MenuItemFactory;
import factories.SaladFactory;

/**
 *
 * @author mahmoud
 */
public class KidsMenuFactory implements MenuFactory {
    @Override
    public MenuItemFactory createMainDishFactory() {
        return new BurgerFactory();
    }
    
    @Override
    public MenuItemFactory createSideDishFactory() {
        return new SaladFactory();
    }
    
    @Override
    public String getMenuType() {
        return "Kids Menu";
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package products;

/**
 *
 * @author Mikko
 */


public interface prod_class_interface{
    public void createProd(String prod_name, String prod_price, String Prod_type);
    public void updateProd(int prod_id, String prod_name, String prod_price, String Prod_type);
    public void showProd(int prod_id);
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package products;

/**
 *
 * @author Mikko
 */
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class prod_class implements prod_class_interface {
    
    String dbname = "root";
    String dbpass = "";
    Connection con;
    Statement stmt;
    
    public void dbconn() throws SQLException, ClassNotFoundException, InstantiationException, IllegalAccessException {
        Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
        this.con = DriverManager.getConnection(
                         "jdbc:mysql://localhost:3306/biss?zeroDateTimeBehavior=CONVERT_TO_NULL",
                         this.dbname,
                         this.dbpass);
    }
    @Override
    public void createProd(String prod_name, String prod_price, String prod_type) {
        try {
           
            try {
                this.stmt = this.con.createStatement();
              
            }
            catch (SQLException ex) {
                Logger.getLogger(prod_class.class.getName()).log(Level.SEVERE, null, ex);
            }                                                                                              
            int success = this.stmt.executeUpdate("INSERT INTO products (prod_name, prod_price, prod_type) VALUES  ('"+prod_name+"',"+prod_price+",'"+prod_type+"');");
            
            if(success > 0) {
                System.out.println("New Product Added!");
            } 
            else {
                System.out.println("Create failed!");
            }
        }
        catch (SQLException ex) {
            Logger.getLogger(prod_class.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
   
    @Override
    public void updateProd(int prod_id, String prod_name, String prod_price, String prod_type) {
        try {
           
            try {
                this.stmt = this.con.createStatement();
            }
            catch (SQLException ex) {
                Logger.getLogger(prod_class.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            int success = this.stmt.executeUpdate("UPDATE products SET prod_name = '" + prod_name + "', prod_price = '" + prod_price + "', prod_type = '" + prod_type + "' WHERE prod_id = " + prod_id + ";");
            
            
            if (success > 0) {
                System.out.println("Product Updated Successfully!");
            }
            else {
                System.out.println("Update Failed!");
            }
        }
        
        catch (SQLException ex) {
            Logger.getLogger(prod_class.class.getName()).log(Level.SEVERE, null, ex);
        }
        
       
}
    @Override
    public void showProd(int prod_id) {
       
        try {
            
            this.stmt = this.con.createStatement();
            
        }
        catch (SQLException ex) {
            Logger.getLogger(prod_class.class.getName()).log(Level.SEVERE, null, ex);
        }
       
        try {
            ResultSet rs = this.stmt.executeQuery("SELECT * FROM products WHERE prod_id = " + prod_id + ";");
            
            
            if (rs.next()) {
                System.out.println("Product ID: " + rs.getInt("prod_id"));
                System.out.println("Product Name: " + rs.getString("prod_name"));
                System.out.println("Product pric: " + rs.getDouble("prod_price"));
                System.out.println("Product type: " + rs.getString("prod_+type"));
            }
            
            else {
                System.out.println("Product not found!");
            }
        }
        
        catch (SQLException ex) {
            Logger.getLogger(prod_class.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package order_trans;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class trans_class implements trans_class_interface {
    
    private final String dbname = "root";
    private final String dbpass = "";
    private Connection con;

    public void dbconn() throws SQLException, ClassNotFoundException, InstantiationException, IllegalAccessException {
        Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
        this.con = DriverManager.getConnection(
                         "jdbc:mysql://localhost:3306/biss?zeroDateTimeBehavior=CONVERT_TO_NULL",
                         this.dbname,
                         this.dbpass);
    }
    
    @Override
    public void showTrans(int order_id, String order_datetime, String order_items, int order_total, int cs_id) {
        String query = "SELECT * FROM order_trans WHERE order_id = ?";
        try (PreparedStatement pstmt = this.con.prepareStatement(query)) {
            pstmt.setInt(1, order_id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println("Order ID: " + rs.getInt("order_id"));
                System.out.println("Order Date and Time: " + rs.getString("order_datetime"));
                System.out.println("Order Items: " + rs.getString("order_items"));
                System.out.println("Order Total: " + rs.getInt("order_total"));
                System.out.println("Customer ID: " + rs.getInt("cs_id"));
            } else {
                System.out.println("Transaction Record not found!");
            }
        } catch (SQLException ex) {
            Logger.getLogger(trans_class.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    @Override
    public void updateTrans(int order_id, String order_items, int order_total) {
        String query = "UPDATE order_trans SET order_items = ?, order_total = ? WHERE order_id = ?";
        try (PreparedStatement pstmt = this.con.prepareStatement(query)) {
            pstmt.setString(1, order_items);
            pstmt.setInt(2, order_total);
            pstmt.setInt(3, order_id);

            int success = pstmt.executeUpdate();
            if (success > 0) {
                System.out.println("Transaction Record Updated Successfully!");
            } else {
                System.out.println("Update Failed!");
            }
        } catch (SQLException ex) {
            Logger.getLogger(trans_class.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    @Override
    public void deleteTrans(int order_id) {
        String query = "DELETE FROM order_trans WHERE order_id = ?";
        try (PreparedStatement pstmt = this.con.prepareStatement(query)) {
            pstmt.setInt(1, order_id);
            int success = pstmt.executeUpdate();

            if (success > 0) {
                System.out.println("Transaction Record Deleted Successfully!");
            } else {
                System.out.println("Transaction not Deleted!");
            }
        } catch (SQLException ex) {
            Logger.getLogger(trans_class.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}

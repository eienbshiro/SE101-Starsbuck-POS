/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tbl_employee;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class employee_class implements emp_class_interface {
    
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
    public int createEmp(String ep_name, String ep_age, String ep_salary) {
        String query = "INSERT INTO tbl_employee (ep_name, ep_age, ep_salary, ep_isactive) VALUES (?, ?, ?, 1)";
        try (PreparedStatement pstmt = this.con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, ep_name);
            pstmt.setString(2, ep_age);
            pstmt.setString(3, ep_salary);

            int success = pstmt.executeUpdate();
            if (success > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    int ep_id = rs.getInt(1);
                    System.out.println("New Employee Added! Employee ID: " + ep_id);
                    return ep_id;
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(employee_class.class.getName()).log(Level.SEVERE, null, ex);
        }
        return -1; 
    }

    @Override
    public void updateEmp(int ep_id, String ep_name, String ep_age, String ep_salary) {
        String query = "UPDATE tbl_employee SET ep_name = ?, ep_age = ?, ep_salary = ? WHERE ep_id = ?";
        try (PreparedStatement pstmt = this.con.prepareStatement(query)) {
            pstmt.setString(1, ep_name);
            pstmt.setString(2, ep_age);
            pstmt.setString(3, ep_salary);
            pstmt.setInt(4, ep_id);

            int success = pstmt.executeUpdate();
            if (success > 0) {
                System.out.println("Employee Updated Successfully!");
            } else {
                System.out.println("Update Failed!");
            }
        } catch (SQLException ex) {
            Logger.getLogger(employee_class.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void updateEmpCredentials(int ep_id, String username, String password) {
        String query = "UPDATE tbl_employee SET username = ?, password = ? WHERE ep_id = ?";
        try (PreparedStatement pstmt = this.con.prepareStatement(query)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.setInt(3, ep_id);

            int success = pstmt.executeUpdate();
            if (success > 0) {
                System.out.println("Employee Credentials Updated Successfully!");
            } else {
                System.out.println("Update Failed!");
            }
        } catch (SQLException ex) {
            Logger.getLogger(employee_class.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    @Override
    public boolean validateLogin(String username, String password) {
        String query = "SELECT * FROM tbl_employee WHERE username = ? AND password = ? AND ep_isactive = 1";
        try (PreparedStatement pstmt = this.con.prepareStatement(query)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return true; 
            }
        } catch (SQLException ex) {
            System.out.println("Login Error: " + ex.getMessage());
        }
        return false; 
    }

    @Override
    public void showEmp(int ep_id) {
        String query = "SELECT * FROM tbl_employee WHERE ep_id = ?";
        try (PreparedStatement pstmt = this.con.prepareStatement(query)) {
            pstmt.setInt(1, ep_id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println("Employee ID: " + rs.getInt("ep_id"));
                System.out.println("Employee Name: " + rs.getString("ep_name"));
                System.out.println("Employee Age: " + rs.getInt("ep_age"));
                System.out.println("Employee Salary: " + rs.getDouble("ep_salary"));
            } else {
                System.out.println("Employee not found!");
            }
        } catch (SQLException ex) {
            Logger.getLogger(employee_class.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void deleteEmp(int ep_id) {
        String query = "UPDATE tbl_employee SET ep_ISACTIVE = 0 WHERE ep_id = ?";
        try (PreparedStatement pstmt = this.con.prepareStatement(query)) {
            pstmt.setInt(1, ep_id);
            int success = pstmt.executeUpdate();

            if (success > 0) {
                System.out.println("Employee Deleted Successfully!");
            } else {
                System.out.println("Employee not Deleted!");
            }
        } catch (SQLException ex) {
            Logger.getLogger(employee_class.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    @Override
    public String getEmployeeName(String username, String password) {
        String query = "SELECT ep_name FROM tbl_employee WHERE username = ? AND password = ? AND ep_isactive = 1";
        try (PreparedStatement pstmt = this.con.prepareStatement(query)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getString("ep_name"); 
            }
        } catch (SQLException ex) {
            System.out.println("Login Error: " + ex.getMessage());
        }
        return null; 
    }
}



package tbl_customer;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class customer_class implements customer_class_interface {
    
    String dbname = "root";
    String dbpass = "";
    Connection con;

    public void dbconn() throws SQLException, ClassNotFoundException, InstantiationException, IllegalAccessException {
        Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
        this.con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/biss?zeroDateTimeBehavior=CONVERT_TO_NULL",
            this.dbname,
            this.dbpass
        );
    }

    @Override
    public int createCustomer(String name, String contact, String address, String email) {
    int generatedId = -1;
    try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/biss?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "")) {
        String sql = "INSERT INTO tbl_customer (cs_name, cs_contact, cs_address, cs_email) VALUES (?, ?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        stmt.setString(1, name.trim());
        stmt.setString(2, contact.trim());
        stmt.setString(3, address.trim());
        stmt.setString(4, email.trim());

        int rowsInserted = stmt.executeUpdate();
        if (rowsInserted > 0) {
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                generatedId = rs.getInt(1);
            }
            rs.close();
        }
        stmt.close();

    } catch (SQLException e) {
        if (e.getErrorCode() == 1062) {  // Duplicate key error code
            System.out.println("Duplicate entry detected in database.");
            return -2;  // Signal duplicate entry
        } else {
            e.printStackTrace();  // Print other SQL exceptions
        }
    }
    return generatedId;
}

 


    public boolean customerExists(String name, String contact, String address, String email) {
    boolean exists = false;

    try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/biss?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "")) {
        String query = "SELECT customer_id FROM tbl_customer " +
                       "WHERE LOWER(TRIM(name)) = ? AND LOWER(TRIM(contact)) = ? " +
                       "AND LOWER(TRIM(address)) = ? AND LOWER(TRIM(email)) = ?";
        PreparedStatement stmt = conn.prepareStatement(query);
        stmt.setString(1, name.trim().toLowerCase());
        stmt.setString(2, contact.trim().toLowerCase());
        stmt.setString(3, address.trim().toLowerCase());
        stmt.setString(4, email.trim().toLowerCase());

        ResultSet rs = stmt.executeQuery();
        exists = rs.next();

        rs.close();
        stmt.close();
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return exists;
}


public void addUniqueConstraint() {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/biss?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "")) {
            Statement stmt = conn.createStatement();

            String sql = "ALTER TABLE tbl_customer " +
                         "ADD CONSTRAINT unique_customer_info UNIQUE (name, contact, address, email)";

            stmt.executeUpdate(sql);
            System.out.println("UNIQUE constraint added successfully.");

            stmt.close();
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate") || e.getErrorCode() == 1061) {
                System.out.println("UNIQUE constraint already exists.");
            } else {
                e.printStackTrace();
            }
        }
    }

    
}



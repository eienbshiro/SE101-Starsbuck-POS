/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package tbl_employee;

public interface emp_class_interface {
    int createEmp(String ep_name, String ep_age, String ep_salary); // Change return type to int
    void updateEmp(int ep_id, String ep_name, String ep_age, String ep_salary);
    void updateEmpCredentials(int ep_id, String username, String password);
    boolean validateLogin(String username, String password);
    void showEmp(int ep_id);
    void deleteEmp(int ep_id);
    String getEmployeeName(String username, String password);
}


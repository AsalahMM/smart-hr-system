/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class DBSetup {

    private static final String URL ="jdbc:mysql://localhost:3306/";
    private static final String USER ="root";
    private static final String PASSWORD ="Jj123456";

    public static void setupDatabase( ) {
        try {
            Connection con =  DriverManager.getConnection(URL,USER,PASSWORD  );
            Statement st =con.createStatement();

            // Create database
            st.executeUpdate("CREATE DATABASE IF NOT EXISTS hr_system");
            st.execute("USE hr_system");
           
            // 1. Employees table 
            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS employees ("
                    + "emp_id VARCHAR(20) PRIMARY KEY,"
                    + "full_name VARCHAR(100),"
                    + "employee_type VARCHAR(50),"
                    + "manager_id VARCHAR(20),"
                    + "emp_state VARCHAR(20) DEFAULT 'Active',"
                    + "FOREIGN KEY(manager_id) "
                    + "REFERENCES employees(emp_id)"
                    + ")"
            );
            
            // Add emp_state column if it doesn't exist (for existing databases)
            try {
                st.executeUpdate("ALTER TABLE employees ADD COLUMN emp_state VARCHAR(20) DEFAULT 'Active'");
            } catch (Exception ignored) {
                // Column already exists, skip
            }
            
            // 2. Contracts table 
            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS contracts("
                    + "emp_id VARCHAR(20) PRIMARY KEY,"
                    + "contract_type VARCHAR(50),"
                    + "end_date DATE,"
                    + "base_salary DOUBLE," 
                    + "FOREIGN KEY(emp_id) REFERENCES employees(emp_id)"
                    + ")"
            );
            
            // ===== DUMMY EMPLOYEES =====
            ResultSet employeeRs = st.executeQuery("SELECT COUNT(*) FROM employees");
            employeeRs.next();

            if (employeeRs.getInt(1) == 0) {

                st.executeUpdate(
                        "INSERT INTO employees "
                        + "(emp_id, full_name, employee_type, manager_id, emp_state) VALUES "
                        + "('1', 'Nora', 'Manager', NULL, 'Active'),"
                        + "('2', 'Wed', 'Regular Employee', '1', 'Active'),"
                        + "('3', 'Lama', 'Intern', '1', 'Active'),"
                        + "('4', 'Thekra', 'Manager', '1', 'Active'),"
                        + "('5', 'Shimaa', 'Regular Employee', '4', 'Active'),"
                        + "('6', 'Nadia', 'Manager', NULL, 'Active'),"
                        + "('7', 'Sara', 'Regular Employee', '4', 'Active'),"
                        + "('8', 'Hanan', 'Intern', '6', 'Active'),"
                        + "('9', 'Rafa', 'Intern', '6', 'Active'),"
                        + "('10', 'Manar', 'Regular Employee', '4', 'Active'),"
                        + "('11', 'Amal', 'Manager', '4', 'Active'),"
                        + "('12', 'Shoug', 'Regular Employee', '11', 'Active')"
                );
            }

            // ===== DUMMY CONTRACTS =====
            ResultSet contractRs= st.executeQuery( "SELECT COUNT(*) FROM contracts");
            contractRs.next();

            if (contractRs.getInt(1) == 0) {

                st.executeUpdate(
                        "INSERT INTO contracts "
                        + "(emp_id, contract_type, end_date, base_salary) VALUES "
                        + "('1', 'Full Time', '2027-12-31', 8000),"
                        + "('2', 'Part Time', '2026-10-01', 0),"
                        + "('3', 'Temporary', '2026-08-15', 0),"
                        + "('4', 'Full Time', '2027-05-20', 7500),"
                        + "('5', 'Part Time', '2026-12-01', 0),"
                        + "('6', 'Full Time', '2028-01-10', 9000),"
                        + "('7', 'Temporary', '2026-06-19', 0),"
                        + "('8', 'Temporary', '2026-09-01', 0),"
                        + "('9', 'Part Time', '2026-11-11', 0),"
                        + "('10', 'Full Time', '2027-03-01', 6000),"
                        + "('11', 'Full Time', '2027-06-30', 8500),"
                        + "('12', 'Part Time', '2025-01-01', 0)"
                );
            }

            // Leave Requests table
            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS leave_requests("
                    + "id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "emp_id VARCHAR(20),"
                    + "reason VARCHAR(100)"
                    + ")"
            );

            // ===== DUMMY LEAVE REQUESTS =====
            ResultSet leaveRs = st.executeQuery("SELECT COUNT(*) FROM leave_requests");
            leaveRs.next();

            if (leaveRs.getInt(1) == 0) {
                st.executeUpdate(
                        "INSERT INTO leave_requests "
                        + "(emp_id, reason) VALUES "
                        + "('2', 'Medical Leave'),"
                        + "('5', 'Family Emergency'),"
                        + "('7', 'Vacation'),"
                        + "('8', 'University Exams'),"
                        + "('10', 'Personal Leave')"
                );
            }
            
            System.out.println("Database setup completed");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
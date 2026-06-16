/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package report;

import java.sql.*;

// This class generates the Employee Report.
// It extends AbstractReport and only implements fetchData() and getFileName().
// The other steps (open file, connect database, close file) are handled by AbstractReport.
public class EmployeeReport extends AbstractReport {

    @Override
    public void fetchData() throws Exception {

        // fetch all employees from the database
        String sql = "SELECT * FROM employees";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        writer.write("===== EMPLOYEE REPORT =====\n\n");

        // count how many employees we have so we can write the total at the end
        int count = 0;

        while (rs.next()) {
            count++;

            // write one line per employee with their ID, name, and type
            writer.write("ID: " + rs.getString("emp_id")
            + " | Name: " + rs.getString("full_name")
            + " | Type: " + rs.getString("employee_type") );  }

        // write the total number of employees at the end of the report
        writer.write("\n==========================\n" + "Total Employees: " + count);}

    // saves the report to this file name
    @Override
    public String getFileName() {
        return "employee_report.txt";
    }
}
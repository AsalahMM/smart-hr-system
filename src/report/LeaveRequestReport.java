/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package report;
import java.sql.*;

// This class generates the Leave Request Report.
// It extends AbstractReport and only implements fetchData() and getFileName().
// The other steps (open file, connect database, close file) are handled by AbstractReport.
public class LeaveRequestReport extends AbstractReport {

    @Override
    public void fetchData() throws Exception {

        // fetch all leave requests joined with employee names
        String sql =
        "SELECT l.emp_id, "
        + "e.full_name, "
        + "l.reason "
        + "FROM leave_requests l "
        + "JOIN employees e "
        + "ON l.emp_id = e.emp_id";

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        writer.write("===== LEAVE REQUEST REPORT =====\n\n");

        // count how many leave requests we have so we can write the total at the end
        int count = 0;

        while (rs.next()) {
            count++;

            // write one line per leave request with the employee ID, name, and reason
            writer.write("ID: " + rs.getString("emp_id")
            + " | Name: " + rs.getString("full_name")
            + " | Reason: " + rs.getString("reason")
            + "\n"  );}

        // write the total number of leave requests at the end of the report
        writer.write("\n==========================\n" + "Total Leave request: " + count);  }

    // saves the report to this file name
    @Override
    public String getFileName() {
        return "leave_report.txt";}
}
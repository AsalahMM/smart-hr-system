/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package report;
import java.sql.*;

// This class generates the Contract Report.
// It extends AbstractReport and only implements fetchData() and getFileName().
// The other steps (open file, connect database, close file) are handled by AbstractReport.
public class ContractReport extends AbstractReport {

    @Override
    public void fetchData() throws Exception {

        // fetch all contracts joined with employee names
        String sql
                = "SELECT c.emp_id, "
                + "e.full_name, "
                + "c.contract_type, "
                + "c.end_date "
                + "FROM contracts c "
                + "JOIN employees e "
                + "ON c.emp_id = e.emp_id";

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        writer.write("===== CONTRACT REPORT =====\n\n");

        // get today's date so we can calculate how many days are left for each contract
        java.time.LocalDate today = java.time.LocalDate.now();

        while (rs.next()) {
            java.sql.Date endDate = rs.getDate("end_date");

            // calculate the number of days between today and the contract end date
            long days = java.time.temporal.ChronoUnit.DAYS.between(today, endDate.toLocalDate());

            // determine the contract status based on the remaining days
            String status;
            if (days < 0) {
                status = "Expired";       // contract already ended
            } else if (days <= 90) {
                status = "Expiring Soon"; // will expire within 90 days
            } else {
                status = "Active";        // still has more than 90 days remaining
            }

            // write one line per contract with all details and the calculated status
            writer.write("ID: " + rs.getString("emp_id")
            + " | Name: " + rs.getString("full_name")
            + " | Contract: " + rs.getString("contract_type")
            + " | End Date: " + rs.getDate("end_date")
            + " | Status: " + status + "\n"
            );
        }
    }

    // saves the report to this file name
    @Override
    public String getFileName() {
        return "contract_report.txt";
    }
}
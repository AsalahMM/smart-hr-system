/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package command;

import database.DBConnection;
import java.sql.*;

public class AddLeaveCommand implements LeaveCommand {

    private String empId;
    private String reason;
    private int generatedId = -1; // stores the new leave request's ID for undo

    public AddLeaveCommand(String empId, String reason) {
        this.empId = empId;
        this.reason = reason;
    }

    @Override
    public void execute() throws Exception {
        Connection con = DBConnection.getConnection();

        // Check the employee exists before adding a leave request
        String checkSql = "SELECT emp_id FROM employees WHERE emp_id = ?";
        PreparedStatement checkPs = con.prepareStatement(checkSql);
        checkPs.setString(1, empId);
        ResultSet checkRs = checkPs.executeQuery();

        if (!checkRs.next()) {
            throw new Exception("Employee ID not found: " + empId);
        }

        // Insert the leave request into the database
        String sql = "INSERT INTO leave_requests (emp_id, reason) VALUES (?, ?)";
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, empId);
        ps.setString(2, reason);
        ps.executeUpdate();

        // Save the generated ID so undo() knows which record to remove
        ResultSet keys = ps.getGeneratedKeys();
        if (keys.next()) {
            generatedId = keys.getInt(1);
        }

        System.out.println("Leave request added. (ID: " + generatedId + ")");
    }

    @Override
    public void undo() throws Exception {
        if (generatedId == -1) {
            System.out.println("Nothing to undo.");
            return;
        }

        Connection con = DBConnection.getConnection();
        // Delete the exact record that was inserted in execute()
        String sql = "DELETE FROM leave_requests WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, generatedId);
        ps.executeUpdate();

        System.out.println("Undo successful. Leave request (ID: " + generatedId + ") removed.");
        generatedId = -1; // reset so it can't be undone twice
    }
}
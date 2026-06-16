/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package command;

import database.DBConnection;
import java.sql.*;

public class DeleteLeaveCommand implements LeaveCommand {

    private int leaveId;
    private String savedEmpId;   // stores original data before deleting
    private String savedReason;  // needed to restore the record on undo

    public DeleteLeaveCommand(int leaveId) {
        this.leaveId = leaveId;
    }

    @Override
    public void execute() throws Exception {
        Connection con = DBConnection.getConnection();

        // Fetch and save the record's data BEFORE deleting it
        String selectSql = "SELECT emp_id, reason FROM leave_requests WHERE id = ?";
        PreparedStatement selectPs = con.prepareStatement(selectSql);
        selectPs.setInt(1, leaveId);
        ResultSet rs = selectPs.executeQuery();

        if (!rs.next()) {
            throw new Exception("Leave request ID not found: " + leaveId);
        }

        savedEmpId = rs.getString("emp_id");
        savedReason = rs.getString("reason");

        // Now it's safe to delete the record
        String deleteSql = "DELETE FROM leave_requests WHERE id = ?";
        PreparedStatement deletePs = con.prepareStatement(deleteSql);
        deletePs.setInt(1, leaveId);
        deletePs.executeUpdate();

        System.out.println("Leave request (ID: " + leaveId + ") deleted.");
    }

    @Override
    public void undo() throws Exception {
        if (savedEmpId == null) {
            System.out.println("Nothing to undo.");
            return;
        }

        Connection con = DBConnection.getConnection();
        // Reinsert the record using the same ID and saved data
        String sql = "INSERT INTO leave_requests (id, emp_id, reason) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, leaveId);
        ps.setString(2, savedEmpId);
        ps.setString(3, savedReason);
        ps.executeUpdate();

        System.out.println("Undo successful. Leave request (ID: " + leaveId + ") restored.");
        savedEmpId = null;  // reset so it can't be undone twice
        savedReason = null;
    }
}
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package state;

public class OnLeaveState implements EmployeeState {

    @Override
    public void handleState(EmployeeContext context) {
        System.out.println("Employee [" + context.getEmpName() + "] is On Leave.");
        System.out.println("  -> Overtime requests are rejected during leave."); // behavior for On Leave
    }

    @Override
    public String getStateName() {
        return "OnLeave";
    }
}
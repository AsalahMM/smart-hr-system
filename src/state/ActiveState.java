/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package state;

public class ActiveState implements EmployeeState {

    @Override
    public void handleState(EmployeeContext context) {
        System.out.println("Employee [" + context.getEmpName() + "] is Active.");
        System.out.println("  -> Eligible for overtime and full salary."); // behavior for Active
    }

    @Override
    public String getStateName() {
        return "Active";
    }
}
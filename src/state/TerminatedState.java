/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package state;

public class TerminatedState implements EmployeeState {

    @Override
    public void handleState(EmployeeContext context) {
        System.out.println("Employee [" + context.getEmpName() + "] is Terminated.");
        System.out.println("  -> No salary processing. Access revoked.");
    }

    @Override
    public String getStateName() {
        return "Terminated";
    }
}
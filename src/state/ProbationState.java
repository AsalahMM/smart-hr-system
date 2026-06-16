/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package state;

public class ProbationState implements EmployeeState {

    @Override
    public void handleState(EmployeeContext context) {
        System.out.println("Employee [" + context.getEmpName() + "] is on Probation.");
        System.out.println("  -> Under evaluation. Limited access to benefits.");
    }

    @Override
    public String getStateName() {
        return "Probation";
    }
}

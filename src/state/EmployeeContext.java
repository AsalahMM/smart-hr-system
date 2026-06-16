/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package state;
public class EmployeeContext {

    private EmployeeState currentState; // holds the employee's current state
    private String empId;
    private String empName;

    public EmployeeContext(String empId, String empName) {
        this.empId = empId;
        this.empName = empName;
        this.currentState = new ActiveState(); // every employee starts as Active
    }

    public void setState(EmployeeState state) {
        this.currentState = state; // switch to a new state object
    }

    public EmployeeState getState() {
        return currentState;
    }

    public String getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void applyState() {
        currentState.handleState(this); // let the current state run its own behavior
    }

    public String getStateName() {
        return currentState.getStateName();
    }
}
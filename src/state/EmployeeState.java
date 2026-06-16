/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package state;

public interface EmployeeState {
    void handleState(EmployeeContext context); // defines behavior for this state
    String getStateName();                      // returns the state's name
}
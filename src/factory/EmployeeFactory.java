/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;
import composite.*; 

//Factory class responsible for creating employee objects
public class EmployeeFactory {
    
    //Creates and returns an employee based on the specified type.
    public static Employee_Composite createEmployee(String type, String id, String name) {
        if (type.equalsIgnoreCase("Manager")) {
            return new Manager(id, name);
        } else if (type.equalsIgnoreCase("Intern")) {
            return new Intern(id, name);
        } else {
            return new RegularEmployee_composite(id, name);
        }
    }
}
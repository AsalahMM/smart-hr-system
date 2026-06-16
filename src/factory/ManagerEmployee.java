/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

//Represents a manager employee
public class ManagerEmployee extends Employee {
    
    public ManagerEmployee(String id, String name){
        super(id, name);
    }

    //Returns the employee type
    @Override
    public String getType(){
        return "Manager";
    }
}

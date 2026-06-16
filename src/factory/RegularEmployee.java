/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

//Represents a regular employee
public class RegularEmployee extends Employee {

    public RegularEmployee(String id, String name){
        super(id, name);
    }
    
    //Returns the employee type
    @Override
    public String getType(){
        return "Regular";
    }
}

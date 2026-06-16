/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

//Abstract base class that defines common employee attributes and behavior
public abstract class Employee {

    protected String id;
    protected String name;
   
    public Employee(String id, String name){
        this.id = id;
        this.name = name;
       
    }

    public String getId(){
        return id;
    }

    public String getName(){
        return name;
    }
    
    //abstract class that Returns employee type 
    public abstract String getType();
}
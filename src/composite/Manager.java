/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package composite;

import java.util.ArrayList;

// Manager is the composite node — It can add() and remove()
public class Manager implements Employee_Composite {

    private String name;
    private String id;

    // this list stores all employees that report to this manager
    private ArrayList<Employee_Composite> employees = new ArrayList<>();

    public Manager(String id, String name) {
        this.name = name;
        this.id = id;
    }

    @Override
    public void add(Employee_Composite employee) {
        employees.add(employee); // adds a subordinate to this manager
    }

    @Override
    public void remove(Employee_Composite employee) {
        employees.remove(employee); // removes a subordinate from this manager
    }

    @Override
    public Employee_Composite getChild(int i) {
        return employees.get(i); // returns a specific subordinate by index
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String showDetails(String indent) {
        // print this manager first
        String result = indent + "[Manager] " + name + " (ID: " + id + ")\n";

        // then recursively print each subordinate with extra indentation
        for (Employee_Composite employee : employees) {
            result += "\n" + employee.showDetails(indent + "│   "); }
        return result;}
}

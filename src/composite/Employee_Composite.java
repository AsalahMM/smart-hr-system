/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package composite;

// the Composite interface — every node in the hierarchy must implement this
// whether it is a Manager, Regular Employee, or Intern
public interface Employee_Composite {

    void add(Employee_Composite employee);        // adds a child (only useful for Manager)
    void remove(Employee_Composite employee);     // removes a child (only useful for Manager)
    Employee_Composite getChild(int i);           // gets a child by index (only useful for Manager)

    String getName();
    String getId();

    // prints this node and all its children with indentation
    String showDetails(String indent);
}
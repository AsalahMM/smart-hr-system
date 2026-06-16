/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package composite;

// RegularEmployee is a leaf node in the hierarchy — add() and remove() do nothing,
public class RegularEmployee_composite implements Employee_Composite {

    private String name;
    private String id;

    public RegularEmployee_composite(String id, String name) {
        this.name = name;
        this.id = id;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getId() {
        return id;
    }

    // prints this employee with the correct indentation in the hierarchy tree
    @Override
    public String showDetails(String indent) {
        return indent
                + "[Employee] " + name
                + " (ID: " + id + ")\n";
    }

    @Override
    public void add(Employee_Composite employee) {} // leaf node — does nothing

    @Override
    public void remove(Employee_Composite employee) {} // leaf node — does nothing

    @Override
    public Employee_Composite getChild(int i) {
        return null; // no children
    }
}
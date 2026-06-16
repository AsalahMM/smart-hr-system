/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategy;

// the Context class for the Strategy pattern
// it holds the chosen strategy and calls it
// Main does not need to know how the salary is calculated, it just calls executeSalary()
public class SalaryContext {

    private SalaryStrategy strategy; // the chosen salary strategy

    public SalaryContext(SalaryStrategy strategy) {
        this.strategy = strategy;
    }

    // delegates the calculation to whichever strategy was chosen
    public double executeSalary(double value) {
        return strategy.calculateSalary(value);
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategy;

// salary strategy for full time employees
// formula: Base Salary + (Overtime Hours x 100)
public class FullTimeStrategy implements SalaryStrategy {

    private double baseSalary; // fetched from the database when this strategy is created

    public FullTimeStrategy(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    @Override
    public double calculateSalary(double overtimeHours) {
        return this.baseSalary + (overtimeHours * 100);
    }
}
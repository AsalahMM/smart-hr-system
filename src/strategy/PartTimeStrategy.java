/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategy;

// salary strategy for part time employees
// formula: Worked Hours x 50
public class PartTimeStrategy implements SalaryStrategy {

    @Override
    public double calculateSalary(double workedHours) {
        double hourlyRate = 50;
        return hourlyRate * workedHours;
    }
}
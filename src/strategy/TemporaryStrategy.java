/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategy;

// salary strategy for temporary employees
// formula: Worked Days x 450
public class TemporaryStrategy implements SalaryStrategy {

    @Override
    public double calculateSalary(double workedDays) {
        double dailyRate = 450;
        return dailyRate * workedDays;
    }
}
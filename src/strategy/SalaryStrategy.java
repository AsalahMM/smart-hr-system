/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategy;

// the Strategy interface for salary calculation
// every contract type must implement this and provide its own formula
public interface SalaryStrategy {
    double calculateSalary(double value); // value means different things depending on the strategy
}
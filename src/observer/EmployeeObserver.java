/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer;

// This observer is responsible for notifying the employee when their contract is expiring.
// It extends the abstract Observer class and implements update() with a console message.
public class EmployeeObserver extends Observer {

    // the constructor takes the subject and subscribes to it automatically
    // this.subject.attach(this) means "add me to the observers list"
    // so as soon as this object is created, it is already registered and ready to receive notifications
    public EmployeeObserver(ContractSubject subject) {
        this.subject = subject;
        this.subject.attach(this); }

    // this method is called automatically by ContractSubject when setMessage() is triggered
    // it prints a notification message to the console for the employee
    @Override
    public void update() {
        System.out.println( "[Employee Notification] " + subject.getMessage()  );}
}
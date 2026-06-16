/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer;

// This observer is responsible for notifying the manager when a contract is expiring.
// It works the same way as EmployeeObserver but prints a manager-specific message.
public class ManagerObserver extends Observer {

    // registers itself to the subject automatically when created
    // this.subject.attach(this) adds this observer to the subject's list
    public ManagerObserver(ContractSubject subject){
        this.subject = subject;
        this.subject.attach(this);
    }

    // called automatically by ContractSubject when setMessage() is triggered
    // prints a notification message to the console for the manager
    @Override
    public void update(){
        System.out.println("[Manager Notification] " + subject.getMessage());
    }
}

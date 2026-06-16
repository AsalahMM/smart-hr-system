/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer;

// This is the abstract Observer class.
// Any class that wants to receive notifications must extend this class
// and implement the update() method with its own reaction.
public abstract class Observer {

    // reference to the subject this observer is watching
    // we need this so the observer can read the message using subject.getMessage()
    protected ContractSubject subject;

    // each subclass must implement this method differently
    // HRObserver shows a popup, EmployeeObserver and ManagerObserver print to console
    public abstract void update();
}
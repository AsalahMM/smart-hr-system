/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer;

import java.util.ArrayList;

// This is the Subject class in the Observer pattern.
// It holds a list of observers and notifies all of them when a contract is expiring.
public class ContractSubject {

    // list of all observers that are subscribed to receive notifications
    private ArrayList<Observer> observers = new ArrayList<>();

    // the message that will be sent to all observers
    private String message;

    // returns the current message so observers can read it inside update()
    public String getMessage() {
        return message;
    }

    // setting the message automatically triggers all observers
    // we don't need to call notifyAllObservers() manually — it happens here
    public void setMessage(String message) {
        this.message = message;
        notifyAllObservers();
    }

    // adds a new observer to the list — called inside each observer's constructor
    public void attach(Observer observer) {
        observers.add(observer);
    }

    // removes an observer from the list — defined but not used in our project
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    // loops through all observers and calls update() on each one
    // this is what sends the notification to HR, the employee, and the manager
    public void notifyAllObservers() {
        for (Observer observer : observers) {
            observer.update();
        }
    }
}
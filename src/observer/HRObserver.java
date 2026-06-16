/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer;

import javax.swing.JOptionPane;

// This observer is responsible for notifying the HR department when a contract is expiring.
// Unlike the other observers, it uses a GUI popup dialog instead of a console message.
public class HRObserver extends Observer {

    // registers itself to the subject automatically when created
    // this.subject.attach(this) adds this observer to the subject's list
    public HRObserver(ContractSubject subject){
        this.subject = subject;
        this.subject.attach(this);
    }

    // called automatically by ContractSubject when setMessage() is triggered
    // shows a popup dialog box to the HR department with the notification message
    // the program will pause here until the HR user clicks OK
    @Override
    public void update(){
        JOptionPane.showMessageDialog(null,"[HR Notification]\n"+ subject.getMessage());
    }
}
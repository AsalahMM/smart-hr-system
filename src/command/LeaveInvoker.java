/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package command;

import java.util.Stack;

public class LeaveInvoker {

    private Stack<LeaveCommand> history = new Stack<>(); // keeps track of executed commands

    public void executeCommand(LeaveCommand command) throws Exception {
        command.execute();    // run the action
        history.push(command); // save it for possible undo later
    }

    public void undoLast() throws Exception {
        if (history.isEmpty()) {
            System.out.println("No commands to undo.");
            return;
        }
        LeaveCommand last = history.pop(); // get the most recent command
        last.undo();                       // reverse it
    }

    public boolean hasHistory() {
        return !history.isEmpty();
    }
}
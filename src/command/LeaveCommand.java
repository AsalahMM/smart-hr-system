package command;

public interface LeaveCommand {
    void execute() throws Exception; // performs the action
    void undo() throws Exception;    // reverses the action
}
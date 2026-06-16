/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr;
import database.*;
import factory.*;
import strategy.*;
import java.sql.*;
import java.util.Scanner;
import composite.*;
import java.util.HashMap;
import observer.*;
import report.*;
import command.*;
import state.*;

/**
 * Main entry point of the Smart HR System.
 * Initializes the database and displays the main menu.
 */
public class Main {

    static Scanner in = new Scanner(System.in);
    static LeaveInvoker leaveInvoker = new LeaveInvoker();

    public static void main(String[] args) throws Exception {

        DBSetup.setupDatabase(); // Initialize database tables and dummy data
        checkContractNotifications(); // Observer Pattern: check contract expiration notifications

        while(true){ // Main system menu loop

            System.out.println("\n===== SMART HR SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Generate Hierarchy");
            System.out.println("4. Generate Reports");
            System.out.println("5. Calculate Salary");
            System.out.println("6. Manage Leave Requests");
            System.out.println("7. Manage Employee State");
            System.out.println("8. Exit");
            System.out.print("Choose option: ");

            int choice = Integer.parseInt(in.nextLine());

            switch(choice){

                case 1:addEmployee();
                    break;

                case 2:viewEmployees();
                    break;

                case 3: generateHierarchy();
                    break;

                case 4:
                    System.out.println("\n===== REPORT MENU =====");
                    System.out.println("1. Employee Report");
                    System.out.println("2. Contract Report");
                    System.out.println("3. Leave Request Report");
                    System.out.print("Choose report: ");

                    int reportChoice = Integer.parseInt(in.nextLine());
                    switch(reportChoice){
                        case 1: EmployeeReport er = new EmployeeReport();
                            er.generateReport();
                            break;

                        case 2: ContractReport cr = new ContractReport();
                            cr.generateReport();
                            break;

                        case 3: LeaveRequestReport lr = new LeaveRequestReport();
                            lr.generateReport();
                            break;

                        default:
                            System.out.println("Invalid report option");
                    }
                    break;

                case 5:calculateSalary();
                    break;

                case 6: manageLeaveRequests();
                  break;

               case 7: manageEmployeeState();
                  break;

               case 8: System.exit(0);
                 break;

                default: System.out.println( "Invalid option" );
            }
        }
    }
    
        /**
     * Checks all contracts stored in the database. Sends notifications when a
     * contract is close to expiration
     * Implements the Observer Pattern
     */
    public static void checkContractNotifications(){

    try{

        Connection con =DBConnection.getConnection();
        
        // Create subject and register observers
        ContractSubject subject =new ContractSubject();
        Observer hrObs =new HRObserver(subject);
        Observer empObs =new EmployeeObserver(subject);
        Observer mgrObs =new ManagerObserver(subject);

        String sql =
        "SELECT e.full_name, "
        + "c.end_date "
        + "FROM employees e "
        + "JOIN contracts c "
        + "ON e.emp_id = c.emp_id";

        PreparedStatement ps =con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        java.time.LocalDate today =java.time.LocalDate.now();

        // Check contract status for each employee
        while(rs.next()){
            java.time.LocalDate endDate = rs.getDate("end_date").toLocalDate();
            long daysLeft = java.time.temporal.ChronoUnit.DAYS.between(today,endDate);
            
            if(daysLeft <= 90&& daysLeft > 0){ // Notify if contract is close to expiration

                subject.setMessage( "Contract for "
                + rs.getString("full_name")
                + " expires in "
                + daysLeft
                + " days."   );
            }
            else if(daysLeft == 0){
                subject.setMessage( "Contract for "
                + rs.getString("full_name")
                + " expires today " );
            }
             else if(daysLeft < 0){
                subject.setMessage( "Contract for "
                + rs.getString("full_name")
                + " has expired " );
            }
        }

    }catch(Exception e){

        System.out.println(e.getMessage());
    }
}

    /**
     * Adds a new employee and creates a contract record.
     * Uses Factory Pattern to create employee objects,
     * Observer Pattern for contract notifications,
     * Singleton Pattern for database connection
     */
    
    // ====== Singleton + Factory + Observer ======
    public static void addEmployee(){

        try{

            System.out.print("Employee ID: ");
            String id = in.nextLine();

            System.out.print("Full Name: ");
            String name = in.nextLine();

            // Validate employee information
            if(name.isEmpty()||id.isEmpty()){
                System.out.println("All fields cannot be empty");
                return;
            }
            
            if(!name.matches("[a-zA-Z ]+")){
                System.out.println("MAKE SURE TO ENTER A NAME");
                return;  
            }
            
            Connection con = DBConnection.getConnection(); // Singleton Pattern
         
            // Check for duplicate employee ID
            String duplicateSql =  "SELECT * FROM employees WHERE emp_id = ?";
            PreparedStatement duplicatePs = con.prepareStatement(duplicateSql);
            duplicatePs.setString(1, id);
            ResultSet duplicateRs = duplicatePs.executeQuery();
            if(duplicateRs.next()){
                System.out.println("Employee ID already exists");
                return;
            }

            // Select employee type
            System.out.println("\nChoose Type:");
            System.out.println("1. Manager");
            System.out.println("2. Regular Employee");
            System.out.println("3. Intern");

            int typeChoice = Integer.parseInt(in.nextLine());

            if(typeChoice < 1|| typeChoice > 3){
                System.out.println("Invalid employee type");
                return;
            }

            String type;
            if(typeChoice == 1){
                type = "Manager";
            }
            else if(typeChoice == 2){
                type = "Regular Employee";
            }
            else{
                type = "Intern";
            }

            String managerId = "";
            String managerSql = "SELECT * FROM employees " + "WHERE employee_type='Manager'";
            PreparedStatement managerPs = con.prepareStatement(managerSql);
            ResultSet managerRs =managerPs.executeQuery();

            System.out.println("\nChoose Manager:");
            System.out.println("0. No Manager");

            while(managerRs.next()){
                System.out.println( managerRs.getString("emp_id") + ". " + managerRs.getString("full_name") );
            }

            System.out.print("Choice: ");
            managerId = in.nextLine();

            if(managerId.equals("0")){
                managerId = "";
            }

            if(typeChoice != 1 && managerId.isEmpty()){
                System.out.println("Employee must belong to a manager");
                return;
            }

            if(!managerId.isEmpty()){
                String checkSql = "SELECT * FROM employees "
                + "WHERE emp_id = ? "
                + "AND employee_type='Manager'";

                PreparedStatement checkPs =con.prepareStatement(checkSql);
                checkPs.setString(1, managerId);

                ResultSet checkRs = checkPs.executeQuery();
                if(!checkRs.next()){
                    System.out.println("Manager does not exist");
                    return;
                }
            }

            // Factory Pattern: create employee object based on selected type
            Employee_Composite employee = EmployeeFactory.createEmployee( type,id, name ); 
         
            // Select contract type and contract information
            System.out.println( "\nChoose Contract Type:" );
            System.out.println("1. Full Time");
            System.out.println("2. Part Time");
            System.out.println("3. Temporary");

            int contractChoice = Integer.parseInt(in.nextLine());

            if(contractChoice < 1|| contractChoice > 3){
                System.out.println("Invalid contract type");
                return;
            }
            
            String contractType;
            double baseSalary = 0; 

            if(contractChoice == 1){
                contractType = "Full Time";
                System.out.print("Base Salary: ");
                String baseSalaryInput = in.nextLine();
                if (!baseSalaryInput.matches("\\d+(\\.\\d+)?")) {
                    System.out.println("Invalid input. Only numbers are allowed for Base Salary.");
                    return;
                }
                baseSalary = Double.parseDouble(baseSalaryInput);
            }
            else if(contractChoice == 2){
                contractType = "Part Time";
            }
            else{
                contractType = "Temporary";
            }
            System.out.print("End Date (YYYY-MM-DD): " );
            String endDate =in.nextLine();
            java.sql.Date contractDate = java.sql.Date.valueOf(endDate);

            if(contractDate.before(new java.util.Date() )){
                System.out.println("Contract date cannot be in the past");
                return;
            }

            String employeeSql = "INSERT INTO employees"
            + "(emp_id, full_name, employee_type, manager_id, emp_state) "
            + "VALUES (?, ?, ?, ?, 'Active')";

            PreparedStatement employeePs = con.prepareStatement(employeeSql);

            employeePs.setString(1, employee.getId());
            employeePs.setString(2, employee.getName());
            employeePs.setString(3, type);

            if(managerId.isEmpty()){
                employeePs.setNull(4, java.sql.Types.VARCHAR);
            }
            else{
                employeePs.setString(4, managerId);
            }
            employeePs.executeUpdate();

            // Save contract information in database
            String contractSql = "INSERT INTO contracts"
            + "(emp_id, contract_type, end_date, base_salary) "
            + "VALUES (?, ?, ?, ?)";

            PreparedStatement contractPs = con.prepareStatement(contractSql);
            contractPs.setString(1, id);
            contractPs.setString(2, contractType);
            contractPs.setDate(3, contractDate);
            contractPs.setDouble(4, baseSalary);// save selected salary here 
            contractPs.executeUpdate();

            java.time.LocalDate today = java.time.LocalDate.now();
            java.time.LocalDate end = contractDate.toLocalDate();

            // Check if the contract is close to expiration
            long days = java.time.temporal.ChronoUnit.DAYS.between(today, end);
            if(days <= 90 && days > 0){
                ContractSubject subject = new ContractSubject(); // Observer Pattern
                Observer hrObs = new HRObserver(subject);
                Observer empObs = new EmployeeObserver(subject);
                Observer mgrObs = new ManagerObserver(subject);

                subject.setMessage( "Contract expiring soon for "
                + employee.getName()
                + "\nRemaining Days: "
                + days);
            }
             
            else if (days == 0) {
                // Observer Pattern: notify HR, employee, and manager about contract status
                ContractSubject subject = new ContractSubject(); 
                Observer hrObs = new HRObserver(subject);
                Observer empObs = new EmployeeObserver(subject);
                Observer mgrObs = new ManagerObserver(subject);

                subject.setMessage( "Contract expiring soon for "
                + employee.getName()
                + "\nexpires today ");
            }
            

            System.out.println("\nEmployee and Contract Added Successfully");
        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    
    /**
     * Displays all employees stored in the system along with their basic
     * information
     */
    
    // ===== View Employees =====
    public static void viewEmployees(){

        try{
            Connection con =DBConnection.getConnection();
           // Retrieve employee information from the database
            String sql
                    = "SELECT e.emp_id, "
                    + "e.full_name, "
                    + "e.employee_type, "
                    + "e.manager_id, "
                    + "e.emp_state, "
                    + "c.contract_type "
                    + "FROM employees e "
                    + "JOIN contracts c "
                    + "ON e.emp_id = c.emp_id";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs =ps.executeQuery();

            System.out.println("\n===== EMPLOYEES =====");

            while(rs.next()){
                System.out.println( "ID: " + rs.getString("emp_id")
                + " | Name: "+ rs.getString("full_name")
                + " | Type: "+ rs.getString("employee_type")
                + " | Manager ID: "+ rs.getString("manager_id")
                + " | State: "+ rs.getString("emp_state") );
            }

        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    
       /**
     * Generates the organizational hierarchy report 
     * using the Composite Pattern
     */
    public static void generateHierarchy(){
        try{
            Connection con =DBConnection.getConnection();
            String sql ="SELECT * FROM employees "
            + "WHERE manager_id IS NULL";

            PreparedStatement ps =con.prepareStatement(sql);

            ResultSet rs =ps.executeQuery();
            String report = "===== HIERARCHY REPORT =====\n\n";
            while(rs.next()){
                String managerId = rs.getString("emp_id");
                String managerName = rs.getString("full_name");
                Manager root = new Manager(managerId, managerName);
               
                // Build hierarchy recursively using Composite Pattern
                buildHierarchy( root, managerId, con );
                report += root.showDetails("") + "\n\n";
            }

            // Save generated hierarchy report to a text file
            java.io.FileWriter writer =new java.io.FileWriter("hierarchy_report.txt" );
            writer.write(report);
            writer.close();

            System.out.println("\nHierarchy report saved to hierarchy_report.txt");

        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    /**
     * Recursively builds the employee hierarchy tree
     * by connecting managers with their subordinates
     */
    // ======= composite pattern =======
    public static void buildHierarchy(Manager manager,String managerId,Connection con)throws Exception{

        // Retrieve all employees under the current manager
        String sql = "SELECT * FROM employees WHERE manager_id=?";
        PreparedStatement ps =con.prepareStatement(sql);
        ps.setString(1, managerId);
        ResultSet rs = ps.executeQuery();

        while(rs.next()){
            String empId =rs.getString("emp_id");
            String fullName = rs.getString("full_name");

            String type = rs.getString("employee_type");
            Employee_Composite employee;

            // Create the appropriate Composite or Leaf object
            if(type.equalsIgnoreCase("Manager")){
                employee = new Manager(empId, fullName); // Composite object
            }
            else if(type.equalsIgnoreCase("Intern")){
                employee = new Intern(empId, fullName); // Leaf object
            }
            else{
                employee = new RegularEmployee_composite(empId,fullName); // Leaf object
            }
            // Add employee to the current manager node
            manager.add(employee);
            
            // Recursively build hierarchy for nested managers
            if(employee instanceof Manager){
                buildHierarchy((Manager) employee,empId, con );
            }
        }
    }
    
    /**
     * Calculates employee salary based on contract type
     * Uses the Strategy Pattern to apply different salary calculation algorithms.
     */
    
    //========= Strategy Pattern =========
    public static void calculateSalary() {

        try {   
            Connection con = DBConnection.getConnection();
            System.out.println("\n===== EMPLOYEES =====");
        
            // Retrieve employee and contract information
            String listSql = "SELECT e.emp_id, e.full_name, c.contract_type, c.base_salary "
                           + "FROM employees e "
                           + "JOIN contracts c ON e.emp_id = c.emp_id "
                           + "ORDER BY CAST(e.emp_id AS UNSIGNED) ASC";
                           
            PreparedStatement listPs = con.prepareStatement(listSql);
            ResultSet listRs = listPs.executeQuery();
            
            // Display available employees for salary calculation
            while (listRs.next()) {
                String empId = listRs.getString("emp_id");
                String fullName = listRs.getString("full_name");
                String contractType = listRs.getString("contract_type");
                double baseSalary = listRs.getDouble("base_salary");
        
                if (contractType.equals("Full Time")) {
                    System.out.println(empId + " - " + fullName + " | " + contractType + " (Base Salary: " + baseSalary + ")");
                } else {
                    System.out.println(empId + " - " + fullName + " | " + contractType);
                }
            }

            System.out.print("\nEnter Employee ID: ");
            String employeeId = in.nextLine();

            // Retrieve selected employee contract details
            String employeeSql
                    = "SELECT c.contract_type, c.base_salary, e.emp_state "
                    + "FROM contracts c "
                    + "JOIN employees e ON c.emp_id = e.emp_id "
                    + "WHERE c.emp_id = ?";
            
            PreparedStatement employeePs = con.prepareStatement(employeeSql);
            employeePs.setString(1, employeeId);
            ResultSet employeeRs = employeePs.executeQuery();

            if (!employeeRs.next()) {
                System.out.println("Employee not found");
                return;
            }
  
            // Salary cannot be calculated for terminated employees
            if (employeeRs.getString("emp_state").equals("Terminated")) {
                System.out.println("Cannot calculate salary. This employee is Terminated.");
                return;
            }

            String contractType = employeeRs.getString("contract_type");
            double fetchedBaseSalary = employeeRs.getDouble("base_salary");
            SalaryStrategy strategy;
            double inputValue;

            // Select the appropriate salary calculation strategy
            if (contractType.equals("Full Time")) {
             
                // Full Time strategy uses the employee's stored base salary, correct joumana
                strategy = new FullTimeStrategy(fetchedBaseSalary); // Full Time salary calculation strategy
                System.out.print("Overtime Hours: ");
                inputValue = Double.parseDouble(in.nextLine());
            }
            else if (contractType.equals("Part Time")) {
                strategy = new PartTimeStrategy(); // Part Time salary calculation strategy
                System.out.print("Worked Hours: ");
                inputValue = Double.parseDouble(in.nextLine());
            } 
            else {
                strategy = new TemporaryStrategy(); // Temporary employee salary calculation strategy
                System.out.print("Worked Days: ");
                inputValue = Double.parseDouble(in.nextLine());
            }

            // Execute salary calculation using the selected strategy
            SalaryContext context = new SalaryContext(strategy);
            double finalSalary = context.executeSalary(inputValue);

            System.out.println("\nContract Type: " + contractType);
            System.out.println("Calculated Salary: " + finalSalary);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    
    /**
     * Manages leave requests
     * Supports add, delete, and undo operations using
     * the Command Pattern.
     */
    // ======== Command Pattern =======
    static void manageLeaveRequests() {
    try {
        System.out.println("\n===== LEAVE REQUESTS =====");
        System.out.println("1. Add Leave Request");
        System.out.println("2. Delete Leave Request");
        System.out.println("3. Undo Last Action");
        System.out.print("Choose option: ");

        int choice = Integer.parseInt(in.nextLine());
   
        switch (choice) { // Select leave request operation
            case 1:
                System.out.print("Employee ID: ");
                String empId = in.nextLine();
                System.out.print("Reason: ");
                String reason = in.nextLine();

                // Validate required leave request information
                if (empId.isEmpty() || reason.isEmpty()) {
                    System.out.println("All fields are required.");
                    return;}

                Connection con = DBConnection.getConnection();
                
                // Check employee state before creating a leave request
                String stateSql = "SELECT emp_state FROM employees WHERE emp_id = ?";
                PreparedStatement statePs = con.prepareStatement(stateSql);
                statePs.setString(1, empId);
                ResultSet stateRs = statePs.executeQuery();

                if (!stateRs.next()) {
                    System.out.println("Employee not found.");
                    return;}
                String empState = stateRs.getString("emp_state");

                // Terminated employees cannot submit leave requests
                if (empState.equals("Terminated")) {
                    System.out.println("Cannot add leave. This employee is Terminated.");
                    return;}

                // Create and execute Add Leave command
                LeaveCommand addCmd = new AddLeaveCommand(empId, reason); // Command Pattern
                leaveInvoker.executeCommand(addCmd);
                break;

            case 2:
                System.out.print("Leave Request ID: ");
                int leaveId = Integer.parseInt(in.nextLine());

                // Create and execute Delete Leave command
                LeaveCommand deleteCmd = new DeleteLeaveCommand(leaveId);
                leaveInvoker.executeCommand(deleteCmd);
                break;

            case 3:
                // Undo the last executed command
                leaveInvoker.undoLast();
                break;

            default:
                System.out.println("Invalid option.");
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
    /**
     * Changes and saves employee states
     * Uses the State Pattern to manage employee behavior transitions
     */
    //======= State Pattern =======
    static void manageEmployeeState() {
    try {
        System.out.print("Employee ID: ");
        String empId = in.nextLine();

        java.sql.Connection con = database.DBConnection.getConnection();
        String sql = "SELECT full_name, emp_state FROM employees WHERE emp_id = ?";
        java.sql.PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, empId);
        java.sql.ResultSet rs = ps.executeQuery();

        if (!rs.next()) {
            System.out.println("Employee ID not found: " + empId);
            return;
        }

        String empName = rs.getString("full_name");
        String savedStateName = rs.getString("emp_state");

        // Restore the saved state from DB instead of always defaulting to Active
        EmployeeContext context = new EmployeeContext(empId, empName);
        switch (savedStateName) {
            case "OnLeave":
                context.setState(new OnLeaveState());
                break;
            case "Probation":
                context.setState(new ProbationState());
                break;
            case "Terminated":
                context.setState(new TerminatedState());
                break;
            default:
                context.setState(new ActiveState());
                break;
        }

        System.out.println("\nCurrent State: " + context.getStateName());
        System.out.println("Change state to:");
        System.out.println("1. Active");
        System.out.println("2. On Leave");
        System.out.println("3. Probation");
        System.out.println("4. Terminated");
        System.out.print("Choose: ");

        int choice = Integer.parseInt(in.nextLine());

        switch (choice) {
            case 1:
                context.setState(new ActiveState());
                break;
            case 2:
                context.setState(new OnLeaveState());
                break;
            case 3:
                context.setState(new ProbationState());
                break;
            case 4:
                context.setState(new TerminatedState());
                break;
            default:
                System.out.println("Invalid option.");
                return;
        }

        // Persist the new state back to the database
        String updateSql = "UPDATE employees SET emp_state = ? WHERE emp_id = ?";
        java.sql.PreparedStatement updatePs = con.prepareStatement(updateSql);
        updatePs.setString(1, context.getStateName());
        updatePs.setString(2, empId);
        updatePs.executeUpdate();

        context.applyState();
        System.out.println("State saved successfully.");

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
}
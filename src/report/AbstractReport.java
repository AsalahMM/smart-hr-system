/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package report; // template pattern

import database.DBConnection;
import java.io.FileWriter;
import java.sql.Connection;

// This is the abstract class for the Template Method pattern.
// It defines the fixed steps for generating any report.
// Subclasses only need to implement fetchData() and getFileName().
public abstract class AbstractReport {

    // shared fields used by all reports
    protected Connection con;    // database connection
    protected FileWriter writer; // used to write the report into a text file

    // this is the template method — the order of steps never changes
    // it is marked final so no subclass can override or change the order
    public final void generateReport(){
        try{
            openFile();        // step 1: create and open the output file
            connectDatabase(); // step 2: connect to the database
            fetchData();       // step 3: fetch data and write it to the file (different for each report)
            closeFile();       // step 4: close the file
            System.out.println("Report generated successfully");
        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    // creates the output file using the name returned by getFileName()
    public void openFile() throws Exception{
        writer = new FileWriter(getFileName());
    }

    // gets the database connection from DBConnection (Singleton)
    public void connectDatabase() throws Exception{
        con = DBConnection.getConnection();
    }

    // closes the file after writing is done
    public void closeFile() throws Exception{
        writer.close();
    }

    // each subclass writes its own SQL query and output here
    public abstract void fetchData() throws Exception;

    // each subclass returns a different file name
    public abstract String getFileName();
}
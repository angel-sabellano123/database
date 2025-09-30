package main;

import config.config;
import java.util.Scanner;

public class Main {
 
    public static void viewTenants(config db) {
        String qry = "SELECT * FROM roomrental";
        String[] headers = {"ID", "First Name", "Last Name", "Contact", "Monthly Pay", "Date"};
        String[] columns = {"s_id", "s_fname", "s_lname", "s_contact", "s_monthly", "s_date"};
        db.viewRecords(qry, headers, columns);
    }
        
    
    public static void main(String[] args) {

        config.connectDB();
        config db = new config();
        Scanner sc = new Scanner(System.in);

        System.out.println("WELCOME!");
        System.out.println("1. Add Tenants");
        System.out.println("2. View Tenant");
        System.out.println("3. Update Tenant");
        System.out.println("4. Delete Tenant's Info.");
        System.out.print("Enter Choice: ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
               
                System.out.print("Tenant's First Name: ");
                String fname = sc.nextLine();

                System.out.print("Tenant's Last Name: ");
                String lname = sc.nextLine();

                System.out.print("Contact Number: ");
                String contact = sc.nextLine();

                System.out.print("Monthly Pay: ");
                String monthly = sc.nextLine();

                System.out.print("Date (YYYY-MM-DD): ");
                String date = sc.nextLine();

                String sql = "INSERT INTO roomrental (s_fname, s_lname, s_contact, s_monthly, s_date) VALUES (?, ?, ?, ?, ?)";
                db.addRecord(sql, fname, lname, contact, monthly, date);

                System.out.println("Tenant added successfully.");
                
                break;
                    
            case 2:
                viewTenants(db);
                
                break;
            
            case 3:
                System.out.println("Enter Tenant ID (s_id) to update: ");
                int id = sc.nextInt();
                sc.nextLine();
                
                System.out.println("Enter New First Name: ");
                String newFname = sc.nextLine();
                
                System.out.println("Enter New Last Name: ");
                String newLname = sc.nextLine();
                
                System.out.println("Enter New Contact: ");
                String newContact = sc.nextLine();
                
                System.out.println("Enter New Monthly Pay: ");
                String newMonthly = sc.nextLine();
                
                String updateQry = "UPDATE roomrental SET s_fname = ?, s_lname = ?, s_contact = ?, s_monthly = ? WHERE s_id = ?";
                db.updateRecord(updateQry, newFname, newLname, newContact, newMonthly, id );
               
                break;
                
            case 4:
                System.out.println("Enter Tenant ID (s_id) to delete: ");
                int deleteID = sc.nextInt();
                sc.nextLine();
                
                String delQry = "DELETE FROM roomrental WHERE s_id = ? ";
                db.deleteRecord(delQry, deleteID);
                
                break;
         

           
        }

        sc.close();
    }
}
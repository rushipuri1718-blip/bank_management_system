package bankproject;

import java.sql.*;
import java.util.Scanner;

public class IPPB_pd {

    final String URL = "jdbc:mysql://127.0.0.1:3306/bank"; 
    final String USER = "root"; 
    final String PASS = "rushi@123";    

    Scanner sc = new Scanner(System.in);

   
    public void addCustomer() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            System.out.print("Enter Customer Name: ");
            String name = sc.next();
            
            System.out.print("Enter Account Number: ");
            long accountNo = sc.nextLong();
            
            System.out.print("Enter Initial Balance: ");
            double balance = sc.nextDouble();
            
            System.out.print("Enter mobile number: ");
            long mobile = sc.nextLong();

            System.out.print("Enter email id: ");
            String email = sc.next();


            String query = "INSERT INTO customer (name, accountNo, balance,mobile,email) VALUES (?, ?, ?,?,?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, name);
            pst.setLong(2, accountNo);
            pst.setDouble(3, balance);
            pst.setLong(4,mobile);
            pst.setString(5, email);

            pst.executeUpdate();
            System.out.println(" Customer added successfully");

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Account number already exists!");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void creditMoney() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            System.out.print("Enter Account Number: ");
            long accountNo = sc.nextLong();
            
            System.out.print("Enter Amount to Credit: ");
            double amount = sc.nextDouble();

            String updateQuery = "UPDATE customer SET balance = balance + ? WHERE accountNo = ?";
            PreparedStatement pst = con.prepareStatement(updateQuery);
            pst.setDouble(1, amount);
            pst.setLong(2, accountNo);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println(" Amount credited successfully");
            } else {
                System.out.println(""
                		+ " Account not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public void debitMoney() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            System.out.print("Enter Account Number: ");
            long accountNo = sc.nextLong();
            
            System.out.print("Enter Amount to Debit: ");
            double amount = sc.nextDouble();

            String checkQuery = "SELECT balance FROM customer WHERE accountNo = ?";
            PreparedStatement checkStmt = con.prepareStatement(checkQuery);
            checkStmt.setLong(1, accountNo);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                double balance = rs.getDouble("balance");
                if (balance >= amount) {
                    String updateQuery = "UPDATE customer SET balance = balance - ? WHERE accountNo = ?";
                    PreparedStatement pst = con.prepareStatement(updateQuery);
                    pst.setDouble(1, amount);
                    pst.setLong(2, accountNo);
                    pst.executeUpdate();
                    System.out.println("Amount debited successfully!");
                } else {
                    System.out.println(" Insufficient balance!");
                }
            } else {
                System.out.println("Account not found!");
            }
            
            
            

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteAccount() {
   	 try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
   		    System.out.print("Enter Account Number to Delete: ");
   	        long accNo = sc.nextLong();

   	        
   	        String checkQuery = "SELECT * FROM customer WHERE accountNo = ?";
   	        PreparedStatement chk = con.prepareStatement(checkQuery);
   	        chk.setLong(1, accNo);
   	        ResultSet rs = chk.executeQuery();

   	        if (rs.next()) {
   	            System.out.println("Account Found:");
   	            System.out.println("Name: " + rs.getString("name"));
   	            System.out.println("Balance: " + rs.getDouble("balance"));

   	          
   	            System.out.print("Are you sure you want to delete this account? (yes/no): ");
   	            String confirm = sc.next();

   	            if (confirm.equalsIgnoreCase("yes")) {
   	                String deleteQuery = "DELETE FROM customer WHERE accountNo = ?";
   	                PreparedStatement del = con.prepareStatement(deleteQuery);
   	                del.setLong(1, accNo);
   	                del.executeUpdate();
   	                System.out.println("\nAccount deleted successfully!");
   	            } else {
   	                System.out.println("\nDelete cancelled.");
   	            }

   	        } else {
   	            System.out.println("\nAccount not found!");
   	        }

   	    } catch (Exception e) {
   	        e.printStackTrace();
   	    }
   	}
    	 
    	
    
    public void checkBalance() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            System.out.println("1. Check specific account balance");
            System.out.println("2. View all customers");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Enter Account Number: ");
                long accountNo = sc.nextLong();
                String query = "SELECT * FROM customer WHERE accountNo = ?";
                PreparedStatement pst = con.prepareStatement(query);
                pst.setLong(1, accountNo);
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Account No: " + rs.getLong("accountNo"));
                    System.out.println("Balance: " + rs.getDouble("balance"));
                } else {
                    System.out.println(" Account not found!");
                }

            } else if (ch == 2) {

                String query = "SELECT * FROM customer";
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(query);

                System.out.println("\n--- All Customers ---");

                while (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Account No: " + rs.getLong("accountNo"));
                    System.out.println("Balance: " + rs.getDouble("balance"));

                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
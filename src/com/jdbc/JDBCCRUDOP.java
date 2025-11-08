package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;

public class JDBCCRUDOP  {
    public static void main(String args[]) {
        String url = "jdbc:mysql://localhost:3306/testdb"; 
        String user = "root";
        String password = "root"; 
        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");

           
            Connection con = DriverManager.getConnection(url, user, password);
            Scanner sc=new Scanner(System.in);
            System.out.print("Enter student id: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter student name: ");
            String name = sc.nextLine();
            System.out.print("Enter student age: ");
            int age = sc.nextInt();
          
            String insertQuery = "INSERT INTO student (id, name, age) VALUES (?, ?, ?)";
            PreparedStatement psInsert = con.prepareStatement(insertQuery);
            psInsert.setInt(1, id);
            psInsert.setString(2, name);
            psInsert.setInt(3,age);
            psInsert.executeUpdate();
            
            int rows = psInsert.executeUpdate();

        
            if (rows > 0)
                System.out.println("Record inserted successfully!");
            else
                System.out.println("Insert failed!");
           

            // -------------------------------
   
            String selectQuery = "SELECT * FROM student";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(selectQuery);

            System.out.println("\nStudent Table:");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + "  " + rs.getString("name") + "  " + rs.getInt("age"));
            }

           
            String updateQuery = "UPDATE student SET age = ? WHERE id = ?";
            PreparedStatement psUpdate = con.prepareStatement(updateQuery);
            psUpdate.setInt(1, 23);
            psUpdate.setInt(2, 1);
            psUpdate.executeUpdate();
            

          
            /*String deleteQuery = "DELETE FROM student WHERE id = ?";
            PreparedStatement psDelete = con.prepareStatement(deleteQuery);
            psDelete.setInt(1, 1);
            psDelete.executeUpdate();*/
           
       
            con.close();
        }
        catch (Exception e) {
           e.printStackTrace();
        }
    }
}


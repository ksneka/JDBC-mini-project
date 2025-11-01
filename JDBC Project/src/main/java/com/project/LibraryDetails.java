package com.project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;


public class LibraryDetails
{
	public static void main (String args[])
	{
		String url="jdbc:mysql://localhost:3306/library_db";
		String user="root";
		String password="sneka701@mysql";
		
		try
		{
//Load the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
//connect to database
			Connection con=DriverManager.getConnection(url,user, password);
			System.out.println("connected to Library Database!");
			
//create statement
			Statement stmt=con.createStatement();
			
//Insert a book record
			String insert="INSERT INTO books(title, author, price) VALUES('Java', 'James Gosling', 499.0)";
			stmt.executeUpdate(insert);
			System.out.println("Book Added Successfully!");
			
//Retrieve data
			ResultSet rs= stmt.executeQuery("SELECT * FROM books");
			System.out.println("-----Library Books----");
			
			while (rs.next())
			{
				System.out.println(rs.getInt("id") + " | " +
						           rs.getString("title") + "| " + 
						           rs.getString("author") + " | " +
						           rs.getDouble("price"));
			}
			
//close connection
			con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		
			}
			
			
		}
	}



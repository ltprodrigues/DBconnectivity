package org.example.dbconnectivity;

import javafx.application.Application;


//java database connector = JDBC -> API needs to be imported; package
//1)connection obj -> manager
//2) statement obj -> execute sql commands
//sqlite for database


import java.sql.*;

public class Launcher {

    private static String URL = "jdbc:sqlite:demo.db";

    public static void insertStudents(Connection conn, String name, double mark) throws SQLException {

        //q-mark notation
        String sqlQuery = "INSERT INTO students(name, grade) VALUES(?, ?)";


        PreparedStatement pstmt = conn.prepareStatement(sqlQuery);
        pstmt.setString(1, name);
        pstmt.setDouble(2, mark);

        pstmt.executeUpdate();
        System.out.println("Record inserted successfully");

        pstmt.close();
    }

    public static void createTable(Connection conn) throws SQLException{
        String sqlQuery = "CREATE TABLE IF NOT EXISTS students(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "grade REAL)";

        Statement stmt = conn.createStatement();

        stmt.execute(sqlQuery);
        System.out.println("Table created");

        stmt.close();
    }

    private static void viewData(Connection conn) throws SQLException {

        String sqlQ = "SELECT * FROM students";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sqlQ);

        while(rs.next()){
            System.out.println(rs.getInt("id") + " " + rs.getString("name")
                    + " " + rs.getDouble("grade"));
        }

    }

    public static void main(String[] args) {

        try(Connection conn = DriverManager.getConnection(URL)){
            if(conn != null) {
                System.out.println("Database connection established successfully");
                //createTable(conn);
                //insertStudents(conn, "Leticia", 9.5);
                //viewData(conn);
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }


        Application.launch(StudentDBApp.class, args);
    }


}

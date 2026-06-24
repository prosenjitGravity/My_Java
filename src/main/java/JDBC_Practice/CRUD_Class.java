package JDBC_Practice;

import java.sql.*;

public class CRUD_Class {
    static Statement statement = null ;
    public static void main(String[] args){
        String _URL="jdbc:postgresql://localhost:5432/bookstore";
        String _USER_NAME ="postgres";
        String _PASSWORD = "root";
        Connection con = null;
        try{
            Class.forName("org.postgresql.Driver");
            con = DriverManager.getConnection(_URL,_USER_NAME,_PASSWORD);
            statement = con.createStatement();
            takeAction("read");



        }catch(Exception e){
            e.printStackTrace();
        }

    }

    public static  void takeAction (String action) throws SQLException {
        switch (action){
            case "create":
                break;
            case "read" : read();
                break;
            case "update":
                break;
            case "delete":
                break;
            default:
                System.out.println("Action Not Match");
        }
    }
    public static void read() throws SQLException {
        ResultSet rs = statement.executeQuery("SELECT * FROM books");
        while(rs.next()){
            System.out.print("{ id : "+rs.getInt(1)+",");
            System.out.print(" author : "+rs.getString(2)+",");
            System.out.print(" isbn_No : "+rs.getString(3)+",");
            System.out.println(" Title : "+rs.getString(4)+" }");
            System.out.println("---------------------------------------------------------------------------------");

        }
    }
}

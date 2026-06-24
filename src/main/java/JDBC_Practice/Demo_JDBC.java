package JDBC_Practice;


/* JDBC 7 STEPS :
    1.Import Package
    2.Load and Register
    3.Create Connection
    4.Create Statement
    5.Execute Statement
    6.Process The Result
    7.close
*/
import java.sql.*;
public class Demo_JDBC {
    public static void main(String[] args)  {
        String _URL="jdbc:postgresql://localhost:5432/WBJIT";
        String _USER_NAME ="postgres";
        String _PASSWORD = "root";
        Connection con = null;
        try{
            Class.forName("org.postgresql.Driver");
            con = DriverManager.getConnection(_URL,_USER_NAME,_PASSWORD);
            System.out.println("Connection Established : ");

            Statement statement = con.createStatement();
//            statement.execute("SELECT * FROM wbtsa.tsa_jtsauser");
            ResultSet rs = statement.executeQuery("SELECT * FROM wbtsa.tsa_jtsauser");
            int count=0;
            while (rs.next()) {
                count++;
                String column1Value = rs.getString("parentid");

                String column2Value = rs.getString("userid");
                System.out.println("parentid: " + column1Value + ", userid: " + column2Value);

            }

            System.out.println(" total count is  : "+count);

        }catch(Exception e){
            e.printStackTrace();
        }
        finally {
            if (con != null) {
                try {
                    con.close();
                } catch (SQLException e) {
                    e.printStackTrace(); // Handle the close exception
                }
            }
        }
    }
}

package THEORY;
import java.sql.*;
public class jdbc {


    public static void main(String[] args) throws Exception /*or we can use try catch */ {
        String sql="select name from product where id=8";// the query
        String url="jdbc:postgresql://localhost:5432/arsh";// ADDRESS OF DATABASE
        String username="arsh";// IN DATABSE
        String password="0000";// u created in the database


        Connection con=DriverManager.getConnection(url, username, password);// creating connection


        Statement st=con.createStatement();// creating statement using connectin interface
        ResultSet rs=  st.executeQuery(sql);// executuion query and storing inn result 
        rs.next();
        String name=rs.getString(1);
        System.out.println(name);

        
    }
    
}

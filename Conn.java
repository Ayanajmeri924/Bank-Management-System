
package bank.management.system;
import java.sql.*;
public class Conn {
    Connection c;
    Statement s;
    public Conn(){
        try{
//            Class.forName(com.mysql.cj.jdbc.Driver);
            Class.forName("com.mysql.cj.jdbc.Driver");

            c=DriverManager.getConnection("jdbc:mysql://localhost:3306/bankmanagementsystem","root","Ayanmysql@25");
            
            s=c.createStatement();
//            JOptionPane.showMessageDialog(null, "Data Stored Successfully!");
            
         
        }catch(Exception e){
            System.out.println("error : in file Conn : "+e);
        }
    }
}

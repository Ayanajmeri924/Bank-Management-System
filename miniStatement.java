
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class miniStatement extends JFrame implements ActionListener {
    
    String pinNumber;
    JButton back;
    miniStatement(String pinNumber){
        this.pinNumber=pinNumber;
        setTitle("Mini-Statement");
        setLayout(null);
        
        JLabel mini =new JLabel();
        mini.setBounds(20,140,400,200);
        add(mini);
        
        JLabel bank=new JLabel("Ajmeri's Brother Bank");
        bank.setBounds(130,20,150,20);
        add(bank);
        
        JLabel card=new JLabel();
        card.setBounds(20,80,300,20);
        add(card);
        
        try{
            Conn con=new Conn();
            ResultSet rs=con.s.executeQuery("select * from login where Pin_No= '"+pinNumber+"' ");
            
            while(rs.next()){
                card.setText("Card number : "+rs.getString("Card_No").substring(0,4) + "xxxxxxxx" +rs.getString("Card_No").substring(12));
                
            }
        }catch(Exception e){
            System.out.println(e);
        }
        
        //mini statement 
        
         try{
            Conn con=new Conn();
            ResultSet rs=con.s.executeQuery("select * from bank where pin= '"+pinNumber+"' ");
            
            while(rs.next()){
               mini.setText(mini.getText() + "<html>" 
                       + rs.getString("date")
                       + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"  + rs.getString("type") 
                       + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"  
                       + rs.getString("amount")  + "<br><br><html>"  );
                
            }
        }catch(Exception e){
            System.out.println(e);
        }
         
         
        
        setSize(400,600);
        setLocation(20,20);
        setVisible(true);
        
        back=new JButton("back");
        back.setBounds(130,500,100,25);
        back.addActionListener(this);
        add(back);
        
    }
        

    public void actionPerformed(ActionEvent e) {
      if(e.getSource()==back){
          setVisible(false);
          new Transaction(pinNumber).setVisible(true);
      }
    }
    public static void main(String[] args) {
        new miniStatement("");
    }
}

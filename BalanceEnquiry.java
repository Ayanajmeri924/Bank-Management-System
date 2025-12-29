

package bank.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class BalanceEnquiry extends JFrame implements ActionListener {
    
    String pinNumber;
    JButton back;
    BalanceEnquiry(String pinNumber){
        this.pinNumber=pinNumber;
        
        setLayout(null);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,900,800);//i change it from 900 to 800 
        add(image);

        back=new JButton("back");
        back.setBounds(355,470,150,30);
         back.addActionListener(this);
        image.add(back); 
        
       
        int balance=0;
          Conn con=new Conn();
          try{
              ResultSet rs=con.s.executeQuery("Select *from bank where pin ='"+pinNumber+"' ");

              while(rs.next()){
                  if(rs.getString("type").equals("Deposit")){
                      balance+=Integer.parseInt(rs.getString("amount"));
                      
                  }else{
                      balance -=Integer.parseInt(rs.getString("amount"));
                  }
              }
          }catch(Exception e){
              System.out.println(e);
          }
        
          JLabel text=new JLabel("Your current  Account balance is \n Rs "+balance+" ");
          text.setForeground(Color.white);
          text.setBounds(170,300,400,30);
          image.add(text);
          
          
        setSize(900,900);
        setLocation(300,0);
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==back){
            setVisible(false);
            new Transaction(pinNumber).setVisible(true);
            
        }
        
        
          
    }
    public static void main(String[] args) {
        new BalanceEnquiry("");
    }
}

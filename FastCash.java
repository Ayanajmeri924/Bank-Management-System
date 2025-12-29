
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;


public class FastCash extends JFrame implements ActionListener {
    
    JButton balanceEnquiry,deposit,pinChange,miniStatement,fastCash,exit,withdrawl;
    String pinNumber;
    
    FastCash(String pinNumber){
        
        this.pinNumber=pinNumber;
        
        setLayout(null);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,900,800);//i change it from 900 to 800 
        add(image);
        
        JLabel text=new JLabel("Choose the amount you want to FastCash ");
        text.setBounds(170,275,500,25);
        text.setForeground(Color.white);
        text.setFont(new Font("system",Font.BOLD,16));
        image.add(text);//this will add text abi=ove image
        
        JLabel text1=new JLabel("withdrawl");
        text1.setBounds(170,302,500,25);
        text1.setForeground(Color.white);
        text1.setFont(new Font("system",Font.BOLD,16));
        image.add(text1);//this will add text abi=ove image
        
        deposit=new JButton("Rs 100");
        deposit.setBounds(170,365,150,30);
         deposit.addActionListener(this);
        image.add(deposit);
        
        withdrawl=new JButton("Rs 500");
        withdrawl.setBounds(355,365,150,30);
         withdrawl.addActionListener(this);
        image.add(withdrawl);
        
        fastCash=new JButton("Rs 1000");
        fastCash.setBounds(170,400,150,30);
         fastCash.addActionListener(this);
        image.add(fastCash);
        
        miniStatement=new JButton("Rs 2000");
        miniStatement.setBounds(355,400,150,30);
         miniStatement.addActionListener(this);
        image.add(miniStatement);
        
        pinChange=new JButton("Rs 5000");
        pinChange.setBounds(170,435,150,30);
         pinChange.addActionListener(this);
        image.add(pinChange);
        
        balanceEnquiry=new JButton("Rs 10000");
        balanceEnquiry.setBounds(355,435,150,30);
         balanceEnquiry.addActionListener(this);
        image.add(balanceEnquiry);
        
        exit=new JButton("back");
        exit.setBounds(355,470,150,30);
        exit.addActionListener(this);
        image.add(exit);
        
        setSize(900,900);
        setLocation(300,0);
//        setUndercorated(true);
        setVisible(true);
        
    }

    public static void main(String[] args) {
        new FastCash("");
    }

  
    public void actionPerformed(ActionEvent ae) {
        
        
      if(ae.getSource()==exit){
//          System.exit(0);
            setVisible(false);
            new Transaction(pinNumber).setVisible(true);
      }else{
          String amount=((JButton)ae.getSource()).getText().substring(3);
          Conn con=new Conn();
          try{
              ResultSet rs=con.s.executeQuery("Select *from bank where pin ='"+pinNumber+"' ");
              int balance=0;
              while(rs.next()){
                  if(rs.getString("type").equals("Deposit")){
                      balance+=Integer.parseInt(rs.getString("amount"));
                      
                  }else{
                      balance -=Integer.parseInt(rs.getString("amount"));
                  }
              }
              
              if(ae.getSource() !=exit && balance < Integer.parseInt(amount)){
                  JOptionPane.showMessageDialog(null, "Insuficient balance!");
                  return;
                  
              }
              Date date=new Date();
               String query="insert into bank values(?,?,?,?)";

                PreparedStatement ps =
                con.c.prepareStatement(query);

                  ps.setString(1, pinNumber);
                 ps.setString(2, "" + date);
                 ps.setString(3, "Withdrawal");
                 ps.setString(4,amount);

                 ps.executeUpdate();
                 JOptionPane.showMessageDialog(null, "Rs. " + amount + " Debited Successfully");
                 
                 setVisible(false);
                 new Transaction(pinNumber).setVisible(true);
              
          }catch(Exception e){
              System.out.println(e);
          }
          
      }
      
//      if(e.getSource()==deposit){
//          setVisible(false);
//          new Deposit(pinNumber).setVisible(true);
//      }
//        if(e.getSource()==withdrawl){
//          setVisible(false);
//          new Withdrawal(pinNumber).setVisible(true);
//      }
    }
}

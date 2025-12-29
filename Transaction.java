
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Transaction extends JFrame implements ActionListener {
    
    JButton balanceEnquiry,deposit,pinChange,miniStatement,fastCash,exit,withdrawl;
    String pinNumber;
    Transaction(String pinNumber){
        
        this.pinNumber=pinNumber;
        
        setLayout(null);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,900,800);//i change it from 900 to 800 
        add(image);
        
        JLabel text=new JLabel("Please select your Transaction");
        text.setBounds(210,275,700,35);
        text.setForeground(Color.white);
        text.setFont(new Font("system",Font.BOLD,16));
        image.add(text);//this will add text abi=ove image
        
        deposit=new JButton("Deposit");
        deposit.setBounds(170,365,150,30);
         deposit.addActionListener(this);
        image.add(deposit);
        
        withdrawl=new JButton("Withdrawl");
        withdrawl.setBounds(355,365,150,30);
         withdrawl.addActionListener(this);
        image.add(withdrawl);
        
        fastCash=new JButton("Fast Cash");
        fastCash.setBounds(170,400,150,30);
         fastCash.addActionListener(this);
        image.add(fastCash);
        
        miniStatement=new JButton("Mini Statement");
        miniStatement.setBounds(355,400,150,30);
         miniStatement.addActionListener(this);
        image.add(miniStatement);
        
        pinChange=new JButton("Pin-Change");
        pinChange.setBounds(170,435,150,30);
         pinChange.addActionListener(this);
        image.add(pinChange);
        
        balanceEnquiry=new JButton("Balance Enquiry");
        balanceEnquiry.setBounds(355,435,150,30);
         balanceEnquiry.addActionListener(this);
        image.add(balanceEnquiry);
        
        exit=new JButton("Exit");
        exit.setBounds(355,470,150,30);
        exit.addActionListener(this);
        image.add(exit);
        
        setSize(900,900);
        setLocation(300,0);
//        setUndercorated(true);
        setVisible(true);
        
    }

    public static void main(String[] args) {
        new Transaction("");
    }

  
    public void actionPerformed(ActionEvent e) {
      if(e.getSource()==exit){
          System.exit(0);
      }
      if(e.getSource()==deposit){
          setVisible(false);
          new Deposit(pinNumber).setVisible(true);
      }
        if(e.getSource()==withdrawl){
          setVisible(false);
          new Withdrawal(pinNumber).setVisible(true);
      }
        if(e.getSource()==fastCash){
            setVisible(false);
            new FastCash(pinNumber).setVisible(true);
        }
        if(e.getSource()==pinChange){
            setVisible(false);
            new PinChange(pinNumber).setVisible(true);
        }
        if(e.getSource()==balanceEnquiry){
            setVisible(false);
            new BalanceEnquiry(pinNumber).setVisible(true);
        }
        if(e.getSource()==miniStatement){
            setVisible(false);
            new miniStatement(pinNumber).setVisible(true);
        }
    }
}

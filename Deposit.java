
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class Deposit extends JFrame implements ActionListener {
    int total=0;
    String pinNumber;
    JButton deposit,back;
    JTextField amount;
    Deposit(String pinNumber){
        this.pinNumber=pinNumber;
        
        setLayout(null);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,900,800);//i change it from 900 to 800 
        add(image);

        JLabel text=new JLabel("Enter the amount you want to deposit");
        text.setBounds(190,275,700,35);
        text.setForeground(Color.white);
        text.setFont(new Font("system",Font.BOLD,16));
        image.add(text);//this will add text above image
        
        amount=new JTextField();
        amount.setFont(new Font("raleway",Font.BOLD,22));
        amount.setBounds(170,340,320,25);
        image.add(amount);
        
        deposit=new JButton("Deposit");
        deposit.setBounds(355,435,150,30);
        deposit.addActionListener(this);
        image.add(deposit);      
        
        back=new JButton("back");
        back.setBounds(355,470,150,30);
         back.addActionListener(this);
        image.add(back); 
        
        setSize(900,900);
        setLocation(300,0);
        setVisible(true);
        //hello
    }
        
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==deposit){
            
            String number=amount.getText();
            Date date=new Date();
            if(number.equals("")){
                JOptionPane.showMessageDialog(null, "Please enter the amount you want to deposit" );
                
            }else {
                Conn con=new Conn();
                String query="insert into bank values(?,?,?,?)";
                try{
                   PreparedStatement ps =
                   con.c.prepareStatement(query);

                     ps.setString(1, pinNumber);
                    ps.setString(2, "" + date);
                    ps.setString(3, "Deposit");
                    ps.setString(4,number);
                    
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Rs. " + number + " Deposited Successfully");
                    setVisible(false);
                    new Transaction(pinNumber).setVisible(true);

                    
                    
                }catch(Exception e){
                    System.out.println(e);
                }
            }
        }
        if(ae.getSource()==back){
            setVisible(false);
            new Transaction(pinNumber).setVisible(true);
        }
                
    }
    public static void main(String[] args) {
        new Deposit("");
    }
    
}


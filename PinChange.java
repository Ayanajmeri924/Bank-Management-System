

package bank.management.system;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import java.sql.*;
import java.util.Date;

public class PinChange extends JFrame implements ActionListener{

    String pinNumber;
    JButton back,pinChange;
//    JTextField pin,reEnter;
    JPasswordField pin,reEnter;
    PinChange(String pinNumber){
        
       this.pinNumber=pinNumber;
        setLayout(null);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,900,800);//i change it from 900 to 800 
        add(image);

        JLabel text=new JLabel("Enter new Pin");
        text.setBounds(190,305,700,35);
        text.setForeground(Color.white);
        text.setFont(new Font("system",Font.BOLD,16));
        image.add(text);//this will add text above image
        
        pin=new JPasswordField();
        pin.setFont(new Font("raleway",Font.BOLD,22));
        pin.setBounds(170,340,320,25);
        image.add(pin);
        
        //reEner pin
        JLabel text1=new JLabel("Re-Enter Pin");
        text1.setBounds(190,385,700,35);
        text1.setForeground(Color.white);
        text1.setFont(new Font("system",Font.BOLD,16));
        image.add(text1);//this will add text above image
        
        reEnter=new JPasswordField();
        reEnter.setFont(new Font("raleway",Font.BOLD,22));
        reEnter.setBounds(170,420,320,25);
        image.add(reEnter);
        
//        JButton deposit=new JButton("Deposit");
//        deposit.setBounds(355,435,150,30);
//        deposit.addActionListener(this);
//        image.add(deposit);      

        pinChange=new JButton("pinChange");
        pinChange.setBounds(170,470,150,30);
         pinChange.addActionListener(this);
        image.add(pinChange); 
        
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
        if(ae.getSource()==pinChange){
//            String pin1=pin.getText();
            String pin1=new String(pin.getPassword());
//            String repin1=reEnter.getText();
            String repin1=new String(reEnter.getPassword());
            if(pin1.equals("")){
                    JOptionPane.showMessageDialog(null, "Please enter you new pin");
            }
            else if(repin1.equals("")){
                JOptionPane.showMessageDialog(null, "Please re-enter you new pin");
            }else{
                
                
                if(pin1.equals(repin1)){


                    Conn con=new Conn();
                    String unsafemode="SET SQL_SAFE_UPDATES = 0 ";
                    String safemode="SET SQL_SAFE_UPDATES = 1 ";

                    String querylogin="update login set Pin_No= ? where Pin_No=?";
                    String querybank="update bank set pin= ? where pin=?";
                    String querySignupThree="update SignupThree set Pin_No= ? where Pin_No=?";
                    
                    try{

                        con.s.executeUpdate(unsafemode);//making it unsafe to change pin

                         PreparedStatement ps =con.c.prepareStatement(querylogin);
                         ps.setString(1, ""+ repin1);
                        ps.setString(2, "" + pinNumber);
                        
                        PreparedStatement ps1 =con.c.prepareStatement(querybank);
                         ps1.setString(1, ""+ repin1);
                        ps1.setString(2, "" + pinNumber);
                        
                        PreparedStatement ps2 =con.c.prepareStatement(querySignupThree);
                         ps2.setString(1, ""+ repin1);
                        ps2.setString(2, "" + pinNumber);

                        ps.executeUpdate();
                        ps1.executeUpdate();
                        ps2.executeUpdate();


                        con.s.executeUpdate(safemode);//back to safemode

                        JOptionPane.showMessageDialog(null, "PinChange from. " + pinNumber + " to "+pin1+" " );
                        setVisible(false);
                        new Transaction(pin1).setVisible(true);

                    }catch(Exception e){
                        System.out.println(e);
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Pin didn't matched!");
                    setVisible(false);
                    new Transaction(pinNumber).setVisible(true);
                }
            }
            
//            String number=amount.getText();
//            Date date=new Date();
//            if(pinChange.equals("")){
//                JOptionPane.showMessageDialog(null, "Please enter the amount you want to deposit" );
//                
//            }else {
//                Conn con=new Conn();
//                String query="insert into bank values(?,?,?,?)";
//                try{
//                   PreparedStatement ps =
//                   con.c.prepareStatement(query);
//
//                     ps.setString(1, pinNumber);
//                    ps.setString(2, "" + date);
//                    ps.setString(3, "Deposit");
//                    ps.setString(4,number);
//                    
//                    ps.executeUpdate();
//                    JOptionPane.showMessageDialog(null, "Rs. " + number + " Deposited Successfully");
//                    setVisible(false);
//                    new Transaction(pinNumber).setVisible(true);
//
//                    ps.executeUpdate();
//                    
//                }catch(Exception e){
//                    System.out.println(e);
//                }
//            }
        }
        if(ae.getSource()==back){
            setVisible(false);
            new Transaction(pinNumber).setVisible(true);
        }
                
    }
    
    public static void main(String[] args) {
        new PinChange("");
    }
}

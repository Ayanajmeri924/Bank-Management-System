
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;


public class Login extends JFrame implements ActionListener{
    JLabel cardNo,pin;
    JTextField cardText;
    JPasswordField pinText;
    JButton clear,login,signup;
    Login(){
        setTitle("Automated Taller Machine");//will give title to box
        setLayout(null);
        getContentPane().setBackground(Color.white);
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));//image load
        Image i2=i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);//image ko resize karega accorgin to us
        ImageIcon i3=new ImageIcon(i2);
        JLabel label=new JLabel(i3);//jlabel can't directly take from image so imageicon ke through hoga
        add(label); // yeh add karega icon ko box mei
        
        JLabel text=new JLabel("Welcome to ATM");
        add(text);
        text.setFont(new Font("Osward",Font.BOLD,30));
        text.setBounds(200, 40, 400, 40);
        
        
        cardNo=new JLabel("Card No: ");
        add(cardNo);
        cardNo.setFont(new Font("Raieway",Font.BOLD,20));
        cardNo.setBounds(120, 150, 150, 30);
        cardText =new JTextField();
        cardText.setBounds(300,150,250,30);
        cardText.setFont(new Font("Arial",Font.BOLD,14));
        add(cardText);
        
        pin=new JLabel("PIN: ");
        add(pin);
        pin.setFont(new Font("Raieway",Font.BOLD,20));
        pin.setBounds(120, 220, 250, 30);
        pinText =new JPasswordField();
        pinText.setBounds(300,220,250,30);
        pinText.setFont(new Font("Arial",Font.BOLD,14));
        add(pinText);
        
        login=new JButton("SIGN IN");
        login.setBounds(300, 300, 100, 30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);
        
        clear=new JButton("CLEAR");
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.setBounds(430, 300, 100, 30);
        clear.addActionListener(this);
        add(clear);
        
        signup=new JButton("SIGN UP");
        signup.setBackground(Color.BLACK);
        signup.setForeground(Color.WHITE);
        signup.setBounds(300, 350, 230, 30);
        signup.addActionListener(this);
        add(signup);
        
        setSize(800,480);//box ka size
        setVisible(true);//box ko dekhne keliye visibilty true karna hoga bydefaut false hota hai
        setLocation(350,200);//bydefaut box top-left mei khulta hai so yeeh location change karega from leftt to top distace 
        label.setBounds(70,10,100,100);
        
        
        
        
        
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        
        if(e.getSource()==clear){
            cardText.setText("");
            pinText.setText("");
            
        }else if(e.getSource()==login){
            Conn con=new Conn();
            String card1=cardText.getText().trim();
            String pin1=new String(pinText.getPassword()).trim();
//            System.out.println("Entered CardNo = [" + card1 + "]");
//            System.out.println("Entered PinNo  = [" + pin1 + "]");
//            System.exit(0);
//            String query="select * from login where Card_No = '"+card1+"' and  Pin_No = '"+pin1+"' ";

            

            
            try{
                PreparedStatement ps =
                con.c.prepareStatement(
                        
                "SELECT * FROM login WHERE Card_No=? AND Pin_No=?");

                ps.setString(1, card1);
                ps.setString(2, pin1);

                ResultSet rs = ps.executeQuery();
//                ResultSet rs=c.s.executeQuery(query);
                if(rs.next()){
                    JOptionPane.showMessageDialog(null,"Successfully Login \n Have a nice day!");
                    rs.close();


                    setVisible(false);
                    new Transaction(pin1).setVisible(true);
                }else{
                    JOptionPane.showMessageDialog(null,"Wrong Pin Number or Card Number \n Try again!");
                }
                
            }catch(Exception ae){
                System.out.println(ae);
            }
            
            
        }else if(e.getSource() == signup){
            setVisible(false);
            new SignupOne().setVisible(true);
            
        }
                
    }
    public static void main(String[] args) {
        new Login();
    }

    
}

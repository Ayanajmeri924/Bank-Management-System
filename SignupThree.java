package bank.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;

public class SignupThree extends JFrame implements ActionListener{
    
    JRadioButton r1,r2,r3,r4;
   
    JCheckBox c1,c2,c3,c4,c5,c6,c7;
    JButton submit,cancel;
    String formno;
    
    SignupThree(String formno){
        
        this.formno=formno;
        setLayout(null);
        
        JLabel l1=new JLabel("Page 3 : Account Details ");
        l1.setFont(new Font("Raleway",Font.BOLD,22));
        l1.setBounds(280,40,400,40);
        add(l1);
        
        JLabel type=new JLabel("Account Types ");
        type.setFont(new Font("Raleway",Font.BOLD,22));
        type.setBounds(100,140,200,30);
        add(type);
        
        r1=new JRadioButton("Saving Account");
        r1.setFont(new Font("Raleway",Font.BOLD,16));
        r1.setBounds(100,180,150,20);
        r1.setBackground(Color.white);
        add(r1);
        
        r2=new JRadioButton("Fixed Deposite Account");
        r2.setFont(new Font("Raleway",Font.BOLD,16));
        r2.setBounds(350,180,250,20);
        r2.setBackground(Color.white);
        add(r2);
        
        r3=new JRadioButton("Recurring Deposite Account");
        r3.setFont(new Font("Raleway",Font.BOLD,16));
        r3.setBounds(350,220,250,20);
        r3.setBackground(Color.white);
        add(r3);
        
        r4=new JRadioButton("Current Account");
        r4.setFont(new Font("Raleway",Font.BOLD,16));
        r4.setBounds(100,220,250,20);
        r4.setBackground(Color.white);
        add(r4);
        
        ButtonGroup groupAcc =new ButtonGroup();
        groupAcc.add(r1);
         groupAcc.add(r2);
         groupAcc.add(r3);
         groupAcc.add(r4);
         
        JLabel cardNo=new JLabel("Card Number ");
        cardNo.setFont(new Font("Raleway",Font.BOLD,22));
        cardNo.setBounds(100,300,200,30);
        add(cardNo);
        
        JLabel cnum=new JLabel("XXXX-XXXX-XXXX-0786 ");
        cnum.setFont(new Font("Raleway",Font.BOLD,22));
        cnum.setBounds(330,300,300,30);
        add(cnum);
        
        JLabel cardDetails=new JLabel("Your 16 digit card number");
        cardDetails.setFont(new Font("Raleway",Font.BOLD,12));
        cardDetails.setBounds(100,330,300,20);
        add(cardDetails);
        
        JLabel pin=new JLabel("PIN :  ");
        pin.setFont(new Font("Raleway",Font.BOLD,22));
        pin.setBounds(100,370,300,30);
        add(pin);
        
         JLabel demoPin=new JLabel("XXXX ");
        demoPin.setFont(new Font("Raleway",Font.BOLD,22));
        demoPin.setBounds(330,370,300,30);
        add(demoPin);
        
        JLabel pinDetails=new JLabel("Your 4 digit pin code");
        pinDetails.setFont(new Font("Raleway",Font.BOLD,12));
        pinDetails.setBounds(100,400,300,12);
        add(pinDetails);
        
        JLabel servicer=new JLabel("Services Required :  ");
        servicer.setFont(new Font("Raleway",Font.BOLD,22));
        servicer.setBounds(100,450,300,30);
        add(servicer);
        
        c1=new JCheckBox("ATM CARD");
        c1.setBackground(Color.white);
        c1.setFont(new Font("Raleway",Font.BOLD,16));
        c1.setBounds(100,500,200,30);
        add(c1);
        
        c2=new JCheckBox("Internet Banking");
        c2.setBackground(Color.white);
        c2.setFont(new Font("Raleway",Font.BOLD,16));
        c2.setBounds(350 ,500,200,30);
        add(c2);
        
        c3=new JCheckBox("Mobile Banking");
        c3.setBackground(Color.white);
        c3.setFont(new Font("Raleway",Font.BOLD,16));
        c3.setBounds(100,550,200,30);
        add(c3);
        
        c4=new JCheckBox("Email & SMS Alerts");
        c4.setBackground(Color.white);
        c4.setFont(new Font("Raleway",Font.BOLD,16));
        c4.setBounds(350,550,200,30);
        add(c4);
        
        c5=new JCheckBox("Cheque Book");
        c5.setBackground(Color.white);
        c5.setFont(new Font("Raleway",Font.BOLD,16));
        c5.setBounds(100,600,200,30);
        add(c5);
        
        c6=new JCheckBox("E-Statement");
        c6.setBackground(Color.white);
        c6.setFont(new Font("Raleway",Font.BOLD,16));
        c6.setBounds(350,600,200,30);
        add(c6);
        
        c7=new JCheckBox("I hereby decleares tat the above entered details are correct to the best of my knownledge ");
        c7.setBackground(Color.white);
        c7.setFont(new Font("Raleway",Font.BOLD,12));
        c7.setBounds(100,680,600,30);
        add(c7);
                
        submit=new JButton("Submit");
        submit.setBackground(Color.black);
        submit.setForeground(Color.white);
        submit.setBounds(250,720,100,30);
        submit.setFont(new Font("Raleway",Font.BOLD,14));
        submit.addActionListener(this);
        add(submit);
        
        cancel=new JButton("Cancel");
        cancel.setBackground(Color.black);
        cancel.setForeground(Color.white);
        cancel.setBounds(380,720,100,30);
        cancel.setFont(new Font("Raleway",Font.BOLD,14));
        cancel.addActionListener(this);
        add(cancel);
         
        getContentPane().setBackground(Color.white);
        setSize(850,820);
        setLocation(350,0);
//        setBackground(Color.white);
        setVisible(true);
        
        
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==submit){
            String accountType=null;
            if(r1.isSelected()){
                accountType="SAving Account";
            }else if(r2.isSelected()){
                accountType="Fixed Deposite Account";
            }else if(r3.isSelected()){
                accountType="Recurring Deposite Account";
            }else if(r4.isSelected()){
                accountType="Current Account";
            }
            
            Random random=new Random();
            String cardnumber=""+Math.abs((random.nextLong()%90000000L) + 5040936000000000L);
            
            String pinNumber="" + Math.abs((random.nextLong()%9000L)+1000L);
            
//            String facility="";
//            if(c1.isSelected()){
//                facility+=" ATM CARD ";
//            }else if(c2.isSelected()){
//                facility+=" Internet Banking ";
//            }else if(c3.isSelected()){
//                facility+=" Mobile Banking ";
//            }else if(c4.isSelected()){
//                facility+=" Email & SMS Alerts";
//            }else if(c5.isSelected()){
//                facility+=" Cheque Book ";
//            }else if(c6.isSelected()){
//                facility+=" E-Statement ";
//            }
            ArrayList<String> facilities = new ArrayList<>();

            if (c1.isSelected()) facilities.add("ATM CARD");
            if (c2.isSelected()) facilities.add("Internet Banking");
            if (c3.isSelected()) facilities.add("Mobile Banking");
            if (c4.isSelected()) facilities.add("Email & SMS Alerts");
            if (c5.isSelected()) facilities.add("Cheque Book");
            if (c6.isSelected()) facilities.add("E-Statement");

            String facility = String.join(", ", facilities);
            
            
            if(accountType.equals("")){
                JOptionPane.showMessageDialog(null,"AccountType is required!");

            }
            if(c7.isSelected()){
                try{
                         Conn con=new Conn();
                         String query="Insert into signupThree values('" +formno+"' , '" +accountType+"', '" +cardnumber+"' , '" +pinNumber+"' , '" +facility+"')";
                         String query1="Insert into login values('" +formno+"', '" +cardnumber+"' , '" +pinNumber+"')";
                         con.s.executeUpdate(query);
                         con.s.executeUpdate(query1);

                        JOptionPane.showMessageDialog(null, "Data Stored Successfully!");
                        JOptionPane.showMessageDialog(null,"Card number: "+cardnumber+"\nPin Number: "+pinNumber+" ");
                         
                        setVisible(false);//extra 2 line
                         new Deposit(pinNumber).setVisible(true);

                }catch(Exception e){
                     System.out.println(e);
                 }    
            }else{
                JOptionPane.showMessageDialog(null,"Accpect the term & condition");
            }
                
            
        }else if(ae.getSource()==cancel){
            setVisible(false);//extra 2 line
            new Login().setVisible(true);
        }
    }
    public static void main(String[] args) {
        new SignupThree("");
    }
}

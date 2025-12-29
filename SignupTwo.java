
package bank.management.system;

import com.toedter.calendar.JDateChooser;
import java.awt.*;

import javax.swing.*;
import java.util.*;
//import javax.swing.plaf.basic.BasicArrowButton;
import java.awt.event.*;

public class SignupTwo extends JFrame implements ActionListener {
//    long random;
    JTextField panNo,addhar;
    JRadioButton seniorButtomYes,seniorButtomNo,ExistingAccY,ExistingAccN;
    JButton next;
    JDateChooser dateChooser;
    JComboBox religion,cast,educa,money,occupation   ;
    String formno;
    
    SignupTwo(String formno){
        
        this.formno=formno;
        
        setLayout(null);
        setTitle("NEW ACCOUNT APPLICATION FORM - Page : 2");

        
        JLabel additionalDetial=new JLabel("Page 2: Additional Details");
        additionalDetial.setBounds(290,80,400,30);
        additionalDetial.setFont(new Font("Raleway",Font.BOLD,22));
        add(additionalDetial);
        
        JLabel name=new JLabel("Religion : ");
        name.setBounds(100,140,100,30);
        name.setFont(new Font("Raleway",Font.BOLD,20));
        add(name);
        
        String valRegilion[]={ "Hindu","Muslim","Sikh","Christain","Other" } ;
        religion=new JComboBox(valRegilion );
        religion.setBounds(300,140,400,30);
        religion.setBackground(Color.white);
        add(religion);
        
        
        
        
        
        
        JLabel fname=new JLabel("Category : ");
        fname.setBounds(100,190,200,30);
        fname.setFont(new Font("Raleway",Font.BOLD,20));
        add(fname);
        
        String valCatergorgies[]={"General","OBC","SC","ST","Others"};
        cast=new JComboBox(valCatergorgies );
        cast.setBounds(300,190,400,30);
        cast.setBackground(Color.white);
        add(cast);
       
        
        JLabel dob=new JLabel("Income: ");
        dob.setBounds(100,240,200,30);
        dob.setFont(new Font("Raleway",Font.BOLD,20));
        add(dob);
        //dob
         String valIncome[]={"NULL","< 1,50,000","<2,50,000","<5,00,000","< 10,00,000"};
        money=new JComboBox(valIncome );
        money.setBounds(300,240,400,30);
        money.setBackground(Color.white);
        add(money);
        
//        dateChooser=new JDateChooser();
//        dateChooser.setBounds(300,240,400,30);
//        dateChooser.setForeground(Color.red);
//        add(dateChooser);
        
        JLabel edu=new JLabel("Educational : ");
        edu.setBounds(100,290,200,30);
        edu.setFont(new Font("Raleway",Font.BOLD,20));
        add(edu);
        //radio gender
         String valEdu[]={"Non-Graduation","Graduatated","Post-Graduation","Doctrate","Others"};
        educa=new JComboBox(valEdu );
        educa.setBounds(300,290,400,30);
        educa.setBackground(Color.white);
        add(educa);
        
       
        
        
        
        JLabel marital=new JLabel("Occupation: ");
        marital.setBounds(100,340,200,30);
        marital.setFont(new Font("Raleway",Font.BOLD,20));
        add(marital);
        
         String ValOccu[]={"Salaried","Self-Empployed","Bussiness","Student","Retired","Others"};
        occupation=new JComboBox(ValOccu );
        occupation.setBounds(300,340,400,30);
        occupation.setBackground(Color.white);
        add(occupation);
        
        

        JLabel pan=new JLabel("Pan Number : ");
        pan.setBounds(100,390,200,30);
        pan.setFont(new Font("Raleway",Font.BOLD,20));
        add(pan);
        //email text
        panNo =new JTextField();
        panNo.setBounds(300,390,400,30);
        panNo.setFont(new Font("Raleway",Font.BOLD,20));
        add(panNo);
        
        JLabel address=new JLabel("Addhar Number : ");
        address.setBounds(100,440,200,30);
        address.setFont(new Font("Raleway",Font.BOLD,20));
        add(address);
        //address text
        addhar =new JTextField();
        addhar.setBounds(300,440,400,30);
        addhar.setFont(new Font("Raleway",Font.BOLD,20));
        add(addhar);
        
        JLabel city=new JLabel("Senior Citizen : ");
        city.setBounds(100,490,200,30);
        city.setFont(new Font("Raleway",Font.BOLD,20));
        add(city);
        
        //Radio Senior
        
        seniorButtomYes=new JRadioButton("Yes") ;
        seniorButtomYes.setBackground(Color.white);
        seniorButtomYes.setBounds(300,490,100,30);
        seniorButtomYes.setFont(new Font("Raleway",Font.BOLD,20));
        add(seniorButtomYes);
        
        seniorButtomNo=new JRadioButton("No") ;
        seniorButtomNo.setBackground(Color.white);
        seniorButtomNo.setBounds(450,490,100,30);
        seniorButtomNo.setFont(new Font("Raleway",Font.BOLD,20));
        add(seniorButtomNo);
        
        //Group unique
        ButtonGroup YesNo =new ButtonGroup();
        YesNo.add(seniorButtomYes);
        YesNo.add(seniorButtomNo);
        
        
        
        
        JLabel pinCode=new JLabel("Existing Account : ");
        pinCode.setBounds(100,540,200,30);
        pinCode.setFont(new Font("Raleway",Font.BOLD,20));
        add(pinCode);
        //pin text
        ExistingAccY=new JRadioButton("Yes") ;
        ExistingAccY.setBackground(Color.white);
        ExistingAccY.setBounds(300,540,100,30);
        ExistingAccY.setFont(new Font("Raleway",Font.BOLD,20));
        add(ExistingAccY);
        
        ExistingAccN=new JRadioButton("No") ;
        ExistingAccN.setBackground(Color.white);
        ExistingAccN.setBounds(450,540,100,30);
        ExistingAccN.setFont(new Font("Raleway",Font.BOLD,20));
        add(ExistingAccN);
        
        //Group unique
        ButtonGroup AccYesNo =new ButtonGroup();
        AccYesNo.add(ExistingAccY);
        AccYesNo.add(ExistingAccN);
        
        
        next=new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.white);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBounds(620,660,80,30);
        next.addActionListener(this);
        add(next);
        
        
        
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
    }
    
    
    
    public static void main(String[] args) {
        new SignupTwo("");
        
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
//        String formno ="" + random;//long
        
        String sreligion= (String)religion.getSelectedItem();
        
        String scast=(String)cast.getSelectedItem();
        
         String income=(String)money.getSelectedItem();
         String seducation=(String)educa.getSelectedItem();
         String soccupation=(String)occupation.getSelectedItem();
        
      
        String seniorCitizen=null;
        if(seniorButtomYes.isSelected()){
            seniorCitizen="Yes"; 
        }else if(seniorButtomNo.isSelected()){
            seniorCitizen="No";
        }
        
        
        String ExistingAccount=null;
        if(ExistingAccY.isSelected()){
            ExistingAccount="Yes";
        }else if(ExistingAccN.isSelected()){
            ExistingAccount="No";
            
        }
        
        String span=panNo.getText();
        String saddhar=addhar.getText();
        
        
        try{
            Conn  c=new Conn();
            String query="insert into signupTwo values('"+formno+"','"+sreligion+"','"+scast+"','"+income+"','"+seducation+"','"+soccupation+"','"+span+"','"+saddhar+"','"+seniorCitizen+"','"+ExistingAccount+"')";
            c.s.executeUpdate(query);
            JOptionPane.showMessageDialog(null, "Data Stored Successfully!");
            setVisible(false);//extra 2 line
            new SignupThree(formno).setVisible(true);
            
        }catch(Exception e){
            System.out.println("error : "+e);
        }
            
        
        
        
        
        
    }
}


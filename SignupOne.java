
package bank.management.system;

import com.toedter.calendar.JDateChooser;
import java.awt.*;

import javax.swing.*;
import java.util.*;
//import javax.swing.plaf.basic.BasicArrowButton;
import java.awt.event.*;

public class SignupOne extends JFrame implements ActionListener {
    long random;
    JTextField nameText,fnameText,emailText,pinText,cityText,stateText,addText;
    JRadioButton male,female,other,marriage,unmarriage,divorce;
    JButton next;
    JDateChooser dateChooser;
//    JLabel formNo;

    
    SignupOne(){
        Random ran=new Random();
        random=Math.abs((ran.nextLong() %9000L)+1000L);
        
        
        JLabel formNo=new JLabel("APPLICATION FORM NO. "+ random);
        formNo.setBounds(140,20,600,40);
        formNo.setFont(new Font("Raleway",Font.BOLD,38));
        add(formNo);
        //text
         
        
        JLabel personalDetail=new JLabel("Page 1: Personal Details");
        personalDetail.setBounds(290,80,400,30);
        personalDetail.setFont(new Font("Raleway",Font.BOLD,22));
        add(personalDetail);
        
        JLabel name=new JLabel("Name : ");
        name.setBounds(100,140,100,30);
        name.setFont(new Font("Raleway",Font.BOLD,20));
        add(name);
        //text name
        nameText =new JTextField();
        nameText.setBounds(300,140,400,30);
        nameText.setFont(new Font("Raleway",Font.BOLD,20));
        add(nameText);
        
        JLabel fname=new JLabel("Father Name : ");
        fname.setBounds(100,190,200,30);
        fname.setFont(new Font("Raleway",Font.BOLD,20));
        add(fname);
        //text fname
        fnameText =new JTextField();
        fnameText.setBounds(300,190,400,30);
        fnameText.setFont(new Font("Raleway",Font.BOLD,20));
        add(fnameText);
        
        JLabel dob=new JLabel("Date of Birth : ");
        dob.setBounds(100,240,200,30);
        dob.setFont(new Font("Raleway",Font.BOLD,20));
        add(dob);
        //dob
        dateChooser=new JDateChooser();
        dateChooser.setBounds(300,240,400,30);
        dateChooser.setForeground(Color.red);
        add(dateChooser);
        
        JLabel gender=new JLabel("Gender : ");
        gender.setBounds(100,290,200,30);
        gender.setFont(new Font("Raleway",Font.BOLD,20));
        add(gender);
        //radio gender
        male =new JRadioButton("Male");
        male.setBounds(300,290,60,30);
        male.setBackground(Color.white);
        add(male);
        
        female =new JRadioButton("Female");
        female.setBounds(440,290,120,30);
        female.setBackground(Color.white);
        add(female);
        
        other =new JRadioButton("Other");
        other.setBounds(580,290,120,30);
        other.setBackground(Color.white);
        add(other);
        
        //groupin gradio to choose only one
        ButtonGroup genderGroup=new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        genderGroup.add(other);
        
        
        
        JLabel marital=new JLabel("Marital Status : ");
        marital.setBounds(100,340,200,30);
        marital.setFont(new Font("Raleway",Font.BOLD,20));
        add(marital);
        //radio marraige
        marriage =new JRadioButton("Maaried");
        marriage.setBounds(300,340,120,30);
        marriage.setBackground(Color.white);
        add(marriage);
        
        unmarriage =new JRadioButton("UnMarried");
        unmarriage.setBounds(450,340,120,30);
        unmarriage.setBackground(Color.white);
        add(unmarriage);
        
        divorce =new JRadioButton("Divorce");
        divorce.setBounds(580,340,120,30);
        divorce.setBackground(Color.white);
        add(divorce);
        
        //Grouping maritial status one
        ButtonGroup maritialGroup=new ButtonGroup();
        maritialGroup.add(marriage);
        maritialGroup.add(unmarriage);
        maritialGroup.add(divorce);
        
        JLabel email=new JLabel("Email id : ");
        email.setBounds(100,390,200,30);
        email.setFont(new Font("Raleway",Font.BOLD,20));
        add(email);
        //email text
        emailText =new JTextField();
        emailText.setBounds(300,390,400,30);
        emailText.setFont(new Font("Raleway",Font.BOLD,20));
        add(emailText);
        
        JLabel address=new JLabel("Address : ");
        address.setBounds(100,440,200,30);
        address.setFont(new Font("Raleway",Font.BOLD,20));
        add(address);
        //address text
        addText =new JTextField();
        addText.setBounds(300,440,400,30);
        addText.setFont(new Font("Raleway",Font.BOLD,20));
        add(addText);
        
        JLabel city=new JLabel("City : ");
        city.setBounds(100,490,200,30);
        city.setFont(new Font("Raleway",Font.BOLD,20));
        add(city);
        //text city
        cityText =new JTextField();
        cityText.setBounds(300,490,400,30);
        cityText.setFont(new Font("Raleway",Font.BOLD,20));
        add(cityText);
        
        JLabel pinCode=new JLabel("Zip Code : ");
        pinCode.setBounds(100,540,200,30);
        pinCode.setFont(new Font("Raleway",Font.BOLD,20));
        add(pinCode);
        //pin text
        pinText =new JTextField();
        pinText.setBounds(300,540,400,30);
        pinText.setFont(new Font("Raleway",Font.BOLD,20));
        add(pinText);
        
        JLabel state=new JLabel("State Name : ");
        state.setBounds(100,590,200,30);
        state.setFont(new Font("Raleway",Font.BOLD,20));
        add(state);
//        state text
        stateText =new JTextField();
        stateText.setBounds(300,590,400,30);
        stateText.setFont(new Font("Raleway",Font.BOLD,20));
        add(stateText);
        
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
        new SignupOne();
        
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        String formno ="" + random;//long
        String name=nameText.getText();
        String fname=fnameText.getText();
        String dob=((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String gender=null;
        if(male.isSelected()){
            gender="Male";
            
        }else if(female.isSelected()){
            gender="Female";
        }else if(other.isSelected()){
            gender="Trans";
            
        }
        
        String email=emailText.getText();
        
        String maritial=null;
        if(marriage.isSelected()){
            maritial="Married";
        }else if(unmarriage.isSelected()){
            maritial="Unmarriage";
            
        }else if(divorce.isSelected()){
            maritial="Divorce";
        }
        
        String address=addText.getText();
        String city=cityText.getText();
        String state=stateText.getText();
        String pincode=pinText.getText();
        
        try{
            if(name.equals("")){
                JOptionPane.showMessageDialog(null,"Name is required");
            }else{
                Conn  c=new Conn();
                String query="insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+maritial+"','"+address+"','"+city+"','"+pincode+"','"+state+"')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Data Stored Successfully!");
                //this below one will hide signupone page on clicking next and make visible signuptwo page as we call constructor of that class
                setVisible(false);
                new SignupTwo(formno).setVisible(true);
                
            }
        }catch(Exception e){
            System.out.println("error : "+e);
        }
            
        
        
        
        
        
    }
}


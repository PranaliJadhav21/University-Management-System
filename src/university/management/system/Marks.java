package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class Marks extends JFrame implements ActionListener {
    
    String rollno;
    JButton cancel;
    
    Marks(String rollno) {
        this.rollno = rollno;
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("Savitribai Phule University");
        heading.setBounds(93, 15, 400, 50);
        heading.setFont(new Font("Tahoma", Font.BOLD, 22));
        add(heading);
        
        JLabel subheading = new JLabel("Result of Examination 2026");
        subheading.setBounds(114, 67, 400, 20);
        subheading.setFont(new Font("Tahoma", Font.BOLD, 17));
        add(subheading);
        
        JLabel lblrollno = new JLabel("Roll Number " + rollno);
        lblrollno.setBounds(60, 110, 400, 20);
        lblrollno.setFont(new Font("Tahoma", Font.PLAIN, 17));
        add(lblrollno);
        
        JLabel lblsemester = new JLabel();
        lblsemester.setBounds(60, 140, 400, 20);
        lblsemester.setFont(new Font("Tahoma", Font.PLAIN, 17));
        add(lblsemester);
        
        JLabel sub1 = new JLabel();
        sub1.setBounds(60, 200, 400, 20);
        sub1.setFont(new Font("Tahoma", Font.PLAIN, 17));
        add(sub1);
        
        JLabel sub2 = new JLabel();
        sub2.setBounds(60, 230, 400, 20);
        sub2.setFont(new Font("Tahoma", Font.PLAIN, 17));
        add(sub2);
        
        JLabel sub3 = new JLabel();
        sub3.setBounds(60, 260, 400, 20);
        sub3.setFont(new Font("Tahoma", Font.PLAIN, 17));
        add(sub3);
        
        JLabel sub4 = new JLabel();
        sub4.setBounds(60, 290, 400, 20);
        sub4.setFont(new Font("Tahoma", Font.PLAIN, 17));
        add(sub4);
        
        JLabel sub5 = new JLabel();
        sub5.setBounds(60, 320, 400, 20);
        sub5.setFont(new Font("Tahoma", Font.PLAIN, 17));
        add(sub5);
        
        JLabel sub6 = new JLabel();
        sub6.setBounds(60, 350, 400, 20);
        sub6.setFont(new Font("Tahoma", Font.PLAIN, 17));
        add(sub6);
        
        try {
            Conn c = new Conn();
            
            ResultSet rs1 = c.s.executeQuery("select * from subject where rollno = '"+rollno+"'");
            while(rs1.next()) {
                sub1.setText(rs1.getString("subject1"));
                sub2.setText(rs1.getString("subject2"));
                sub3.setText(rs1.getString("subject3"));
                sub4.setText(rs1.getString("subject4"));
                sub5.setText(rs1.getString("subject5"));
                sub6.setText(rs1.getString("subject6"));
            }
            
            ResultSet rs2 = c.s.executeQuery("select * from marks where rollno = '"+rollno+"'");
            while(rs2.next()) {
                sub1.setText(sub1.getText() + " ------------ " + rs2.getString("marks1"));
                sub2.setText(sub2.getText() + " ------------ " + rs2.getString("marks2"));
                sub3.setText(sub3.getText() + " ------------ " + rs2.getString("marks3"));
                sub4.setText(sub4.getText() + " ------------ " + rs2.getString("marks4"));
                sub5.setText(sub5.getText() + " ------------ " + rs2.getString("marks5"));
                sub6.setText(sub6.getText() + " ------------ " + rs2.getString("marks6"));
                lblsemester.setText("Semester " + rs2.getString("semester"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        cancel = new JButton("Back");
        cancel.setBounds(195, 450, 100, 30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(cancel);
        
        setSize(500, 600);
        setLocation(370, 50);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == cancel) {
            setVisible(false);
        }
    }
    
    public static void main(String[] args) {
        new Marks("");
    }
    
}

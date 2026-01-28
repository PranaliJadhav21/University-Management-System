package university.management.system;

import javax.swing.*;
import java.awt.*;

public class About extends JFrame {
    
    About() {
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/about.jpg"));
        Image i2 = i1.getImage().getScaledInstance(300, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(350, 20, 300, 200);
        add(image);
        
        JLabel heading = new JLabel("<html>University<br/>Management System</html>");
        heading.setBounds(70, 20, 290, 130);
        heading.setFont(new Font("Tahoma", Font.BOLD, 28));
        add(heading);
        
        JLabel name = new JLabel("Developed By: Pranali Jadhav");
        name.setBounds(70, 250, 550, 40);
        name.setFont(new Font("Tahoma", Font.BOLD, 30));
        add(name);
        
        JLabel rollno = new JLabel("Roll number: 15337436");
        rollno.setBounds(70, 310, 550, 40);
        rollno.setFont(new Font("Tahoma", Font.PLAIN, 30));
        add(rollno);
        
        JLabel contact = new JLabel("Contact: pranalijadhav@gmail.com");
        contact.setBounds(70, 368, 550, 40);
        contact.setFont(new Font("Tahoma", Font.PLAIN, 20));
        add(contact);
        
        setSize(700, 500);
        setLocation(280, 100);
        setVisible(true);       
    }
    
    public static void main(String[] args) {
        new About();
    }
    
}

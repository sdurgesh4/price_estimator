import javax.swing.*;
import java.awt.*;     
import java.awt.event.*;

class Myframe extends JFrame implements ActionListener{
    
    Container c;
    JLabel label1,label2;
    JTextField user;
    JPasswordField pass;
    JButton btn;
    
    Myframe(){
        setTitle("LOGIN FORM");
        
        setSize(400,400);
        setLocation(100,100);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        
    c=getContentPane();
    c.setLayout(null);
    
    label1 = new JLabel("USERNAME");
    label2 = new JLabel("PASSWORD");
    
    label1.setBounds(10, 50, 100, 20);
    label2.setBounds(10, 100, 100, 20);
    
    c.add(label1);
    c.add(label2);
    
    user = new JTextField();
    user.setBounds(120,50,120,20);
    c.add(user);
    
    pass = new JPasswordField();
    pass.setBounds(120, 100, 120, 20);
    c.add(pass);
    
    btn = new JButton("LOGIN");
    btn.setBounds(100, 150, 100, 20);
    c.add(btn);
    btn.addActionListener(this);
    
    setVisible(true);
    }
    public void actionPerformed(ActionEvent e){
    
        System.out.println("USERNAME = "+user.getText());
        System.out.println("PASSWORD = "+pass.getText());
    }
    
}
          
public class LoginForm {
    
    public static void main(String[] args) {
        Myframe frame = new Myframe();
    }
}

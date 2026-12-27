package Hotel.Management.System;
import java.lang.String;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener{
    JTextField textField1;
    JPasswordField passwordField1;
    JButton b1,b2,b3;
    Login(){
        JLabel label1 = new JLabel("Username");
        label1.setBounds(70,55,100,30);
        label1.setFont(new Font("Tahoma", Font.BOLD,16));
        label1.setForeground(Color.WHITE);
        add(label1);
        JLabel label2 = new JLabel("Password");
        label2.setBounds(70,90,100,30);
        label2.setFont(new Font("Tahoma", Font.BOLD,16));
        label2.setForeground(Color.WHITE);
        add(label2);
        textField1 = new JTextField();
        textField1.setBounds(170,55,150,30);
        textField1.setFont(new Font("Tahoma", Font.PLAIN,15));
        textField1.setForeground(Color.BLACK);
        textField1.setBackground(Color.lightGray);
        add(textField1);
        passwordField1 = new JPasswordField();
        passwordField1.setBounds(170,90,150,30);
        passwordField1.setFont(new Font("Tahoma", Font.PLAIN,15));
        passwordField1.setForeground(Color.BLACK);
        passwordField1.setBackground(Color.lightGray);
        add(passwordField1);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/login.gif"));
        Image i1 = imageIcon.getImage().getScaledInstance(255, 300, Image.SCALE_DEFAULT);
        JLabel label3 = new JLabel(imageIcon);
        label3.setBounds(318,-30,255,300);
        add(label3);

        b1 = new JButton("Login");
        b1.setBounds(130,140,90,35);
        b1.setFont(new Font("serif", Font.BOLD,15));
        b1.setBackground(Color.WHITE);
        b1.setForeground(Color.BLACK);
        b1.addActionListener(this);
        add(b1);


        b2 = new JButton("Cancel");
        b2.setBounds(175,190,90,35);
        b2.setFont(new Font("serif", Font.BOLD,15));
        b2.setBackground(Color.WHITE);
        b2.setForeground(Color.BLACK);
        b2.addActionListener(this);
        add(b2);

        b3 = new JButton("Sign Up");
        b3.setBounds(220, 140, 90, 35);
        b3.setFont(new Font("serif", Font.BOLD, 15));
        b3.setBackground(Color.WHITE);
        b3.setForeground(Color.BLACK);
        b3.addActionListener(this);
        add(b3);

        getContentPane().setBackground(new Color(3,45,48));
        setLayout(null);
        setLocation(400,270);
        setSize(600,300);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            try {
                con c = new con();
                String user = textField1.getText();
                String pass = passwordField1.getText();

                String q = "select * from login where username ='" + user + "' and password = '" + pass + "'";
                ResultSet resultSet = c.statement.executeQuery(q);
                if (resultSet.next()) {
                    new Dashboard();
                    setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Wrong username or password");
                }
            } catch (Exception E) {
                E.printStackTrace();
            }

        } else if (e.getSource() == b2) {
            System.exit(1);
        } else if (e.getSource() == b3) {
            new SignUp();
        }

    }

    public static void main(String[] args) {
        new Login();
    }
}

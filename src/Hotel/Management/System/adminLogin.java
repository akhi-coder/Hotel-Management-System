package Hotel.Management.System;
import java.lang.String;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class adminLogin extends JFrame implements ActionListener {
    JTextField textField1;
    JPasswordField passwordField1;
    JButton b1,b2;
    adminLogin(){
        JLabel label1 = new JLabel("Admin");
        label1.setBounds(65,58,100,35);
        label1.setFont(new Font("Tahoma", Font.BOLD,16));
        label1.setForeground(Color.WHITE);
        add(label1);
        JLabel label2 = new JLabel("Password");
        label2.setBounds(65,100,100,35);
        label2.setFont(new Font("Tahoma", Font.BOLD,16));
        label2.setForeground(Color.WHITE);
        add(label2);
        textField1 = new JTextField();
        textField1.setBounds(160,55,170,36);
        textField1.setFont(new Font("Tahoma", Font.PLAIN,15));
        textField1.setForeground(Color.BLACK);
        textField1.setBackground(Color.lightGray);
        add(textField1);
        passwordField1 = new JPasswordField();
        passwordField1.setBounds(160,100,170,36);
        passwordField1.setFont(new Font("Tahoma", Font.PLAIN,15));
        passwordField1.setForeground(Color.BLACK);
        passwordField1.setBackground(Color.lightGray);
        add(passwordField1);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/login.gif"));
        Image i1 = imageIcon.getImage().getScaledInstance(245, 290, Image.SCALE_DEFAULT);
        JLabel label3 = new JLabel(imageIcon);
        label3.setBounds(328,-30,245,290);
        add(label3);

        b1 = new JButton("Login");
        b1.setBounds(130,160,90,35);
        b1.setFont(new Font("serif", Font.BOLD,15));
        b1.setBackground(Color.BLACK);
        b1.setOpaque(true);
        b1.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        add(b1);

        b2 = new JButton("Cancel");
        b2.setBounds(230,160,90,35);
        b2.setFont(new Font("serif", Font.BOLD,15));
        b2.setBackground(Color.BLACK);
        b2.setOpaque(true);
        b2.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        add(b2);

        getContentPane().setBackground(new Color(3,45,48));
        setLayout(null);
        setLocation(400,270);
        setSize(600,300);
        setVisible(true);
        }
        public void actionPerformed(ActionEvent e){
        if(e.getSource()==b1) {
            try {
                con c = new con();
                String admin = textField1.getText();
                String pass = passwordField1.getText();

                String q = "select * from admin_login where admin ='" + admin + "' and password = '" + pass + "'";
                ResultSet resultSet = c.statement.executeQuery(q);
                if (resultSet.next()) {
                    new admin();
                    setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Wrong Username or Password");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }

        }
        else if(e.getSource()==b2) {
            new Dashboard();
            setVisible(false);
        }

    }

    static void main(String[] args) {
        new adminLogin();
    }
}

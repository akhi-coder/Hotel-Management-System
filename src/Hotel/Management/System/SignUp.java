
package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SignUp extends JFrame implements ActionListener {

    JTextField username;
    JPasswordField password;
    JButton register, cancel;

    SignUp() {

        JLabel title = new JLabel("USER REGISTRATION");
        title.setBounds(90, 20, 300, 30);
        title.setFont(new Font("Tahoma", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        add(title);

        JLabel l1 = new JLabel("Username");
        l1.setBounds(50, 80, 100, 30);
        l1.setForeground(Color.WHITE);
        add(l1);

        username = new JTextField();
        username.setBounds(160, 80, 180, 30);
        add(username);

        JLabel l2 = new JLabel("Password");
        l2.setBounds(50, 130, 100, 30);
        l2.setForeground(Color.WHITE);
        add(l2);

        password = new JPasswordField();
        password.setBounds(160, 130, 180, 30);
        add(password);

        register = new JButton("Register");
        register.setBounds(80, 200, 110, 35);
        register.addActionListener(this);
        add(register);

        cancel = new JButton("Cancel");
        cancel.setBounds(210, 200, 110, 35);
        cancel.addActionListener(this);
        add(cancel);

        getContentPane().setBackground(new Color(3, 45, 48));

        setLayout(null);
        setSize(420, 320);
        setLocation(500, 300);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == register) {

            String user = username.getText().trim();
            String pass = new String(password.getPassword());

            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Please enter username and password"
                );
                return;
            }

            try {

                con c = new con();

                String check = "SELECT username FROM login WHERE username = ?";

                PreparedStatement ps = c.connection.prepareStatement(check);
                ps.setString(1, user);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    JOptionPane.showMessageDialog(
                            this, "Username already exists!"
                    );

                } else {

                    String query = "INSERT INTO login(username, password) VALUES (?, ?)";

                    PreparedStatement ps2 =
                            c.connection.prepareStatement(query);

                    ps2.setString(1, user);
                    ps2.setString(2, pass);

                    ps2.executeUpdate();

                    JOptionPane.showMessageDialog(
                            this, "Registration Successful!"
                    );

                    dispose();
                }

                rs.close();
                ps.close();

            } catch (Exception ex) {
                ex.printStackTrace();

                JOptionPane.showMessageDialog(
                        this, "Database Error: " + ex.getMessage()
                );
            }
        }

        else if (e.getSource() == cancel) {
            dispose();
        }
    }
}


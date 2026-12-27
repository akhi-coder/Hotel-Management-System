package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class admin extends JFrame implements ActionListener {
    JButton add_Employee,add_Room,add_Drivers,logout,back;
    admin(){
        add_Employee = new JButton("ADD EMPLOYEE");
        add_Employee.setBounds(250,230,200,40);
        add_Employee.setBackground(Color.WHITE);
        add_Employee.setForeground(Color.BLACK);
        add_Employee.setFont(new Font("Tahoma",Font.BOLD,15));
        add_Employee.addActionListener(this);
        add(add_Employee);

        add_Room = new JButton("ADD ROOM");
        add_Room.setBounds(250,380,200,40);
        add_Room.setBackground(Color.WHITE);
        add_Room.setForeground(Color.BLACK);
        add_Room.setFont(new Font("Tahoma",Font.BOLD,15));
        add_Room.addActionListener(this);
        add(add_Room);

        add_Drivers = new JButton("ADD DRIVERS");
        add_Drivers.setBounds(250,530,200,40);
        add_Drivers.setBackground(Color.WHITE);
        add_Drivers.setForeground(Color.BLACK);
        add_Drivers.setFont(new Font("Tahoma",Font.BOLD,15));
        add_Drivers.addActionListener(this);
        add(add_Drivers);

        logout = new JButton("Logout");
        logout.setBounds(10,750,105,40);
        logout.setBackground(Color.BLACK);
        logout.setForeground(Color.WHITE);
        logout.setFont(new Font("Tahoma",Font.BOLD,15));
        logout.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        logout.setOpaque(true);
        logout.setBorderPainted(true);
        logout.setFocusPainted(false);
        logout.addActionListener(this);
        add(logout);

        back = new JButton("Back");
        back.setBounds(120,750,105,40);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma",Font.BOLD,15));
        back.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        back.setOpaque(true);
        back.setBorderPainted(true);
        back.setFocusPainted(false);
        back.addActionListener(this);
        add(back);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/employees.png"));
        Image image = img.getImage().getScaledInstance(120,120,Image.SCALE_DEFAULT);
        ImageIcon imageIcon = new ImageIcon(image);
        JLabel label = new JLabel(imageIcon);
        label.setBounds(70,180,120,120);
        add(label);

        ImageIcon img1 = new ImageIcon(ClassLoader.getSystemResource("icon/room.png"));
        Image image1 = img1.getImage().getScaledInstance(120,120,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image1);
        JLabel label1 = new JLabel(imageIcon1);
        label1.setBounds(70,340,120,120);
        add(label1);

        ImageIcon img2 = new ImageIcon(ClassLoader.getSystemResource("icon/driver.png"));
        Image image2 = img2.getImage().getScaledInstance(120,120,Image.SCALE_DEFAULT);
        ImageIcon imageIcon2 = new ImageIcon(image2);
        JLabel label2 = new JLabel(imageIcon2);
        label2.setBounds(70,500,120,120);
        add(label2);

        ImageIcon img3 = new ImageIcon(ClassLoader.getSystemResource("icon/login.gif"));
        Image image3 = img3.getImage().getScaledInstance(600,600,Image.SCALE_DEFAULT);
        ImageIcon imageIcon3 = new ImageIcon(image3);
        JLabel label3 = new JLabel(imageIcon3);
        label3.setBounds(800,100,600,600);
        add(label3);

        getContentPane().setBackground(new Color(3,45,48));
        setLayout(null);
        setSize(1950,1090);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==add_Employee){
             new AddEmployee();
        }
        else if(e.getSource()==add_Room){
             new AddRoom();
        }
        else if(e.getSource()==add_Drivers){
            new addDriver();
        }
        else if(e.getSource()==logout){
            System.exit(1);
        }
        else if(e.getSource()==back){
            new Dashboard();
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new admin();
    }
}

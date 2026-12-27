package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame  implements ActionListener{
    JButton add,rec;
    Dashboard() {
        super("HOTEL MANAGEMENT SYSTEM");

        rec = new JButton("RECEPTION");
        rec.setBounds(425,510,140,30);
        rec.setFont(new Font("Tahoma",Font.BOLD,15));
        rec.setBackground(new Color(255,98,0));
        rec.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        rec.setOpaque(true);
        rec.setBorderPainted(true);
        rec.setFocusPainted(false);
        rec.setForeground(Color.BLACK);
        rec.addActionListener(this);
        add(rec);

        add = new JButton("ADMIN");
        add.setBounds(880,510,140,30);
        add.setFont(new Font("Tahoma",Font.BOLD,15));
        add.setBackground(new Color(255,98,0));
        add.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        add.setOpaque(true);
        add.setBorderPainted(true);
        add.setFocusPainted(false);
        add.setForeground(Color.BLACK);
        add.addActionListener(this);
        add(add);

        ImageIcon imageIcon2 =  new ImageIcon(ClassLoader.getSystemResource("icon/boss.png"));
        Image i2 = imageIcon2.getImage().getScaledInstance(200,195,Image.SCALE_DEFAULT);
        ImageIcon imageIcon21 = new ImageIcon(i2);
        JLabel label1 = new JLabel(imageIcon21);
        label1.setBounds(850,300,200,195);
        add(label1);

        ImageIcon imageIcon3 =  new ImageIcon(ClassLoader.getSystemResource("icon/Reception.png"));
        Image i3 = imageIcon3.getImage().getScaledInstance(200,195,Image.SCALE_DEFAULT);
        ImageIcon imageIcon31 = new ImageIcon(i3);
        JLabel label2 = new JLabel(imageIcon31);
        label2.setBounds(400,300,200,195);
        add(label2);


        ImageIcon imageIcon =  new ImageIcon(ClassLoader.getSystemResource("icon/Dashboard.gif"));
        Image i1 = imageIcon.getImage().getScaledInstance(1950,1090,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(i1);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(0,0,1950,1090);
        add(label);


        setLayout(null);
        setSize(1950,1090);
        setVisible(true);

    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==rec){
            new Reception();
            setVisible(false);
        }
        else if(e.getSource()==add){
            new adminLogin();
        }
    }



    public static void main(String[] args) {
        new Dashboard();

    }
}


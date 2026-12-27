package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.ResultSet;
import java.awt.event.ActionListener;

public class CustomerInfo extends JFrame implements ActionListener {
    JButton b1;
    CustomerInfo(){
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(5,5,890,590);
        panel.setBackground(new Color(3,45,48));
        add(panel);

        JTable table = new JTable();
        table.setBounds(2,50,900,420);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.WHITE);
        panel.add(table);

        JLabel name = new JLabel("Name");
        name.setBounds(6,22,150,24);
        name.setFont(new Font("tahoma",Font.BOLD,15));
        name.setForeground(Color.WHITE);
        panel.add(name);

        JLabel id = new JLabel("ID");
        id.setBounds(116,22,150,24);
        id.setFont(new Font("tahoma",Font.BOLD,15));
        id.setForeground(Color.WHITE);
        panel.add(id);

        JLabel number = new JLabel("ID Number");
        number.setBounds(228,22,150,24);
        number.setFont(new Font("tahoma",Font.BOLD,15));
        number.setForeground(Color.WHITE);
        panel.add(number);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(341,22,150,24);
        gender.setFont(new Font("tahoma",Font.BOLD,15));
        gender.setForeground(Color.WHITE);
        panel.add(gender);

        JLabel country = new JLabel("Country");
        country.setBounds(452,22,150,24);
        country.setFont(new Font("tahoma",Font.BOLD,15));
        country.setForeground(Color.WHITE);
        panel.add(country);

        JLabel room = new JLabel(" Room No.");
        room.setBounds(562,22,150,24);
        room.setFont(new Font("tahoma",Font.BOLD,15));
        room.setForeground(Color.WHITE);
        panel.add(room);

        JLabel CIS = new JLabel("Check-In Time");
        CIS.setBounds(676,22,150,24);
        CIS.setFont(new Font("tahoma",Font.BOLD,15));
        CIS.setForeground(Color.WHITE);
        panel.add(CIS);

        JLabel deposit = new JLabel("Deposit");
        deposit.setBounds(791,22,150,24);
        deposit.setFont(new Font("tahoma",Font.BOLD,15));
        deposit.setForeground(Color.WHITE);
        panel.add(deposit);

        b1 = new JButton("Back");
        b1.setBounds(680,480,111,38);
        b1.setBackground(Color.BLACK);
        b1.setFont(new Font("Tahoma",Font.PLAIN,24));
        b1.setOpaque(true);
        b1.setBorderPainted(true);
        b1.setFocusPainted(false);
        b1.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        panel.add(b1);

        try{
            con c = new con();
            String q = "select * from customer";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception e){
            e.printStackTrace();
        }
        setUndecorated(true);
        setLayout(null);
        setLocation(500,170);
        setSize(900,600);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==b1){
            setVisible(false);
        }

    }
    public static void main(String[] args) {
       new CustomerInfo();
    }
}

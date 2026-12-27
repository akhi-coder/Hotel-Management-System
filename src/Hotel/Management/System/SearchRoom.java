package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SearchRoom extends JFrame implements ActionListener {
    JCheckBox checkBox;
    Choice c1;
    JTable table;
    JButton b1,b2;

    SearchRoom(){
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(3,45,48));
        panel.setBounds(5,5,690,490);
        add(panel);

        JLabel searchRoom = new JLabel("Search For Room");
        searchRoom.setBounds(220,11,220,31);
        searchRoom.setFont(new Font("tahoma",Font.BOLD,25));
        searchRoom.setForeground(Color.WHITE);
        panel.add(searchRoom);

        checkBox = new JCheckBox("Available Rooms");
        checkBox.setBounds(400,69,205,23);
        checkBox.setForeground(Color.WHITE);
        checkBox.setBackground(new Color(3,45,48));
        panel.add(checkBox);

        c1 = new Choice();
        c1.add("Single Bed");
        c1.add("Double Bed");
        c1.setBounds(153,70,120,20);
        c1.setBackground(Color.WHITE);
        panel.add(c1);

        table = new JTable();
        table.setBounds(0,187,700,200);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.WHITE);
        panel.add(table);

        try{
            con c =  new con();
            String q = "select * from Room";
            ResultSet resultSet= c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception E){
            E.printStackTrace();
        }

        JLabel room = new JLabel("Room ID");
        room.setForeground(Color.WHITE);
        room.setBounds(0,160,80,19);
        room.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(room);

        JLabel availability = new JLabel("Availability");
        availability.setForeground(Color.WHITE);
        availability.setBounds(143,160,80,19);
        availability.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(availability);

        JLabel clean = new JLabel("Clean Status");
        clean.setForeground(Color.WHITE);
        clean.setBounds(280,160,150,19);
        clean.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(clean);

        JLabel price = new JLabel("Price");
        price.setForeground(Color.WHITE);
        price.setBounds(420,160,150,19);
        price.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(price);

        JLabel bed = new JLabel("Bed Type");
        bed.setForeground(Color.WHITE);
        bed.setBounds(560,160,150,19);
        bed.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(bed);

        b1 = new JButton("Search");
        b1.setBounds(440,400,80,33);
        b1.setBackground(Color.BLACK);
        b1.setFont(new Font("Tahoma",Font.BOLD,14));
        b1.setOpaque(true);
        b1.setBorderPainted(true);
        b1.setFocusPainted(false);
        b1.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        panel.add(b1);

        b2 = new JButton("Back");
        b2.setBounds(550,400,80,33);
        b2.setBackground(Color.BLACK);
        b2.setFont(new Font("Tahoma",Font.BOLD,14));
        b2.setOpaque(true);
        b2.setBorderPainted(true);
        b2.setFocusPainted(false);
        b2.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        panel.add(b2);



        setUndecorated(true);
        setLayout(null);
        setLocation(600,200);
        setSize(700,500);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==b1){
            String Q = "select * from room where bed_type = '"+c1.getSelectedItem()+"'";
            String Q1 = "select * from room where availability = 'Available' and  bed_type='"+c1.getSelectedItem()+"'";
            try{
                con c =  new con();
                ResultSet resultSet= c.statement.executeQuery(Q);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));

                if(checkBox.isSelected()){
                    ResultSet resultSet1= c.statement.executeQuery(Q1);
                    table.setModel(DbUtils.resultSetToTableModel(resultSet1));
                }

            }catch(Exception E){
                E.printStackTrace();
            }
        }
        else if(e.getSource()==b2){
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new SearchRoom();
    }
}

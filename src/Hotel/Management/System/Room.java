package Hotel.Management.System;
import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Room extends JFrame  {
    JTable table;
    JButton back,add;
    Room(){
        JPanel panel = new JPanel();
        panel.setBounds(5,5,890,590);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/roomm.png"));
        Image image = img.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon imageIcon =  new ImageIcon(image);
        JLabel label = new JLabel(imageIcon);
        label.setBounds(600,200,200,200);
        panel.add(label);

        table = new JTable();
        table.setBounds(10,50,500,400);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.WHITE);
        panel.add(table);
        try{
            con c = new con();
            String RoomInfo = "select * from room";
            ResultSet resultSet = c.statement.executeQuery(RoomInfo);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel room = new JLabel("Room ID");
        room.setForeground(Color.WHITE);
        room.setBounds(19,15,80,19);
        room.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(room);

        JLabel availability = new JLabel("Availability");
        availability.setForeground(Color.WHITE);
        availability.setBounds(119,15,80,19);
        availability.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(availability);

        JLabel clean = new JLabel("Clean Status");
        clean.setForeground(Color.WHITE);
        clean.setBounds(216,15,150,19);
        clean.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(clean);

        JLabel price = new JLabel("Price");
        price.setForeground(Color.WHITE);
        price.setBounds(330,15,150,19);
        price.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(price);

        JLabel bed = new JLabel("Bed Type");
        bed.setForeground(Color.WHITE);
        bed.setBounds(417,15,150,19);
        bed.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(bed);





        back = new JButton("Back");
        back.setBounds(650,500,80,40);
        back.setBackground(Color.BLACK);
        back.setOpaque(true);
        back.setFont(new Font("tahoma",Font.BOLD,20));
        back.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        back.setForeground(Color.WHITE);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        setUndecorated(true);
        setLayout(null);
        setLocation(500,150);
        setSize(900,600);
        setVisible(true);
    }
    static void main(String[] args) {

        new Room();
    }
}

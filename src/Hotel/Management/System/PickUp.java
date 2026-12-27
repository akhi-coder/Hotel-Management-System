package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import net.proteanit.sql.DbUtils;

public class PickUp extends JFrame{
    JButton b1,b2;
    PickUp(){
        JPanel panel = new JPanel();
        panel.setBounds(5,5,790,590);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JLabel pus = new JLabel("Pick Up Service");
        pus.setBounds(90,11,200,28);
        pus.setForeground(Color.WHITE);
        pus.setFont(new Font("tahoma",Font.BOLD,24));
        panel.add(pus);

        JLabel toc = new JLabel("Car Model");
        toc.setBounds(32,97,100,25);
        toc.setForeground(Color.WHITE);
        toc.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(toc);

        Choice c = new Choice();
        c.setBounds(143,92,150,35);
        panel.add(c);

        try{
            con C = new con();
            ResultSet resultSet = C. statement.executeQuery("select * from driver");
            while(resultSet.next()){
                c.add(resultSet.getString("car_name"));
            }

        }catch(Exception e){
           e.printStackTrace();
        }

        JTable table = new JTable();
        table.setBounds(3,233,800,220);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.WHITE);
        panel.add(table);

        try{
            con C = new con();
            String q = "select * from driver";
            ResultSet resultSet = C.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel l1 = new JLabel("Name");
        l1.setFont(new Font("serif", Font.BOLD, 17));
        l1.setBounds(7, 208, 150, 20);
        l1.setForeground(Color.white);
        panel.add(l1);

        JLabel l2 = new JLabel("Age");
        l2.setFont(new Font("serif", Font.BOLD, 17));
        l2.setBounds(120, 208, 150, 20);
        l2.setForeground(Color.white);
        panel.add(l2);

        JLabel l3 = new JLabel("Gender");
        l3.setFont(new Font("serif", Font.BOLD, 17));
        l3.setBounds(233, 208, 150, 20);
        l3.setForeground(Color.white);
        panel.add(l3);

        JLabel l4 = new JLabel("Car Comp.");
        l4.setFont(new Font("serif", Font.BOLD, 17));
        l4.setBounds(348, 208, 150, 20);
        l4.setForeground(Color.white);
        panel.add(l4);

        JLabel l5 = new JLabel("Car Model");
        l5.setFont(new Font("serif", Font.BOLD, 17));
        l5.setBounds(463, 208, 150, 20);
        l5.setForeground(Color.white);
        panel.add(l5);

        JLabel l6 = new JLabel("Available");
        l6.setFont(new Font("serif", Font.BOLD, 17));
        l6.setBounds(575, 208, 150, 20);
        l6.setForeground(Color.white);
        panel.add(l6);

        JLabel l7 = new JLabel("Location");
        l7.setFont(new Font("serif", Font.BOLD, 17));
        l7.setBounds(693, 208, 150, 20);
        l7.setForeground(Color.white);
        panel.add(l7);

        b1 = new JButton("Show");
        b1.setBounds(520,480,105,38);
        b1.setBackground(Color.BLACK);
        b1.setFont(new Font("Tahoma",Font.PLAIN,24));
        b1.setOpaque(true);
        b1.setBorderPainted(true);
        b1.setFocusPainted(false);
        b1.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        b1.setForeground(Color.WHITE);
        panel.add(b1);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String q = "select * from driver where car_name= '"+c.getSelectedItem()+"'";
                try{
                    con C = new con();
                    ResultSet resultSet = C.statement.executeQuery(q);
                    table.setModel(DbUtils.resultSetToTableModel(resultSet));
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        b2 = new JButton("Back");
        b2.setBounds(660,480,105,38);
        b2.setBackground(Color.BLACK);
        b2.setFont(new Font("Tahoma",Font.PLAIN,24));
        b2.setOpaque(true);
        b2.setBorderPainted(true);
        b2.setFocusPainted(false);
        b2.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        b2.setForeground(Color.WHITE);
        panel.add(b2);
        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setLayout(null);
        setSize(800,600);
        setLocation(550,150);
        setVisible(true);
    }
    public static void main(String[] args) {

        new PickUp();
    }
        }

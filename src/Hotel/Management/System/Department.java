package Hotel.Management.System;

import net.proteanit.sql.DbUtils;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Department extends JFrame{
    Department(){
        JPanel panel = new JPanel();
        panel.setBackground(new Color(3,45,48));
        panel.setBounds(5,5,690,490);
        panel.setLayout(null);
        add(panel);

        JTable table = new JTable();
        table.setBounds(0,40,700,350);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.WHITE);
        panel.add(table);

        try{
            con c = new con();
            String departmentinfo = "select * from department";
            ResultSet resultSet = c.statement.executeQuery(departmentinfo);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }
        catch(Exception E){
            E.printStackTrace();
        }

        JButton back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setOpaque(true);
        back.setForeground(Color.WHITE);
        back.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        back.setBounds(480,390,80,40);
        back.setFont(new Font("tahoma",Font.BOLD,20));
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        JLabel label1 = new JLabel("Department");
        label1.setBounds(5,13,180,20);
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(label1);

        JLabel label2 = new JLabel("Budget");
        label2.setBounds(365,13,180,20);
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(label2);

        setUndecorated(true);
        setLayout(null);
        setVisible(true);
        setSize(700,500);
        setLocation(600,200);
    }
    public static void main(String[] args) {
        new Department();
    }
}

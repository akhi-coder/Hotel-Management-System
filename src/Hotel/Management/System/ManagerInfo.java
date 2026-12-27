package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class ManagerInfo extends JFrame {
    ManagerInfo(){
        JPanel panel = new JPanel();
        panel.setBounds(5,5,1010,590);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JTable table = new JTable();
        table.setBounds(5,34,1010,390);
        table.setForeground(Color.WHITE);
        table.setBackground(new Color(3,45,48));
        panel.add(table);

        try{
            con c = new con();
            String q = "select * from employee where job = 'Manager' ";
            ResultSet resultSet =  c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch(Exception E){
            E.printStackTrace();
        }

        JButton back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setOpaque(true);
        back.setForeground(Color.WHITE);
        back.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        back.setBounds(750,480,80,40);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                setVisible(false);
            }
        });

        JLabel name = new JLabel("Name");
        name.setBounds(5,11,70,19);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(name);

        JLabel age = new JLabel("Age");
        age.setBounds(135,11,70,19);
        age.setForeground(Color.WHITE);
        age.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(age);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(260,11,70,19);
        gender.setForeground(Color.WHITE);
        gender.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(gender);

        JLabel job = new JLabel("Job Profile");
        job.setBounds(385,11,150,19);
        job.setForeground(Color.WHITE);
        job.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(job);

        JLabel salary = new JLabel("Salary");
        salary.setBounds(510,11,150,19);
        salary.setForeground(Color.WHITE);
        salary.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(salary);

        JLabel ph = new JLabel("Phone No.");
        ph.setBounds(640,11,150,19);
        ph.setForeground(Color.WHITE);
        ph.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(ph);

        JLabel aadhar = new JLabel("Aadhar No.");
        aadhar.setBounds(765,11,150,19);
        aadhar.setForeground(Color.WHITE);
        aadhar.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(aadhar);

        JLabel email = new JLabel("Email ID");
        email.setBounds(890,11,150,19);
        email.setForeground(Color.WHITE);
        email.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(email);

        setUndecorated(true);
        setLayout(null);
        setLocation(420,180);
        setSize(1020,600);
        setVisible(true);

    }
    public  static void main(String[] args) {
        new ManagerInfo();
    }
}

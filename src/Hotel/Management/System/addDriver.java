package Hotel.Management.System;

import javax.swing.*;
import javax.swing.plaf.basic.BasicComboBoxUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class addDriver extends JFrame implements ActionListener {
    public JTextField nameText,ageText,carCompanyText,carNameText,locationText;
    public JRadioButton maleRadio,femaleRadio;
    public JComboBox available;
    public JButton b1,b2;
    addDriver() {
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 940, 540);
        panel.setLayout(null);
        panel.setBackground(new Color(3, 45, 48));
        add(panel);

        JLabel label = new JLabel("Add Drivers");
        label.setFont(new Font("serif", Font.BOLD, 29));
        label.setBounds(350, 15, 200, 33);
        label.setForeground(Color.white);
        panel.add(label);

        JLabel l1 = new JLabel("Name");
        l1.setFont(new Font("serif", Font.BOLD, 17));
        l1.setBounds(60, 70, 150, 20);
        l1.setForeground(Color.white);
        panel.add(l1);
        nameText = new JTextField();
        nameText.setFont(new Font("serif", Font.PLAIN, 17));
        nameText.setBounds(200, 67, 180, 24);
        nameText.setBackground(Color.BLACK);
        nameText.setOpaque(true);
        nameText.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        nameText.setForeground(Color.white);
        panel.add(nameText);


        JLabel l2 = new JLabel("Age");
        l2.setFont(new Font("serif", Font.BOLD, 17));
        l2.setBounds(60, 120, 150, 20);
        l2.setForeground(Color.white);
        panel.add(l2);
        ageText = new JTextField();
        ageText.setFont(new Font("serif", Font.PLAIN, 17));
        ageText.setBounds(200, 117, 180, 24);
        ageText.setBackground(Color.BLACK);
        ageText.setOpaque(true);
        ageText.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        ageText.setForeground(Color.white);
        panel.add(ageText);

        JLabel l3 = new JLabel("Gender");
        l3.setFont(new Font("serif", Font.BOLD, 17));
        l3.setBounds(60, 170, 150, 20);
        l3.setForeground(Color.white);
        panel.add(l3);
        maleRadio = new JRadioButton("Male");
        maleRadio.setBounds(200, 165, 70, 27);
        maleRadio.setFont(new Font("Tahoma", Font.BOLD, 14));
        maleRadio.setBackground(Color.BLACK);
        maleRadio.setForeground(Color.WHITE);
        panel.add(maleRadio);
        femaleRadio = new JRadioButton("Female");
        femaleRadio.setBounds(280, 165, 100, 27);
        femaleRadio.setFont(new Font("Tahoma", Font.BOLD, 14));
        femaleRadio.setBackground(Color.BLACK);
        femaleRadio.setForeground(Color.WHITE);
        panel.add(femaleRadio);
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);

        JLabel l4 = new JLabel("Car Company");
        l4.setFont(new Font("serif", Font.BOLD, 17));
        l4.setBounds(60, 220, 150, 20);
        l4.setForeground(Color.white);
        panel.add(l4);
        carCompanyText = new JTextField();
        carCompanyText.setFont(new Font("serif", Font.PLAIN, 17));
        carCompanyText.setBounds(200, 217, 180, 24);
        carCompanyText.setBackground(Color.BLACK);
        carCompanyText.setOpaque(true);
        carCompanyText.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        carCompanyText.setForeground(Color.white);
        panel.add(carCompanyText);

        JLabel l5 = new JLabel("Car Model");
        l5.setFont(new Font("serif", Font.BOLD, 17));
        l5.setBounds(60, 270, 150, 20);
        l5.setForeground(Color.white);
        panel.add(l5);
        carNameText = new JTextField();
        carNameText.setFont(new Font("serif", Font.PLAIN, 17));
        carNameText.setBounds(200, 267, 180, 24);
        carNameText.setBackground(Color.BLACK);
        carNameText.setOpaque(true);
        carNameText.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        carNameText.setForeground(Color.white);
        panel.add(carNameText);

        JLabel l6 = new JLabel("Available");
        l6.setFont(new Font("serif", Font.BOLD, 17));
        l6.setBounds(60, 320, 150, 20);
        l6.setForeground(Color.white);
        panel.add(l6);
        available = new JComboBox(new String[]{"Yes", "No"});
        available.setBounds(200, 317, 156, 24);
        available.setFont(new Font("Tahoma", Font.PLAIN, 14));
        available.setBackground(Color.BLACK);
        available.setForeground(Color.WHITE);
        available.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        available.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton button = new JButton("▼");
                button.setBackground(Color.BLACK);
                button.setForeground(Color.WHITE);
                button.setBorderPainted(false);
                button.setFocusPainted(false);
                button.setOpaque(true);
                return button;
            }
        });
        available.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setBackground(Color.BLACK);
                setForeground(Color.WHITE);
                return this;
            }
        });
        panel.add(available);

        JLabel l7 = new JLabel("Location");
        l7.setFont(new Font("serif", Font.BOLD, 17));
        l7.setBounds(60, 370, 150, 20);
        l7.setForeground(Color.white);
        panel.add(l7);
        locationText = new JTextField();
        locationText.setFont(new Font("serif", Font.PLAIN, 17));
        locationText.setBounds(200, 367, 180, 24);
        locationText.setBackground(Color.BLACK);
        locationText.setOpaque(true);
        locationText.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        locationText.setForeground(Color.white);
        panel.add(locationText);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/license.png"));
        Image image = img.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
        ImageIcon imageIcon = new ImageIcon(image);
        JLabel license = new JLabel(imageIcon);
        license.setBounds(500, 100, 300, 300);
        panel.add(license);


        b1 = new JButton("Add");
        b1.setBounds(140, 450, 110, 38);
        b1.setBackground(Color.BLACK);
        b1.setFont(new Font("Tahoma", Font.PLAIN, 24));
        b1.setOpaque(true);
        b1.setBorderPainted(true);
        b1.setFocusPainted(false);
        b1.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        panel.add(b1);

        b2 = new JButton("Back");
        b2.setBounds(269, 450, 111, 38);
        b2.setBackground(Color.BLACK);
        b2.setFont(new Font("Tahoma", Font.PLAIN, 24));
        b2.setOpaque(true);
        b2.setBorderPainted(true);
        b2.setFocusPainted(false);
        b2.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        panel.add(b2);

        setUndecorated(true);
        setLocation(20, 200);
        setLayout(null);
        setSize(950, 550);
        setVisible(true);

    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == b1){
            String name = nameText.getText();
            String age = ageText.getText();
            String gender = null;
            if(maleRadio.isSelected()){
                gender = "Male";
            }
            else if(femaleRadio.isSelected()){
                gender = "Female";
            }
            String carCompany = carCompanyText.getText();
            String carName = carNameText.getText();
            String availability = (String)available.getSelectedItem();
            String location = locationText.getText();
            try{
                con c = new con();
                String q ="insert into driver values('"+name+"','"+age+"','"+gender+"','"+carCompany+"','"+carName+"','"+availability+"','"+location+"')";
                c.statement.executeUpdate(q);
                JOptionPane.showMessageDialog(null, "Driver Added Successfully");
                setVisible(false);
            }
            catch(Exception ex){
                ex.printStackTrace();
            }
        }
        else if(e.getSource() == b2){
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new addDriver();
    }
}

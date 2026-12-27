package Hotel.Management.System;

import javax.swing.*;
import javax.swing.plaf.basic.BasicComboBoxUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import javax.swing.plaf.basic.BasicArrowButton;
import java.util.Date;

public class NewCustomer extends JFrame implements ActionListener {
    JComboBox comboBox;
    JTextField numberField,nameText,countryText,depositText;
    JRadioButton femaleRadio,maleRadio;
    JComboBox<String> c1;
    JLabel date;
    JButton b1,b2;
    NewCustomer(){
        JPanel panel = new JPanel();
        panel.setBounds(5,5,840,540);
        panel.setLayout(null);
        panel.setBackground(new Color(3,45,48));
        add(panel);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/customer.png"));
        Image image = img.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon imageIcon = new ImageIcon(image);
        JLabel label = new JLabel(imageIcon);
        label.setBounds(550,150,200,200);
        panel.add(label);

        JLabel title = new JLabel("New Customer FORM");
        title.setBounds(118,11,280,53);
        title.setFont(new Font("tahoma",Font.BOLD,25));
        title.setForeground(Color.white);
        panel.add(title);



        JLabel name = new JLabel("Name");
        name.setBounds(40,90,150,27);
        name.setFont(new Font("serif",Font.BOLD,17));
        name.setForeground(Color.WHITE);
        panel.add(name);
        nameText = new JTextField();
        nameText.setBounds(200,88,150,29);
        nameText.setFont(new Font("serif",Font.PLAIN,14));
        nameText.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        nameText.setBackground(Color.BLACK);
        nameText.setForeground(Color.WHITE);
        panel.add(nameText);

        JLabel id = new JLabel("Identity Proof");
        id.setBounds(40,138,150,27);
        id.setFont(new Font("serif",Font.BOLD,17));
        id.setForeground(Color.WHITE);
        panel.add(id);
        comboBox = new JComboBox(new String[]{"Passport", "Aadhar Card","Voter Id","Driving License"});
        comboBox.setBounds(200,137,150,29);
        comboBox.setFont(new Font("tahoma",Font.PLAIN,14));
        comboBox.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        comboBox.setBackground(Color.BLACK);
        comboBox.setForeground(Color.WHITE);
        comboBox.setUI(new BasicComboBoxUI() {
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
        comboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setBackground(Color.BLACK);
                setForeground(Color.WHITE);
                return this;
            }
        });
        panel.add(comboBox);

        JLabel number = new JLabel("ID Number");
        number.setBounds(40,190,150,27);
        number.setFont(new Font("serif",Font.BOLD,17));
        number.setForeground(Color.WHITE);
        panel.add(number);
        numberField = new JTextField();
        numberField.setBounds(200,187,150,29);
        numberField.setFont(new Font("tahoma",Font.PLAIN,14));
        numberField.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        numberField.setBackground(Color.BLACK);
        numberField.setForeground(Color.WHITE);
        panel.add(numberField);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(40,240,150,27);
        gender.setFont(new Font("serif",Font.BOLD,17));
        gender.setForeground(Color.WHITE);
        panel.add(gender);
        maleRadio = new JRadioButton("Male");
        maleRadio.setBounds(200,238,70,27);
        maleRadio.setFont(new Font("Tahoma",Font.BOLD,14));
        maleRadio.setBackground(Color.BLACK);
        maleRadio.setForeground(Color.WHITE);
        panel.add(maleRadio);
        femaleRadio = new JRadioButton("Female");
        femaleRadio.setBounds(280,238,100,27);
        femaleRadio.setFont(new Font("Tahoma",Font.BOLD,14));
        femaleRadio.setBackground(Color.BLACK);
        femaleRadio.setForeground(Color.WHITE);
        panel.add(femaleRadio);
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);

        JLabel country = new JLabel("Country");
        country.setBounds(40,290,150,27);
        country.setFont(new Font("serif",Font.BOLD,17));
        country.setForeground(Color.WHITE);
        panel.add(country);
        countryText = new JTextField();
        countryText.setBounds(200,288,150,29);
        countryText.setFont(new Font("serif",Font.PLAIN,14));
        countryText.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        countryText.setBackground(Color.BLACK);
        countryText.setForeground(Color.WHITE);
        panel.add(countryText);

        JLabel room = new JLabel("Allocated Room No.");
        room.setBounds(40,340,150,27);
        room.setFont(new Font("serif",Font.BOLD,17));
        room.setForeground(Color.WHITE);
        panel.add(room);


        c1 = new JComboBox<>();
        try {
            con c = new con();
            ResultSet resultSet = c.statement.executeQuery("select * from room where availability ='Available'");
            while (resultSet.next()) {
                c1.addItem(resultSet.getString("roomnumber"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        c1.setBounds(200, 338, 150, 29);
        c1.setFont(new Font("Tahoma", Font.PLAIN, 14));
        c1.setForeground(Color.WHITE);
        c1.setBackground(Color.BLACK);
        c1.setOpaque(true);
        c1.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        c1.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton button = new BasicArrowButton(
                        BasicArrowButton.SOUTH,
                        Color.BLACK,
                        Color.WHITE,
                        Color.WHITE,
                        Color.BLACK
                );
                button.setBorder(BorderFactory.createEmptyBorder());
                return button;
            }
        });
        c1.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);

                setBackground(Color.BLACK);
                setForeground(Color.WHITE);

                return this;
            }
        });
        panel.add(c1);

        JLabel CIS = new JLabel("Check-In Status");
        CIS.setBounds(40,390,150,27);
        CIS.setFont(new Font("serif",Font.BOLD,17));
        CIS.setForeground(Color.WHITE);
        panel.add(CIS);

        Date date1 = new Date();
        date = new JLabel(""+date1);
        date.setBounds(200,390,150,27);
        date.setFont(new Font("serif",Font.PLAIN,14));
        date.setForeground(Color.WHITE);
        panel.add(date);

        JLabel deposit = new JLabel("Deposit");
        deposit.setBounds(40,440,150,27);
        deposit.setFont(new Font("serif",Font.BOLD,17));
        deposit.setForeground(Color.WHITE);
        panel.add(deposit);
        depositText = new JTextField();
        depositText.setBounds(200,438,150,29);
        depositText.setFont(new Font("serif",Font.PLAIN,14));
        depositText.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        depositText.setBackground(Color.BLACK);
        depositText.setForeground(Color.WHITE);
        panel.add(depositText);

        b1 = new JButton("Add");
        b1.setBounds(530,480,110,38);
        b1.setBackground(Color.BLACK);
        b1.setFont(new Font("Tahoma",Font.PLAIN,24));
        b1.setOpaque(true);
        b1.setBorderPainted(true);
        b1.setFocusPainted(false);
        b1.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        panel.add(b1);

        b2 = new JButton("Back");
        b2.setBounds(680,480,111,38);
        b2.setBackground(Color.BLACK);
        b2.setFont(new Font("Tahoma",Font.PLAIN,24));
        b2.setOpaque(true);
        b2.setBorderPainted(true);
        b2.setFocusPainted(false);
        b2.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        panel.add(b2);

        setUndecorated(true);
        setLayout(null);
        setLocation(500,180);
        setSize(850,550);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            con c = new con();
            String name = nameText.getText();
            String number  =  numberField.getText();
            String id = (String)comboBox.getSelectedItem();
            String gender = null;
            if(maleRadio.isSelected()){
                gender = "Male";
            }
            else if(femaleRadio.isSelected()){
                gender = "Female";
            }
            String country = countryText.getText();
            String room = (String)c1.getSelectedItem();
            String d = date.getText();
            String deposit = depositText.getText();
            try{
                String q = "insert into customer values('"+name+"','"+id+"','"+number+"','"+gender+"','"+country+"','"+room+"','"+d+"','"+deposit+"')";
                String q1 = "update room set availability = 'Occupied' where roomnumber = "+room;
                c.statement.executeUpdate(q);
                c.statement.executeUpdate(q1);
                JOptionPane.showMessageDialog(null, "Customer Added Successfully");

            }catch(Exception ex){
                ex.printStackTrace();
            }
        }
        else if (e.getSource() == b2) {
                setVisible(false);
            }
    }
    public static void main(String[] args) {
        new NewCustomer();
    }
}

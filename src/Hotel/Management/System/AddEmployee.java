package Hotel.Management.System;

import javax.swing.*;
import javax.swing.plaf.basic.BasicComboBoxUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class AddEmployee extends JFrame implements ActionListener {
    public JTextField nameText,ageText,salaryText,phoneText,adharText,emailText;
    public JRadioButton maleRadio,femaleRadio;
    public JComboBox comboBox;
    public JButton b1,b2;

    AddEmployee(){
        JPanel panel = new JPanel();
        panel.setBounds(5,5,940,570);
        panel.setLayout(null);
        panel.setBackground(new Color(3,45,48));
        add(panel);

        JLabel aed = new JLabel("Add Employee Details");
        aed.setBounds(280,15,445,29);
        aed.setFont(new Font("Tahoma",Font.BOLD,31));
        aed.setForeground(Color.WHITE);
        panel.add(aed);

        JLabel name = new JLabel("NAME");
        name.setBounds(60,70,150,27);
        name.setFont(new Font("serif",Font.BOLD,17));
        name.setForeground(Color.WHITE);
        panel.add(name);
        nameText = new JTextField();
        nameText.setBounds(200,65,150,33);
        nameText.setFont(new Font("serif",Font.PLAIN,14));
        nameText.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        nameText.setBackground(Color.BLACK);
        nameText.setForeground(Color.WHITE);
        panel.add(nameText);

        JLabel age = new JLabel("AGE");
        age.setBounds(60,120,150,27);
        age.setFont(new Font("serif",Font.BOLD,17));
        age.setForeground(Color.WHITE);
        panel.add(age);
        ageText = new JTextField();
        ageText.setBounds(200,115,150,33);
        ageText.setFont(new Font("serif",Font.PLAIN,14));
        ageText.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        ageText.setBackground(Color.BLACK);
        ageText.setForeground(Color.WHITE);
        ageText.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char ch = e.getKeyChar();
                if (!Character.isDigit(ch) || ageText.getText().length() >= 2) {
                    e.consume();
                }
            }
        });
        panel.add(ageText);

        JLabel gender = new JLabel("GENDER");
        gender.setBounds(60,170,150,27);
        gender.setFont(new Font("serif",Font.BOLD,17));
        gender.setForeground(Color.WHITE);
        panel.add(gender);
        maleRadio = new JRadioButton("Male");
        maleRadio.setBounds(200,165,70,27);
        maleRadio.setFont(new Font("Tahoma",Font.BOLD,14));
        maleRadio.setBackground(Color.BLACK);
        maleRadio.setForeground(Color.WHITE);
        panel.add(maleRadio);
        femaleRadio = new JRadioButton("Female");
        femaleRadio.setBounds(280,165,100,27);
        femaleRadio.setFont(new Font("Tahoma",Font.BOLD,14));
        femaleRadio.setBackground(Color.BLACK);
        femaleRadio.setForeground(Color.WHITE);
        panel.add(femaleRadio);
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);

        JLabel job = new JLabel("JOB");
        job.setBounds(60,220,150,27);
        job.setFont(new Font("serif",Font.BOLD,17));
        job.setForeground(Color.WHITE);
        panel.add(job);
        comboBox = new JComboBox(new String[]{"Front Desk","Housekeeping","Kitchen Staff","Room Service","Manager","Accountant","Chef"});
        comboBox.setBounds(200, 215, 150, 33);
        comboBox.setFont(new Font("Tahoma", Font.PLAIN, 14));
        comboBox.setBackground(Color.BLACK);
        comboBox.setForeground(Color.WHITE);
        comboBox.setBorder(BorderFactory.createLineBorder(Color.WHITE));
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

        JLabel salary = new JLabel("SALARY");
        salary.setBounds(60,270,150,27);
        salary.setFont(new Font("serif",Font.BOLD,17));
        salary.setForeground(Color.WHITE);
        panel.add(salary);
        salaryText = new JTextField();
        salaryText.setBounds(200,265,150,33);
        salaryText.setFont(new Font("serif",Font.PLAIN,14));
        salaryText.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        salaryText.setBackground(Color.BLACK);
        salaryText.setForeground(Color.WHITE);
        salaryText.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char ch = e.getKeyChar();
                if (!Character.isDigit(ch)) {
                    e.consume();
                }
            }
        });
        panel.add(salaryText);

        JLabel phone = new JLabel("PHONE NO.");
        phone.setBounds(60,320,150,27);
        phone.setFont(new Font("serif",Font.BOLD,17));
        phone.setForeground(Color.WHITE);
        panel.add(phone);
        phoneText = new JTextField();
        phoneText.setBounds(200,315,150,33);
        phoneText.setFont(new Font("serif",Font.PLAIN,14));
        phoneText.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        phoneText.setBackground(Color.BLACK);
        phoneText.setForeground(Color.WHITE);
        phoneText.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char ch = e.getKeyChar();
                if (!Character.isDigit(ch)|| phoneText.getText().length()>=10) {
                    e.consume();
                }
            }
        });
        panel.add(phoneText);

        JLabel aadhar = new JLabel("AADHAAR NO.");
        aadhar.setBounds(60,370,150,27);
        aadhar.setFont(new Font("serif",Font.BOLD,17));
        aadhar.setForeground(Color.WHITE);
        panel.add(aadhar);
        adharText = new JTextField();
        adharText.setBounds(200,365,150,33);
        adharText.setFont(new Font("serif",Font.PLAIN,14));
        adharText.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        adharText.setBackground(Color.BLACK);
        adharText.setForeground(Color.WHITE);
        adharText.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char ch = e.getKeyChar();
                if (!Character.isDigit(ch)|| adharText.getText().length()>=12) {
                    e.consume();
                }
            }
        });
        panel.add(adharText);

        JLabel email = new JLabel("EMAIL ID");
        email.setBounds(60,420,150,27);
        email.setFont(new Font("serif",Font.BOLD,17));
        email.setForeground(Color.WHITE);
        panel.add(email);
        emailText = new JTextField();
        emailText.setBounds(200,415,150,33);
        emailText.setFont(new Font("serif",Font.PLAIN,14));
        emailText.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        emailText.setBackground(Color.BLACK);
        emailText.setForeground(Color.WHITE);
        panel.add(emailText);

        b1 = new JButton("Add");
        b1.setBounds(530,480,110,38);
        b1.setBackground(Color.BLACK);
        b1.setFont(new Font("Tahoma",Font.PLAIN,24));
        b1.setOpaque(true);
        b1.setBorderPainted(true);
        b1.setFocusPainted(false);
        b1.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        b1.setForeground(Color.YELLOW);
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
        b2.setForeground(Color.YELLOW);
        b2.addActionListener(this);
        panel.add(b2);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/addemp.png"));
        Image image = img.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
        ImageIcon imageIcon = new ImageIcon(image);
        JLabel imgLabel = new JLabel(imageIcon);
        imgLabel.setBounds(500,100,300,300);
        panel.add(imgLabel);

        setUndecorated(true);
        setLocation(60,160);
        setLayout(null);
        setSize(950,580);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            String name = nameText.getText();
            String age  =  ageText.getText();
            String job = (String)comboBox.getSelectedItem();
            String gender = null;
            if(maleRadio.isSelected()){
                gender = "Male";
            }
            else if(femaleRadio.isSelected()){
                gender = "Female";
            }
            String salary = salaryText.getText();
            String phone = phoneText.getText();
            String aadhar = adharText.getText();
            String email = emailText.getText();

            try{
                con c =  new con();
                String q = "insert into employee values('"+name+"','"+age+"','"+gender+"','"+job+"','"+salary+"','"+phone+"','"+aadhar+"','"+email+"' )";
                c.statement.executeUpdate(q);
                JOptionPane.showMessageDialog(null, "Employee Added Successfully");
                setVisible(false);
            }catch(Exception ex){
                ex.printStackTrace();
            }


        }
        else if(e.getSource()==b2){
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new AddEmployee();

    }
}

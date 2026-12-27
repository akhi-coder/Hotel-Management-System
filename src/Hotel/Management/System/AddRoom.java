package Hotel.Management.System;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.plaf.basic.BasicComboBoxUI;
public class AddRoom extends JFrame implements ActionListener {
    public JTextField t2,t4;
    public JComboBox t3,t5,t6;
    public JButton b1,b2;
    AddRoom(){
        JPanel panel = new JPanel();
        panel.setBounds(5,5,875,490);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JLabel l1 = new JLabel("Add Rooms");
        l1.setBounds(194,10,160,22);
        l1.setFont(new Font("Tahoma",Font.BOLD,22));
        l1.setForeground(Color.WHITE);
        panel.add(l1);

        JLabel l2 = new JLabel("Room Number");
        l2.setBounds(64,70,152,22);
        l2.setFont(new Font("Tahoma",Font.BOLD,14));
        l2.setForeground(Color.WHITE);
        panel.add(l2);
        t2 = new JTextField();
        t2.setBounds(200,70,156,24);
        t2.setFont(new Font("Tahoma",Font.PLAIN,14));
        t2.setForeground(Color.WHITE);
        t2.setBackground(Color.BLACK);
        t2.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        panel.add(t2);

        JLabel l3 = new JLabel("Availability");
        l3.setBounds(64,110,152,22);
        l3.setFont(new Font("Tahoma",Font.BOLD,14));
        l3.setForeground(Color.WHITE);
        panel.add(l3);
        t3 = new JComboBox(new String[]{"Available", "Occupied"});
        t3.setBounds(200, 110, 156, 24);
        t3.setFont(new Font("Tahoma", Font.PLAIN, 14));
        t3.setBackground(Color.BLACK);
        t3.setForeground(Color.WHITE);
        t3.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        t3.setUI(new BasicComboBoxUI() {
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
        t3.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setBackground(Color.BLACK);
                setForeground(Color.WHITE);
                return this;
            }
        });
        panel.add(t3);

        JLabel l4 = new JLabel("Room Rent");
        l4.setBounds(64,150,152,22);
        l4.setFont(new Font("Tahoma",Font.BOLD,14));
        l4.setForeground(Color.WHITE);
        panel.add(l4);
        t4 = new JTextField();
        t4.setBounds(200,150,156,24);
        t4.setFont(new Font("Tahoma",Font.PLAIN,14));
        t4.setBackground(Color.BLACK);
        t4.setForeground(Color.WHITE);
        t4.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        t4.setOpaque(true);
        panel.add(t4);

        JLabel l5 = new JLabel("Cleaning Status");
        l5.setBounds(64,190,152,22);
        l5.setFont(new Font("Tahoma",Font.BOLD,14));
        l5.setForeground(Color.WHITE);
        panel.add(l5);
        t5 = new JComboBox(new String[]{"Clean", "Dirty"});
        t5.setBounds(200, 190, 156, 24);
        t5.setFont(new Font("Tahoma", Font.PLAIN, 14));
        t5.setBackground(Color.BLACK);
        t5.setForeground(Color.WHITE);
        t5.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        t5.setUI(new BasicComboBoxUI() {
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
        t3.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setBackground(Color.BLACK);
                setForeground(Color.WHITE);
                return this;
            }
        });
        panel.add(t5);

        JLabel l6 = new JLabel("Bed Type");
        l6.setBounds(64,230,152,22);
        l6.setFont(new Font("Tahoma",Font.BOLD,14));
        l6.setForeground(Color.WHITE);
        panel.add(l6);
        t6 = new JComboBox(new String[]{"Single Bed", "Double Bed"});
        t6.setBounds(200, 230, 156, 24);
        t6.setFont(new Font("Tahoma", Font.PLAIN, 14));
        t6.setBackground(Color.BLACK);
        t6.setForeground(Color.WHITE);
        t6.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        t6.setUI(new BasicComboBoxUI() {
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
        t6.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setBackground(Color.BLACK);
                setForeground(Color.WHITE);
                return this;
            }
        });
        panel.add(t6);

        b1 = new JButton("Add");
        b1.setBounds(90,321,111,33);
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
        b2.setBounds(240,321,111,33);
        b2.setBackground(Color.BLACK);
        b2.setFont(new Font("Tahoma",Font.BOLD,14));
        b2.setOpaque(true);
        b2.setBorderPainted(true);
        b2.setFocusPainted(false);
        b2.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        panel.add(b2);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/roomser.png"));
        Image img = i1.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
        ImageIcon imageIcon = new ImageIcon(img);
        JLabel label = new JLabel(imageIcon);
        label.setBounds(500,60,300,300);
        panel.add(label);

        setUndecorated(true);
        setLocation(20,200);
        setLayout(null);
        setSize(885,500);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            try{
                con c = new con();
                String room = t2.getText();
                String ava =  t3.getSelectedItem().toString();
                String status = t5.getSelectedItem().toString();
                String room_rent = t4.getText();
                String bed_type = t6.getSelectedItem().toString();

                String q = "insert into room values('"+room+"','"+ava+"','"+status+"','"+room_rent+"','"+bed_type+"')";
                c.statement.executeUpdate(q);

                JOptionPane.showMessageDialog(null,"Room Successfully Added");
                setVisible(false);

            }catch(Exception E){
                E.printStackTrace();
            }
        }
        else if(e.getSource()==b2){
            setVisible(false);
        }
    }
    public static void main(String[] args) {
        new AddRoom();
    }
}

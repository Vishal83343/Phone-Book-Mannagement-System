package phonebook1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class EntryData extends JFrame implements ActionListener {
    JLabel lTitle, l1, l2, l3, l4, l5, l6, l7, l8, l9;
    JButton btAdd, btBack;
    JPanel pTitle, pInput;
    Font fTitle, fLabel;
    JTextField tf1, tf2, tf3, tf4, tf5, tf6, tf7, tf8, tf9;

    EntryData() {
        super("Add Contact");

        // Frame setup
        setSize(650, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

        // Fonts
        fTitle = new Font("Segoe UI", Font.BOLD, 36);
        fLabel = new Font("Segoe UI", Font.BOLD, 20);

        // Labels
        lTitle = new JLabel("Add Contact");
        lTitle.setHorizontalAlignment(JLabel.CENTER);
        lTitle.setFont(fTitle);
        lTitle.setForeground(Color.WHITE);

        l1 = new JLabel("Name");
        l2 = new JLabel("Nick Name");
        l3 = new JLabel("Phone No");
        l4 = new JLabel("Mobile No");
        l5 = new JLabel("Email Address");
        l6 = new JLabel("Home Address");
        l7 = new JLabel("Company");
        l8 = new JLabel("Position");
        l9 = new JLabel("Group Name");

        // TextFields
        tf1 = new JTextField();
        tf2 = new JTextField();
        tf3 = new JTextField();
        tf4 = new JTextField();
        tf5 = new JTextField();
        tf6 = new JTextField();
        tf7 = new JTextField();
        tf8 = new JTextField();
        tf9 = new JTextField();

        // Buttons
        btAdd = new JButton("Add Contact");
        btBack = new JButton("Back");
        btAdd.addActionListener(this);
        btBack.addActionListener(this);
        btAdd.setFont(fLabel);
        btBack.setFont(fLabel);
        btAdd.setBackground(new Color(0, 120, 215)); // bright blue
        btAdd.setForeground(Color.WHITE);
        btBack.setBackground(new Color(220, 20, 60)); // crimson
        btBack.setForeground(Color.WHITE);
        btAdd.setFocusPainted(false);
        btBack.setFocusPainted(false);

        // Title Panel with Gradient
        pTitle = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(0, 150, 255), getWidth(), getHeight(), new Color(0, 204, 255));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        pTitle.setLayout(new BorderLayout());
        pTitle.add(lTitle, BorderLayout.CENTER);
        pTitle.setPreferredSize(new Dimension(650, 90));

        // Input Panel
        pInput = new JPanel();
        pInput.setOpaque(true);
        pInput.setBackground(new Color(230, 230, 250)); // light lavender
        pInput.setLayout(new GridLayout(10, 2, 15, 15));
        pInput.add(l1); pInput.add(tf1);
        pInput.add(l2); pInput.add(tf2);
        pInput.add(l3); pInput.add(tf3);
        pInput.add(l4); pInput.add(tf4);
        pInput.add(l5); pInput.add(tf5);
        pInput.add(l6); pInput.add(tf6);
        pInput.add(l7); pInput.add(tf7);
        pInput.add(l8); pInput.add(tf8);
        pInput.add(l9); pInput.add(tf9);
        pInput.add(btAdd); pInput.add(btBack);

        // Set fonts for labels and text fields
        JLabel[] labels = {l1, l2, l3, l4, l5, l6, l7, l8, l9};
        for (JLabel lbl : labels) lbl.setFont(fLabel);

        JTextField[] fields = {tf1, tf2, tf3, tf4, tf5, tf6, tf7, tf8, tf9};
        for (JTextField tf : fields) tf.setFont(fLabel);

        // Layout
        setLayout(new BorderLayout(10, 20));
        add(pTitle, BorderLayout.NORTH);
        add(pInput, BorderLayout.CENTER);
    }

    public void actionPerformed(ActionEvent e) {
        String name = tf1.getText();
        String nickname = tf2.getText();
        String phone = tf3.getText();
        String mobile = tf4.getText();
        String email = tf5.getText();
        String address = tf6.getText();
        String company = tf7.getText();
        String position = tf8.getText();
        String group = tf9.getText();

        if (e.getSource() == btAdd) {
            try {
                ConnectionClass obj = new ConnectionClass();
                String q = "INSERT INTO add_contact (name, nickname, phone, mobile, email, address, company, position, group_name) " +
                        "VALUES ('" + name + "','" + nickname + "','" + phone + "','" + mobile + "','" + email + "','" + address + "','" + company + "','" + position + "','" + group + "')";
                int aa = obj.stm.executeUpdate(q);
                if (aa == 1) {
                    JOptionPane.showMessageDialog(null, "Your data successfully inserted");
                    this.setVisible(false);
                    new home().setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Please fill the details carefully");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        if (e.getSource() == btBack) {
            this.setVisible(false);
            new home().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new EntryData().setVisible(true);
    }
}

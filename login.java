package phonebook1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class login extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4;
    JTextField tf;
    JPasswordField pf;
    JPanel p1, p2, p3;
    JButton bt1, bt2;
    Font f1, f2;

    login() {
        super("Login Phonebook");

        // Bigger frame, centered, resizable
        setSize(850, 500);
        setLocationRelativeTo(null);
        setResizable(true); // ✅ allow maximize/minimize

        // Fonts (scaled)
        f1 = new Font("Segoe UI", Font.BOLD, 36); // heading
        f2 = new Font("Segoe UI", Font.BOLD, 22); // labels & text

        // Labels
        l1 = new JLabel("Welcome to Phonebook1");
        l2 = new JLabel("UserName");
        l3 = new JLabel("Password");
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setFont(f1);
        l1.setForeground(Color.WHITE);
        l2.setFont(f2);
        l2.setForeground(Color.WHITE);
        l3.setFont(f2);
        l3.setForeground(Color.WHITE);

        // Text fields
        tf = new JTextField();
        tf.setFont(f2);
        pf = new JPasswordField();
        pf.setFont(f2);

        // Buttons
        bt1 = new JButton("Login");
        bt2 = new JButton("Cancel");
        JButton[] buttons = {bt1, bt2};
        Color[] colors = {new Color(0, 153, 76), new Color(204, 0, 0)};
        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setFont(f2);
            buttons[i].setBackground(colors[i]);
            buttons[i].setForeground(Color.WHITE);
            buttons[i].setFocusPainted(false);
            buttons[i].addActionListener(this);
        }

        // Image
        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("image/book.png"));
        Image img2 = img.getImage().getScaledInstance(220, 220, Image.SCALE_SMOOTH);
        ImageIcon img3 = new ImageIcon(img2);
        l4 = new JLabel(img3);

        // Panels
        p1 = new JPanel();
        p1.setLayout(new GridLayout(3, 2, 25, 25));
        p1.setOpaque(false);
        p1.add(l2);
        p1.add(tf);
        p1.add(l3);
        p1.add(pf);
        p1.add(bt1);
        p1.add(bt2);

        p2 = new JPanel() { // Gradient header panel
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(0, 102, 204), getWidth(), getHeight(), new Color(0, 204, 255));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        p2.setLayout(new BorderLayout());
        p2.add(l1, BorderLayout.CENTER);

        p3 = new JPanel();
        p3.setOpaque(false);
        p3.setLayout(new BorderLayout());
        p3.add(l4, BorderLayout.CENTER);

        setLayout(new BorderLayout(30, 40));
        add(p2, BorderLayout.NORTH);
        add(p3, BorderLayout.EAST);
        add(p1, BorderLayout.CENTER);

        getContentPane().setBackground(new Color(50, 50, 60));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        String username = tf.getText();
        String password = new String(pf.getPassword());

        if (e.getSource() == bt1) {
            try {
                ConnectionClass obj = new ConnectionClass();
                String q = "SELECT * FROM login WHERE username = '" + username + "' AND password = '" + password + "'";
                ResultSet rest = obj.stm.executeQuery(q);

                if (rest.next()) {
                    new home().setVisible(true);
                    this.setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Your password does not match");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        if (e.getSource() == bt2) {
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        new login().setVisible(true);
    }
}

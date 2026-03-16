package phonebook1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class SearchNameForEdit extends JFrame implements ActionListener {
    JLabel l1, l2;
    JTextField tf1;
    JButton bt1, bt2;
    Font f, f1;
    JPanel p1, p2;
    int id = 0;

    SearchNameForEdit() {
        super("Search Name For Edit");

        // Bigger frame
        setSize(700, 350);
        setLocationRelativeTo(null);
        setResizable(true); // ✅ Ab maximize/minimize possible
        setExtendedState(JFrame.NORMAL); // Normal state initially

        // Fonts
        f = new Font("Segoe UI", Font.BOLD, 32); // heading
        f1 = new Font("Segoe UI", Font.BOLD, 22); // labels & buttons

        // Labels
        l1 = new JLabel("Search Name for Edit");
        l2 = new JLabel("Enter Name:");
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setFont(f);
        l1.setForeground(Color.WHITE);
        l2.setFont(f1);
        l2.setForeground(Color.WHITE);

        // TextField
        tf1 = new JTextField();
        tf1.setFont(f1);

        // Buttons
        bt1 = new JButton("Search Contact");
        bt2 = new JButton("Back");
        JButton[] buttons = {bt1, bt2};
        Color[] colors = {new Color(0, 153, 255), new Color(204, 51, 0)};
        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setFont(f1);
            buttons[i].setBackground(colors[i]);
            buttons[i].setForeground(Color.WHITE);
            buttons[i].setFocusPainted(false);
            buttons[i].addActionListener(this);
        }

        // Title Panel with gradient
        p1 = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(0, 102, 204), getWidth(), getHeight(), new Color(0, 204, 204));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        p1.setLayout(new GridLayout(1, 1, 10, 10));
        p1.add(l1);

        // Input Panel
        p2 = new JPanel();
        p2.setLayout(new GridLayout(2, 2, 20, 20)); // More spacing
        p2.setOpaque(false);
        p2.add(l2);
        p2.add(tf1);
        p2.add(bt1);
        p2.add(bt2);

        // Main Frame Layout
        setLayout(new BorderLayout(20, 30));
        add(p1, BorderLayout.NORTH);
        add(p2, BorderLayout.CENTER);

        getContentPane().setBackground(new Color(50, 50, 60));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        String name = tf1.getText();

        if (e.getSource() == bt1) {
            try {
                ConnectionClass obj = new ConnectionClass();
                String q = "SELECT name FROM add_contact WHERE name = '" + name + "'";
                ResultSet rest = obj.stm.executeQuery(q);

                if (rest.next()) {
                    String name1 = rest.getString("name");
                    new SearchDataTableForEdit(name1).setVisible(true);
                    this.setVisible(false);
                } else {
                    id = 0;
                    JOptionPane.showMessageDialog(null, "Your contact was not found");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        if (e.getSource() == bt2) {
            this.setVisible(false);
            new home().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new SearchNameForEdit().setVisible(true);
    }
}

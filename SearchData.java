package phonebook1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class SearchData extends JFrame implements ActionListener {

    JLabel l1, l2;
    JTextField tf1;
    JButton bt1, bt2;
    Font fHeading, fNormal;
    JPanel pTitle, pInput;
    int id = 0;

    SearchData() {
        super("Search Contact");

        // Frame settings
        setSize(700, 350);
        setLocationRelativeTo(null);
        setResizable(true); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Fonts
        fHeading = new Font("Segoe UI", Font.BOLD, 32);
        fNormal = new Font("Segoe UI", Font.BOLD, 22);

        // Labels
        l1 = new JLabel("Search Contact");
        l2 = new JLabel("Enter Name:");
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setFont(fHeading);
        l1.setForeground(Color.WHITE);
        l2.setFont(fNormal);
        l2.setForeground(Color.WHITE);

        // TextField
        tf1 = new JTextField();
        tf1.setFont(fNormal);

        // Buttons
        bt1 = new JButton("Search Contact");
        bt2 = new JButton("Back");
        JButton[] buttons = {bt1, bt2};
        Color[] btnColors = {new Color(0, 153, 255), new Color(204, 51, 0)};
        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setFont(fNormal);
            buttons[i].setBackground(btnColors[i]);
            buttons[i].setForeground(Color.WHITE);
            buttons[i].setFocusPainted(false);
            buttons[i].addActionListener(this);
        }

        // Title Panel with gradient
        pTitle = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(0, 102, 204), getWidth(), getHeight(), new Color(0, 204, 255));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        pTitle.setLayout(new GridLayout(1, 1, 10, 10));
        pTitle.add(l1);

        // Input Panel
        pInput = new JPanel();
        pInput.setOpaque(false);
        pInput.setLayout(new GridLayout(2, 2, 20, 20));
        pInput.add(l2);
        pInput.add(tf1);
        pInput.add(bt1);
        pInput.add(bt2);

        // Layout
        setLayout(new BorderLayout(20, 30));
        add(pTitle, BorderLayout.NORTH);
        add(pInput, BorderLayout.CENTER);

        getContentPane().setBackground(new Color(50, 50, 60));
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
                    new SearchDataTable(name1).setVisible(true);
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
        new SearchData().setVisible(true);
    }
}

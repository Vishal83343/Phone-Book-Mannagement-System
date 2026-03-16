package phonebook1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class home extends JFrame implements ActionListener {

    JLabel l1, l2;
    JButton bt1, bt2, bt3, bt4, bt5, bt6;
    JPanel p1, p2, p3;
    Font f, f1;

    home() {
        super("Home Section");

        // Initial size and allow manual maximize/minimize
        setSize(850, 500);                  // Initial size
        setLocationRelativeTo(null);        // Center frame
        setResizable(true);                 // ✅ Allow maximize/minimize

        // Fonts
        f = new Font("Segoe UI", Font.BOLD, 36); // Heading
        f1 = new Font("Segoe UI", Font.BOLD, 20); // Buttons

        // Label
        l1 = new JLabel("Phone Book");
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setFont(f);
        l1.setForeground(Color.WHITE);

        // Buttons
        bt1 = new JButton("Entry");
        bt2 = new JButton("Search");
        bt3 = new JButton("Edit");
        bt4 = new JButton("Delete");
        bt5 = new JButton("Exit");
        bt6 = new JButton("View All");

        JButton[] buttons = {bt1, bt2, bt3, bt4, bt5, bt6};
        Color[] colors = {new Color(0, 153, 255), new Color(102, 204, 255), new Color(255, 153, 51),
                          new Color(255, 102, 102), new Color(128, 128, 128), new Color(102, 204, 102)};
        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setFont(f1);
            buttons[i].setBackground(colors[i]);
            buttons[i].setForeground(Color.WHITE);
            buttons[i].setFocusPainted(false);
            buttons[i].addActionListener(this);
        }

        // Image
        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("image/book2.png"));
        Image img2 = img.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon img3 = new ImageIcon(img2);
        l2 = new JLabel(img3);

        // Panels
        p1 = new JPanel();
        p1.setLayout(new GridLayout(6, 1, 20, 20)); // Button panel
        p1.setOpaque(false);
        for (JButton btn : buttons) p1.add(btn);

        p2 = new JPanel() { // Gradient header panel
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(0, 102, 204), getWidth(), getHeight(), new Color(0, 204, 204));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        p2.setLayout(new BorderLayout());
        p2.add(l1, BorderLayout.CENTER);

        p3 = new JPanel();
        p3.setOpaque(false);
        p3.setLayout(new BorderLayout());
        p3.add(l2, BorderLayout.CENTER);

        // Main layout
        setLayout(new BorderLayout(20, 30));
        add(p2, BorderLayout.NORTH);
        add(p3, BorderLayout.EAST);
        add(p1, BorderLayout.CENTER);

        getContentPane().setBackground(new Color(50, 50, 60));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bt1) { this.setVisible(false); new EntryData().setVisible(true); }
        if (e.getSource() == bt2) { this.setVisible(false); new SearchData().setVisible(true); }
        if (e.getSource() == bt3) { this.setVisible(false); new SearchNameForEdit().setVisible(true); }
        if (e.getSource() == bt4) { this.setVisible(false); new DeleteContact().setVisible(true); }
        if (e.getSource() == bt5) { System.exit(0); }
        if (e.getSource() == bt6) { new ViewAllData().setVisible(true); }
    }

    public static void main(String[] args) {
        new home().setVisible(true);
    }
}

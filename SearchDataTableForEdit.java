package phonebook1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class SearchDataTableForEdit extends JFrame implements ActionListener {
    String x[] = {"ID", "Name", "Nick Name", "Phone", "Mobile", "Email", "Address", "Company", "Position", "Group Name"};
    String y[][] = new String[50][10]; // thoda bada array for safety
    int i = 0, j = 0;
    JTable t;
    Font f;
    JLabel l1;
    JButton bt1, bt2; 
    JTextField tf1;
    JPanel p1;

    SearchDataTableForEdit() {}

    SearchDataTableForEdit(String name1) {
        super("Contact Information");

        // Frame settings
        setSize(900, 400);
        setLocationRelativeTo(null);
        setResizable(true); 
        setExtendedState(JFrame.NORMAL); 

        f = new Font("Segoe UI", Font.PLAIN, 14);

        try {
            ConnectionClass obj = new ConnectionClass();
            String q = "SELECT * FROM add_contact WHERE name = '" + name1 + "'";
            ResultSet rest = obj.stm.executeQuery(q);
            while (rest.next()) {
                y[i][j++] = rest.getString("id");
                y[i][j++] = rest.getString("name");
                y[i][j++] = rest.getString("nickname");
                y[i][j++] = rest.getString("phone");
                y[i][j++] = rest.getString("mobile");
                y[i][j++] = rest.getString("email");
                y[i][j++] = rest.getString("address");
                y[i][j++] = rest.getString("company");
                y[i][j++] = rest.getString("position");
                y[i][j++] = rest.getString("group_name");
                i++;
                j = 0;
            }
            t = new JTable(y, x);
            t.setFont(f);
            t.setRowHeight(25);
            t.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
            t.getTableHeader().setBackground(new Color(0, 102, 204));
            t.getTableHeader().setForeground(Color.WHITE);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        JScrollPane sp = new JScrollPane(t);

        // Bottom panel for edit + back
        l1 = new JLabel("Enter Contact ID");
        l1.setFont(new Font("Segoe UI", Font.BOLD, 16));
        l1.setForeground(Color.WHITE);
        tf1 = new JTextField();
        tf1.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        bt1 = new JButton("Edit");
        bt2 = new JButton("Back"); 
        JButton[] buttons = {bt1, bt2};
        Color[] colors = {new Color(0, 153, 76), new Color(204, 51, 0)};
        for (int k = 0; k < buttons.length; k++) {
            buttons[k].setFont(new Font("Segoe UI", Font.BOLD, 16));
            buttons[k].setBackground(colors[k]);
            buttons[k].setForeground(Color.WHITE);
            buttons[k].setFocusPainted(false);
            buttons[k].addActionListener(this);
        }

        p1 = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(102, 204, 255), getWidth(), getHeight(), new Color(0, 102, 204));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        p1.setLayout(new GridLayout(1, 4, 15, 10)); 
        p1.add(l1);
        p1.add(tf1);
        p1.add(bt1);
        p1.add(bt2);

        setLayout(new BorderLayout(10, 10));
        add(sp, BorderLayout.CENTER);
        add(p1, BorderLayout.SOUTH);

        getContentPane().setBackground(new Color(60, 63, 65));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bt1) {
            try {
                int idno = Integer.parseInt(tf1.getText());
                new EditData(idno).setVisible(true);
                this.setVisible(false);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Please enter a valid ID");
            }
        }
        if (e.getSource() == bt2) { 
            this.setVisible(false);
            new home().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new SearchDataTableForEdit("rakesh").setVisible(true);
    }
}

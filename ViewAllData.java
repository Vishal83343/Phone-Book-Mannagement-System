package phonebook1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ViewAllData extends JFrame implements ActionListener {

    JTable table;
    JButton backButton;
    Font f;
    String columns[] = {"ID", "NAME", "NICK NAME", "PHONE", "MOBILE", "EMAIL", "ADDRESS", "COMPANY", "POSITION", "GROUP_NAME"};
    String data[][] = new String[100][10];  // Increased max rows for demo
    int i = 0, j = 0;

    public ViewAllData() {
        super("View All Contacts");

        // Frame settings
        setSize(1000, 500);
        setLocationRelativeTo(null);
        setResizable(true); // ✅ allow maximize/minimize
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        f = new Font("Segoe UI", Font.PLAIN, 16);

        // Fetch data from database
        try {
            ConnectionClass obj = new ConnectionClass();
            String q = "SELECT * FROM add_contact";
            ResultSet rs = obj.stm.executeQuery(q);

            while (rs.next()) {
                data[i][j++] = rs.getString("id");
                data[i][j++] = rs.getString("name");
                data[i][j++] = rs.getString("nickname");
                data[i][j++] = rs.getString("phone");
                data[i][j++] = rs.getString("mobile");
                data[i][j++] = rs.getString("email");
                data[i][j++] = rs.getString("address");
                data[i][j++] = rs.getString("company");
                data[i][j++] = rs.getString("position");
                data[i][j++] = rs.getString("group_name");
                i++;
                j = 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Table
        table = new JTable(data, columns);
        table.setFont(f);
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
        table.getTableHeader().setBackground(new Color(0, 102, 204));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane sp = new JScrollPane(table);

        // Back button
        backButton = new JButton("Back");
        backButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        backButton.setBackground(new Color(204, 51, 0));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.addActionListener(this);

        JPanel buttonPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(102, 204, 255), getWidth(), getHeight(), new Color(0, 102, 204));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        buttonPanel.add(backButton);

        // Layout
        setLayout(new BorderLayout(10, 10));
        add(sp, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        getContentPane().setBackground(new Color(60, 63, 65));
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            this.setVisible(false);
            new home().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new ViewAllData().setVisible(true);
    }
}

package phonebook1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class SearchDataTable extends JFrame implements ActionListener {
    String columns[] = {"ID", "Name", "Nick Name", "Phone", "Mobile", "Email", "Address", "Company", "Position", "Group Name"};
    String data[][] = new String[50][10];  
    JTable table;
    Font tableFont;
    JLabel lblEnterID;
    JTextField tfID;
    JButton btnEdit, btnBack;
    JPanel bottomPanel;

    SearchDataTable(String name1) {
        super("Contact Information");

        // Frame settings
        setSize(1000, 450);
        setLocationRelativeTo(null); 
        setResizable(true); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Table font
        tableFont = new Font("Segoe UI", Font.PLAIN, 16);

        // Fetch data from DB
        try {
            ConnectionClass obj = new ConnectionClass();
            String q = "SELECT * FROM add_contact WHERE name = '" + name1 + "'";
            ResultSet rs = obj.stm.executeQuery(q);
            int i = 0, j = 0;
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

        // Table setup
        table = new JTable(data, columns);
        table.setFont(tableFont);
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
        table.getTableHeader().setBackground(new Color(0, 120, 215));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane sp = new JScrollPane(table);
        add(sp, BorderLayout.CENTER);

        // Bottom panel with Edit + Back
        lblEnterID = new JLabel("Enter Contact ID:");
        lblEnterID.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblEnterID.setForeground(Color.WHITE);

        tfID = new JTextField();
        tfID.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        btnEdit = new JButton("Edit");
        btnBack = new JButton("Back");

        JButton[] buttons = {btnEdit, btnBack};
        Color[] btnColors = {new Color(0, 153, 76), new Color(204, 51, 0)};
        for (int k = 0; k < buttons.length; k++) {
            buttons[k].setFont(new Font("Segoe UI", Font.BOLD, 16));
            buttons[k].setBackground(btnColors[k]);
            buttons[k].setForeground(Color.WHITE);
            buttons[k].setFocusPainted(false);
            buttons[k].addActionListener(this);
        }

        bottomPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(102, 204, 255), getWidth(), getHeight(), new Color(0, 102, 204));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        bottomPanel.setLayout(new GridLayout(1, 4, 15, 10));
        bottomPanel.add(lblEnterID);
        bottomPanel.add(tfID);
        bottomPanel.add(btnEdit);
        bottomPanel.add(btnBack);

        add(bottomPanel, BorderLayout.SOUTH);

        getContentPane().setBackground(new Color(50, 50, 60)); 
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnEdit) {
            try {
                int id = Integer.parseInt(tfID.getText());
                new EditData(id).setVisible(true);
                this.setVisible(false);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid ID", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == btnBack) {
            this.setVisible(false);
            new home().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new SearchDataTable("").setVisible(true);
    }
}

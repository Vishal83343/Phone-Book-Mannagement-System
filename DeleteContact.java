package phonebook1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class DeleteContact extends JFrame implements ActionListener {

    String columns[] = {"ID", "NAME", "NICK NAME", "PHONE", "MOBILE", "EMAIL", "ADDRESS", "COMPANY", "POSITION", "GROUP_NAME"};
    String data[][] = new String[50][10]; // max 50 contacts
    int i = 0, j = 0;
    
    JTable table;
    JButton deleteButton, backButton;
    JLabel lTitle, l1;
    JTextField tf;
    JPanel pTitle, pInput;
    Font fTitle, fLabel;

    DeleteContact() {
        super("Delete Contact");

        setSize(900, 500);
        setLocationRelativeTo(null);
        setResizable(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        fTitle = new Font("Segoe UI", Font.BOLD, 32);
        fLabel = new Font("Segoe UI", Font.BOLD, 18);

        // Title
        lTitle = new JLabel("Delete Contact");
        lTitle.setHorizontalAlignment(JLabel.CENTER);
        lTitle.setForeground(Color.WHITE);
        lTitle.setFont(fTitle);

        pTitle = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0,0,new Color(0,150,255), getWidth(), getHeight(), new Color(0,204,255));
                g2.setPaint(gp);
                g2.fillRect(0,0,getWidth(),getHeight());
            }
        };
        pTitle.setLayout(new BorderLayout());
        pTitle.add(lTitle, BorderLayout.CENTER);
        pTitle.setPreferredSize(new Dimension(900,80));

        // Fetch data from DB
        try {
            ConnectionClass obj = new ConnectionClass();
            String q = "SELECT * FROM add_contact";
            ResultSet rs = obj.stm.executeQuery(q);
            while(rs.next()) {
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

            table = new JTable(data, columns);
            table.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            table.setRowHeight(25);
            table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
            table.getTableHeader().setBackground(new Color(0,102,204));
            table.getTableHeader().setForeground(Color.WHITE);

        } catch(Exception ex) {
            ex.printStackTrace();
        }

        JScrollPane sp = new JScrollPane(table);

        // Input panel
        l1 = new JLabel("Enter Contact ID to Delete");
        l1.setFont(fLabel);

        tf = new JTextField();
        tf.setFont(fLabel);

        deleteButton = new JButton("Delete");
        deleteButton.setFont(fLabel);
        deleteButton.setBackground(new Color(220,20,60));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);
        deleteButton.addActionListener(this);

        backButton = new JButton("Back");
        backButton.setFont(fLabel);
        backButton.setBackground(new Color(0,102,204));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.addActionListener(this);

        pInput = new JPanel();
        pInput.setBackground(new Color(230,230,250)); // light lavender
        pInput.setLayout(new GridLayout(1, 4, 15, 10));
        pInput.add(l1);
        pInput.add(tf);
        pInput.add(deleteButton);
        pInput.add(backButton);

        setLayout(new BorderLayout(10,10));
        add(pTitle, BorderLayout.NORTH);
        add(sp, BorderLayout.CENTER);
        add(pInput, BorderLayout.SOUTH);
    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == deleteButton) {
            int idno = Integer.parseInt(tf.getText());
            try {
                ConnectionClass obj = new ConnectionClass();
                String q = "DELETE FROM add_contact WHERE id="+idno;
                int res = obj.stm.executeUpdate(q);
                if(res == 1) {
                    JOptionPane.showMessageDialog(null, "Contact deleted successfully");
                } else {
                    JOptionPane.showMessageDialog(null, "Contact could not be deleted");
                }
                this.setVisible(false);
                new DeleteContact().setVisible(true); // refresh
            } catch(Exception ex) {
                ex.printStackTrace();
            }
        } else if(e.getSource() == backButton) {
            this.setVisible(false);
            new home().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new DeleteContact().setVisible(true);
    }
}

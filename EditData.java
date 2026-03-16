package phonebook1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class EditData extends JFrame implements ActionListener {

    JLabel lTitle, l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,lID;
    JTextField tf1,tf2,tf3,tf4,tf5,tf6,tf7,tf8,tf9,tfID;
    JButton btEdit,btBack;
    JPanel pTitle,pInput;
    Font fTitle,fLabel;

    EditData(int idno) {
        super("Edit Contact");

        setSize(650,750);
        setLocationRelativeTo(null);
        setResizable(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Fonts
        fTitle = new Font("Segoe UI", Font.BOLD, 36);
        fLabel = new Font("Segoe UI", Font.BOLD, 20);

        // Labels
        lTitle = new JLabel("Update Contact");
        lTitle.setHorizontalAlignment(JLabel.CENTER);
        lTitle.setFont(fTitle);
        lTitle.setForeground(Color.WHITE);

        lID = new JLabel("ID");
        l1 = new JLabel("Name");
        l2 = new JLabel("Nick Name");
        l3 = new JLabel("Phone No");
        l4 = new JLabel("Mobile No");
        l5 = new JLabel("Email");
        l6 = new JLabel("Address");
        l7 = new JLabel("Company");
        l8 = new JLabel("Position");
        l9 = new JLabel("Group Name");

        // TextFields
        tfID = new JTextField();
        tf1 = new JTextField();
        tf2 = new JTextField();
        tf3 = new JTextField();
        tf4 = new JTextField();
        tf5 = new JTextField();
        tf6 = new JTextField();
        tf7 = new JTextField();
        tf8 = new JTextField();
        tf9 = new JTextField();
        tfID.setEditable(false);

        // Buttons
        btEdit = new JButton("Edit Contact");
        btBack = new JButton("Back");
        btEdit.setFont(fLabel);
        btBack.setFont(fLabel);
        btEdit.setBackground(new Color(0,120,215));
        btEdit.setForeground(Color.WHITE);
        btBack.setBackground(new Color(220,20,60));
        btBack.setForeground(Color.WHITE);
        btEdit.setFocusPainted(false);
        btBack.setFocusPainted(false);
        btEdit.addActionListener(this);
        btBack.addActionListener(this);

        // Title Panel with Gradient
        pTitle = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0,0,new Color(0,150,255),getWidth(),getHeight(), new Color(0,204,255));
                g2.setPaint(gp);
                g2.fillRect(0,0,getWidth(),getHeight());
            }
        };
        pTitle.setLayout(new BorderLayout());
        pTitle.add(lTitle, BorderLayout.CENTER);
        pTitle.setPreferredSize(new Dimension(650, 90));

        // Input Panel
        pInput = new JPanel();
        pInput.setBackground(new Color(230,230,250)); // light lavender
        pInput.setLayout(new GridLayout(11,2,15,15));
        pInput.add(lID); pInput.add(tfID);
        pInput.add(l1); pInput.add(tf1);
        pInput.add(l2); pInput.add(tf2);
        pInput.add(l3); pInput.add(tf3);
        pInput.add(l4); pInput.add(tf4);
        pInput.add(l5); pInput.add(tf5);
        pInput.add(l6); pInput.add(tf6);
        pInput.add(l7); pInput.add(tf7);
        pInput.add(l8); pInput.add(tf8);
        pInput.add(l9); pInput.add(tf9);
        pInput.add(btEdit); pInput.add(btBack);

        // Set fonts for labels
        JLabel[] labels = {lID,l1,l2,l3,l4,l5,l6,l7,l8,l9};
        for(JLabel lbl: labels) lbl.setFont(fLabel);

        // Fetch data from DB
        try {
            ConnectionClass obj = new ConnectionClass();
            String q = "SELECT * FROM add_contact WHERE id = '"+idno+"'";
            ResultSet rs = obj.stm.executeQuery(q);
            if(rs.next()) {
                tfID.setText(rs.getString("id"));
                tf1.setText(rs.getString("name"));
                tf2.setText(rs.getString("nickname"));
                tf3.setText(rs.getString("phone"));
                tf4.setText(rs.getString("mobile"));
                tf5.setText(rs.getString("email"));
                tf6.setText(rs.getString("address"));
                tf7.setText(rs.getString("company"));
                tf8.setText(rs.getString("position"));
                tf9.setText(rs.getString("group_name"));
            }
        } catch(Exception ex) { ex.printStackTrace(); }

        // Layout
        setLayout(new BorderLayout(10,20));
        add(pTitle, BorderLayout.NORTH);
        add(pInput, BorderLayout.CENTER);
    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==btEdit) {
            int Cid = Integer.parseInt(tfID.getText());
            String name = tf1.getText();
            String nickname = tf2.getText();
            String phone = tf3.getText();
            String mobile = tf4.getText();
            String email = tf5.getText();
            String address = tf6.getText();
            String company = tf7.getText();
            String position = tf8.getText();
            String groupname = tf9.getText();

            try {
                ConnectionClass obj = new ConnectionClass();
                String q = "UPDATE add_contact SET name='"+name+"', nickname='"+nickname+"', phone='"+phone+
                           "', mobile='"+mobile+"', email='"+email+"', address='"+address+"', company='"+company+
                           "', position='"+position+"', group_name='"+groupname+"' WHERE id='"+Cid+"'";
                int aa = obj.stm.executeUpdate(q);
                if(aa==1) {
                    JOptionPane.showMessageDialog(null,"Data Updated Successfully");
                    this.setVisible(false);
                    new SearchDataTableForEdit(name).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null,"Please fill all details carefully");
                }
            } catch(Exception ex) { ex.printStackTrace(); }
        }

        if(e.getSource()==btBack) {
            this.setVisible(false);
            new home().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new EditData(1).setVisible(true);
    }
}

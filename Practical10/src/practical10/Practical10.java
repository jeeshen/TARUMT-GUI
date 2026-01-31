package practical10;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Practical10 extends JFrame {

    private String host = "jdbc:derby://localhost:1527/collegedb";
    private String user = "nbuser";
    private String password = "nbuser";
    private String tableName = "Programme";
    private Connection conn;
    private PreparedStatement stmt;
    private String sqlString;
    private ResultSet rs;
    private JTextField code = new JTextField();
    private JTextField name = new JTextField();
    private JTextField faculty = new JTextField();
    private JButton firstButton = new JButton("First");
    private JButton previousButton = new JButton("Previous");
    private JButton nextButton = new JButton("Next");
    private JButton lastButton = new JButton("Last");
    
    public Practical10() {
        JPanel jpText = new JPanel(new GridLayout(3,2));
        jpText.add(new JLabel("Programme Code"));
        jpText.add(code);
        jpText.add(new JLabel("Programme Name"));
        jpText.add(name);
        jpText.add(new JLabel("Faculty"));
        jpText.add(faculty);
        
        add(jpText);
        
        JPanel jpButton = new JPanel();
        jpButton.add(firstButton);
        jpButton.add(previousButton);
        jpButton.add(nextButton);
        jpButton.add(lastButton);
        
        add(jpButton, BorderLayout.SOUTH);
        
        ButtonListener listener = new ButtonListener();
        firstButton.addActionListener(listener);
        previousButton.addActionListener(listener);
        nextButton.addActionListener(listener);
        lastButton.addActionListener(listener);
        
        setTitle("Show Record");
        pack();
        setVisible(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public void displayRecord() {
        try {
            code.setText(rs.getString("Code"));
            name.setText(rs.getString("Name"));
            faculty.setText(rs.getString("Faculty"));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No records", "ERROR", JOptionPane.ERROR_MESSAGE);
        }

    }
    
    private void createConnection() {
        try {
            conn = DriverManager.getConnection(host, user, password);
            sqlString = "SELECT * FROM "+tableName;
            stmt = conn.prepareStatement(sqlString, ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_UPDATABLE);
            rs = stmt.executeQuery();
        } catch (SQLException e) {
            
        }
    }
    
    private class ButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                if (e.getSource() == firstButton) {
                    rs.first();
                } else if (e.getSource() == nextButton) {
                    rs.next();
                } else if (e.getSource() == previousButton) {
                    rs.previous();
                } else if (e.getSource() == lastButton) {
                    rs.last();
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public static void main(String[] args) {
        new Practical10();
    }
    
}

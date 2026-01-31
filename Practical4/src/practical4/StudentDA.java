/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practical4;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.*;
/**
 *
 * @author htbac
 */
public class StudentDA extends JFrame{
    
    private String host = "jdbc:derby://localhost:1527/collegedb";
    private String user = "nbuser";
    private String password = "nbuser";
    private String tableName = "Student";
    private Connection conn;
    private PreparedStatement stmt;
    
    private JLabel label1 = new JLabel("Student ID");
    private JLabel label2 = new JLabel("Student IC");
    private JLabel label3 = new JLabel("Student Name");
    private JLabel label4 = new JLabel("Level");
    private JLabel label5 = new JLabel("Progamme Code");
    private JLabel label6 = new JLabel("Year");
    
    private JTextField inputID = new JTextField();
    private JTextField inputIC = new JTextField();
    private JTextField inputName = new JTextField();
    private JTextField inputLevel = new JTextField();
    private JTextField inputProgramme = new JTextField();
    private JTextField inputYear = new JTextField();
    
    private JButton createButton = new JButton("Create");
    private JButton retrieveButton = new JButton("Retrieve");
    private JButton updateButton = new JButton("Update");
    private JButton deleteButton = new JButton("Delete");
    
    public StudentDA() {
        
        JPanel panel1 = new JPanel();
        panel1.setLayout(new GridLayout(6,2,5,5));
        panel1.add(label1);
        panel1.add(inputID);
        panel1.add(label2);
        panel1.add(inputIC);
        panel1.add(label3);
        panel1.add(inputName);
        panel1.add(label4);
        panel1.add(inputLevel);
        panel1.add(label5);
        panel1.add(inputProgramme);
        panel1.add(label6);
        panel1.add(inputYear);
        
        JPanel panel2 = new JPanel();
        panel2.setLayout(new FlowLayout());
        panel2.add(createButton);
        panel2.add(retrieveButton);
        panel2.add(updateButton);
        panel2.add(deleteButton);
        
        add(panel1, BorderLayout.CENTER);
        add(panel2, BorderLayout.SOUTH);
        
        pack();
        setSize(500,300);
        setTitle("Student CRUD");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        
        createButton.addActionListener(new AddListener());
        retrieveButton.addActionListener(new RetrieveListener());
        updateButton.addActionListener(new UpdateListener());
        deleteButton.addActionListener(new DeleteListener());
        createConnection();
    }
    
    public class AddListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {     
            String id = inputID.getText();
            ResultSet rs = selectSet(id);
            try {
                if (!rs.next()) {
                    String insertStr = "INSERT INTO " + tableName + " VALUES(?, ?, ?, ?, ?, ?)";
                    stmt = conn.prepareStatement(insertStr);
                    stmt.setString(1, id);
                    stmt.setString(2, inputIC.getText());
                    stmt.setString(3, inputName.getText());
                    stmt.setString(4, inputLevel.getText());
                    stmt.setString(5, inputProgramme.getText());
                    stmt.setString(6, inputYear.getText());
                    stmt.executeUpdate();
                    JOptionPane.showMessageDialog(null, "New student added!");
                    clearText();
                }
                else {
                    JOptionPane.showMessageDialog(null, "The data existed!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }catch (SQLException ex){
                JOptionPane.showMessageDialog(null, "The data existed: "+ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public class RetrieveListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {     
            String code = inputID.getText();
            ResultSet rs = selectSet(code);
            try {
                if (!rs.next()) {
                    JOptionPane.showMessageDialog(null, "No such student!", "Error", JOptionPane.ERROR_MESSAGE);
                }
                else {
                    inputID.setText(rs.getString("ID"));
                    inputIC.setText(rs.getString("IC"));
                    inputName.setText(rs.getString("Name"));
                    inputLevel.setText(rs.getString("Level"));
                    inputProgramme.setText(rs.getString("ProgrammeCode"));
                    inputYear.setText(rs.getString("YR"));
                }
            }catch (SQLException ex){
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public class UpdateListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {     
            String code = inputID.getText();
            ResultSet rs = selectSet(code);
            try {
                if (rs.next()) {
                    String updateStr = "UPDATE " + tableName + " SET IC = ?, Name = ?, Level = ?, ProgrammeCode = ?, YR = ? WHERE ID = ?";
                    stmt = conn.prepareStatement(updateStr);
                    stmt.setString(1, inputIC.getText());
                    stmt.setString(2, inputName.getText());
                    stmt.setString(3, inputLevel.getText());
                    stmt.setString(4, inputProgramme.getText());
                    stmt.setString(5, inputYear.getText());
                    stmt.setString(6, code);
                    stmt.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Student updated!");
                    clearText();
                }
                else {
                    JOptionPane.showMessageDialog(null, "No such student!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }catch (SQLException ex){
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public class DeleteListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {     
            String code = inputID.getText();
            ResultSet rs = selectSet(code);
            try {
                if (rs.next()) {
                    int option = JOptionPane.showConfirmDialog(null, "Are you sure? ");
                    if (option == JOptionPane.YES_OPTION) {
                        String deleteStr = "DELETE FROM " + tableName + " WHERE ID = ?";
                        stmt = conn.prepareStatement(deleteStr);
                        stmt.setString(1, code);
                        stmt.executeUpdate();
                        JOptionPane.showMessageDialog(null, "Student deleted!");
                        clearText();
                    }
                }
                else {
                    JOptionPane.showMessageDialog(null, "No such student!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }catch (SQLException ex){
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void createConnection() {
        try {
            conn = DriverManager.getConnection(host, user, password);
            System.out.println("***TRACE: Connection established.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public ResultSet selectSet(String code) {
        String sqlStmt = "SELECT * FROM "+ tableName + " WHERE ID = ?";
        ResultSet rs = null;
        
        try{
            stmt = conn.prepareStatement(sqlStmt);
            stmt.setString(1, code);
            rs = stmt.executeQuery();
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Failed to execute SQL: "+ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return rs;
    }
    
    public void clearText() {
        inputID.setText("");
        inputIC.setText("");
        inputName.setText("");
        inputLevel.setText("");
        inputProgramme.setText("");
        inputYear.setText("");
    }
}

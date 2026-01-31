/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practical4;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
/**
 *
 * @author htbac
 */
public class SimpleCRUD extends JFrame{
    private JLabel label1 = new JLabel("Code");
    private JLabel label2 = new JLabel("Name");
    private JLabel label3 = new JLabel("Programme");
    
    private JTextField inputCode = new JTextField();
    private JTextField inputName = new JTextField();
    private JTextField inputProgramme = new JTextField();
    
    private JButton createButton = new JButton("Create");
    private JButton retrieveButton = new JButton("Retrieve");
    private JButton updateButton = new JButton("Update");
    private JButton deleteButton = new JButton("Delete");
    
    private String host = "jdbc:derby://localhost:1527/collegedb";
    private String user = "nbuser";
    private String password = "nbuser";
    private String table = "Programme";
    private Connection conn;
    private PreparedStatement statement;
    
    public SimpleCRUD() {
        createButton.addActionListener(new AddListener());
        retrieveButton.addActionListener(new RetrieveListener());
        updateButton.addActionListener(new UpdateListener());
        deleteButton.addActionListener(new DeleteListener());
        
        JPanel panel1 = new JPanel();
        panel1.setLayout(new GridLayout(3,2,5,5));
        panel1.add(label1);
        panel1.add(inputCode);
        panel1.add(label2);
        panel1.add(inputName);
        panel1.add(label3);
        panel1.add(inputProgramme);
        
        JPanel panel2 = new JPanel();
        panel2.setLayout(new FlowLayout());
        panel2.add(createButton);
        panel2.add(retrieveButton);
        panel2.add(updateButton);
        panel2.add(deleteButton);
        
        add(panel1, BorderLayout.CENTER);
        add(panel2, BorderLayout.SOUTH);
        
        pack();
        setSize(400,250);
        setTitle("Simple CRUD");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        
        createConnection();
    }
    
    public void createConnection() {
        try {
            conn = DriverManager.getConnection(host,user,password);
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Failed to connect to SQL: "+ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public class AddListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {     
            String code = inputCode.getText();
            ResultSet rs = selectSet(code);
            try {
                if (!rs.next()) {
                    String insertStr = "INSERT INTO " + table + " VALUES(?, ?, ?)";
                    statement = conn.prepareStatement(insertStr);
                    statement.setString(1, code);
                    statement.setString(2, inputName.getText());
                    statement.setString(3, inputProgramme.getText());
                    statement.executeUpdate();
                    JOptionPane.showMessageDialog(null, "New programme added");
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
        public void actionPerformed(ActionEvent e) {     
            String code = inputCode.getText();
            ResultSet rs = selectSet(code);
            try {
                if (!rs.next()) {
                    JOptionPane.showMessageDialog(null, "No such programme code!", "Error", JOptionPane.ERROR_MESSAGE);
                }
                else {
                    inputName.setText(rs.getString("Name"));
                    inputProgramme.setText(rs.getString("Faculty"));
                }
            }catch (SQLException ex){
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public class UpdateListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {     
            String code = inputCode.getText();
            ResultSet rs = selectSet(code);
            try {
                if (rs.next()) {
                    String updateStr = "UPDATE " + table + " SET Name = ?, Faculty = ? WHERE Code = ?";
                    statement = conn.prepareStatement(updateStr);
                    statement.setString(1, inputName.getText());
                    statement.setString(2, inputProgramme.getText());
                    statement.setString(3, code);
                    statement.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Programme updated");
                    clearText();
                }
                else {
                    JOptionPane.showMessageDialog(null, "No such programme code!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }catch (SQLException ex){
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public class DeleteListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {     
            String code = inputCode.getText();
            ResultSet rs = selectSet(code);
            try {
                if (rs.next()) {
                    int option = JOptionPane.showConfirmDialog(null, "Are you sure? ");
                    if (option == JOptionPane.YES_OPTION) {
                        String deleteStr = "DELETE FROM " + table + " WHERE Code = ?";
                        statement = conn.prepareStatement(deleteStr);
                        statement.setString(1, code);
                        statement.executeUpdate();
                        JOptionPane.showMessageDialog(null, "Programme deleted!");
                        clearText();
                    }
                }
                else {
                    JOptionPane.showMessageDialog(null, "No such programme code!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }catch (SQLException ex){
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
        
    public void clearText() {
        inputCode.setText("");
        inputName.setText("");
        inputProgramme.setText("");
    }
    
    public ResultSet selectSet(String code) {
        String sqlStmt = "SELECT * FROM "+ table + " WHERE CODE = ?";
        ResultSet rs = null;
        
        try{
            statement = conn.prepareStatement(sqlStmt);
            statement.setString(1, code);
            rs = statement.executeQuery();
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Failed to execute SQL: "+ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return rs;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        new SimpleCRUD();
    }
    
}

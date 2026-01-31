package practical4;

import java.sql.*;
import javax.swing.*;

public class ProgrammeDA {
    private String host = "jdbc:derby://localhost:1527/collegedb";
    private String user = "nbuser";
    private String password = "nbuser";
    private String tableName = "Programme";
    private Connection conn;
    private PreparedStatement stmt;
    
    public ProgrammeDA() {
        createConnection();
    }
    
    public Programme getRecord(String code) {
        String queryStr = "SELECT * FROM " + tableName + " WHERE Code = ?";
        Programme programme = null;
        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, code);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                programme = new Programme(code, rs.getString("Name"), rs.getString("Faculty"));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
        }
        return programme;
    }
    
    public boolean addRecord(String code, String name, String programme) {
        String insertStr = "INSERT INTO "+ tableName+ " VALUES(?, ?, ?)";
        boolean success = false;
        try {
            stmt = conn.prepareStatement(insertStr);
            stmt.setString(1, code);
            stmt.setString(2, name);
            stmt.setString(3, programme);
            stmt.executeUpdate();
            success = true;
            JOptionPane.showMessageDialog(null, "New programme added!");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "The data existed: "+ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return success;
    }
    
    public boolean deleteRecord(String code) {
        String deleteStr = "DELETE FROM "+ tableName+ " WHERE Code = ?";
        boolean success = false;
        try {
            int option = JOptionPane.showConfirmDialog(null, "Are you sure? ");
            if (option == JOptionPane.YES_OPTION) {
                stmt = conn.prepareStatement(deleteStr);
                stmt.setString(1, code);
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(null, "Programme deleted!");
                success = true;
            }
        }catch (SQLException ex){
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return success;
    }
    
    public boolean updateRecord(String code, String name, String faculty) {
        String updateStr = "UPDATE "+ tableName+ " SET Name = ?, Faculty = ? WHERE Code = ?";
        boolean success = false;
        try {
            stmt = conn.prepareStatement(updateStr);
            stmt.setString(1, name);
            stmt.setString(2, faculty);
            stmt.setString(3, code);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Programme updated");
        }catch (SQLException ex){
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return success;
    }
    
    private void createConnection() {
        try {
            conn = DriverManager.getConnection(host, user, password);
            System.out.println("***TRACE: Connection established.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void shutDown() {
        if (conn != null)
            try {
            conn.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
        }
    }
}

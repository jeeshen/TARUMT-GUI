package practical9;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;

public class Practical94 extends JFrame {
    JLabel label1 = new JLabel("Name");
    JLabel label2 = new JLabel("ID");
    JLabel label3 = new JLabel("Programme");
    JLabel label4 = new JLabel("Software");
    JTextField inputName = new JTextField();
    JTextField inputID = new JTextField();
    
    private JComboBox<String> programmeComboBox;
    private String[] programmes = {"DIA2", "DIB2", "DIT2", "DST2"};
    private String[] software = {"Windows 8", "Windows 10", "Visual Studio 2015", "SQL Server"};
    private JList<String> softwareList;
    
    JButton button1 = new JButton("Confirm");
    JButton button2 = new JButton("Clear");
    JButton button3 = new JButton("Exit");
    
    public Practical94() {
        JPanel panel1 = new JPanel(new GridLayout(2, 2));
        panel1.add(label1);
        panel1.add(inputName);
        panel1.add(label2);
        panel1.add(inputID);
         
        JPanel panel2 = new JPanel(new GridLayout(2, 1));
        panel2.add(label3);
        programmeComboBox = new JComboBox<>(programmes);
        programmeComboBox.setSelectedIndex(-1);
        panel2.add(programmeComboBox);
        
        JPanel panel3 = new JPanel(new BorderLayout());
        panel3.add(label4, BorderLayout.NORTH);
        softwareList = new JList<>(software);
        softwareList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane scrollPane = new JScrollPane(softwareList);
        panel3.add(scrollPane, BorderLayout.CENTER);
        
        JPanel panel4 = new JPanel(new FlowLayout());
        panel4.add(button1);
        panel4.add(button2);
        panel4.add(button3);
        
        add(panel1, BorderLayout.NORTH);
        add(panel2, BorderLayout.WEST);
        add(panel3, BorderLayout.EAST);
        add(panel4, BorderLayout.SOUTH);
        
        button1.addActionListener(new ConfirmListener());
        button2.addActionListener(new ClearListener());
        button3.addActionListener(new ExitListener());
        
        setLocationRelativeTo(null);
        setVisible(true);
        setTitle("Software CheckOut System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
    }
    
    public static void main(String[] args) {
        new Practical94();
    }
    
    private class ConfirmListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String name = inputName.getText();
            String id = inputID.getText();
            Object selectedProgramme = programmeComboBox.getSelectedItem();
            java.util.List<String> selectedSoftware = softwareList.getSelectedValuesList();
            
            if (name.isEmpty() || id.isEmpty() || selectedProgramme == null || selectedSoftware.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all fields and select at least one software.");
                return;
            }
            
            SoftwareCheckOut sco = new SoftwareCheckOut(
                name,
                id,
                selectedProgramme.toString(),
                selectedSoftware
            );
            
            JFrame subFrame = new JFrame("Summary");
            subFrame.add(new SummaryPanel(sco));
            subFrame.setSize(300, 300);
            subFrame.setLocationRelativeTo(null);
            subFrame.setVisible(true);
        }
    }
    
    private void clearText() {
        inputName.setText("");
        inputID.setText("");
        programmeComboBox.setSelectedIndex(-1);
        softwareList.clearSelection();
    }
    
    private class ClearListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            clearText();
        }
    }
    
    private class ExitListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            System.exit(0);
        }
    }
}

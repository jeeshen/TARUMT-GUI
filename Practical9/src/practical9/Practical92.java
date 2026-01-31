package practical9;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Practical92 extends JFrame {
    JLabel label1 = new JLabel("Name");
    JLabel label2 = new JLabel("ID");
    JLabel label3 = new JLabel("Programme");
    JLabel label4 = new JLabel("Software");
    JTextField inputName = new JTextField();
    JTextField inputID = new JTextField();
    
    private JComboBox<String> programmeComboBox;
    private String[] programmes = {"DIA2", "DIB2", "DIT2", "DST2"};
    private String[] software = {"Windows 8", "Windows 10", "Visual Studio 2015", "SQL Server"};
    private JCheckBox[] jSoftware = new JCheckBox[software.length];
    
    JButton button1 = new JButton("Confirm");
    JButton button2 = new JButton("Clear");
    JButton button3 = new JButton("Exit");
    
    public Practical92() {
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
        
        JPanel panel3 = new JPanel(new GridLayout(5, 1));
        panel3.add(label4);
        for (int i = 0; i < software.length; i++) {
            jSoftware[i] = new JCheckBox(software[i]);
            panel3.add(jSoftware[i]);
        }
        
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
        setTitle("CheckOutSystem - ComboBox Version");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
    }
    
    public static void main(String[] args) {
        new Practical92();
    }
    
    private class ConfirmListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String message = "Name: " + inputName.getText();
            message += "\nID: " + inputID.getText();
            
            Object selectedProgramme = programmeComboBox.getSelectedItem();
            if (selectedProgramme != null) {
                message += "\nProgramme: " + selectedProgramme.toString();
            } else {
                message += "\nProgramme: (Not selected)";
            }
            
            message += "\nSoftware Selected:";
            for (int i = 0; i < jSoftware.length; ++i) {
                if (jSoftware[i].isSelected()) {
                    message += "\n- " + software[i];
                }
            }
            
            message += "\n\nIs the information correct?";
            int confirmVal = JOptionPane.showConfirmDialog(null, message, "Check Information", JOptionPane.INFORMATION_MESSAGE);
            if (confirmVal == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(null, "Thank you");
                clearText();
            }
        }
    }
    
    private void clearText() {
        inputName.setText("");
        inputID.setText("");
        programmeComboBox.setSelectedIndex(-1);
        for (int i = 0; i < jSoftware.length; i++) {
            jSoftware[i].setSelected(false);
        }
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

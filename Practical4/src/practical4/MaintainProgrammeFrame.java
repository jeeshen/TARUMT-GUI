package practical4;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class MaintainProgrammeFrame extends JFrame {

    private MaintainProgrammeControl progControl;
    private JTextField jtfCode = new JTextField();
    private JTextField jtfName = new JTextField();
    private JTextField jtfFaculty = new JTextField();
    private JButton jbtAdd = new JButton("Create");
    private JButton jbtRetrieve = new JButton("Retrieve");
    private JButton jbtUpdate = new JButton("Update");
    private JButton jbtDelete = new JButton("Delete");
    private Connection conn;
    private PreparedStatement statement;

    public MaintainProgrammeFrame() {
        progControl = new MaintainProgrammeControl();
        
        JPanel jpCenter = new JPanel(new GridLayout(3, 2));
        jpCenter.add(new JLabel("Programme Code"));
        jpCenter.add(jtfCode);
        jpCenter.add(new JLabel("Programme Name"));
        jpCenter.add(jtfName);
        jpCenter.add(new JLabel("Faculty"));
        jpCenter.add(jtfFaculty);
        add(jpCenter);

        JPanel jpSouth = new JPanel();
        jpSouth.add(jbtAdd);
        jpSouth.add(jbtRetrieve);
        jpSouth.add(jbtUpdate);
        jpSouth.add(jbtDelete);
        add(jpSouth, BorderLayout.SOUTH);

        jbtRetrieve.addActionListener(new RetrieveListener());
        jbtAdd.addActionListener(new AddListener());
        jbtDelete.addActionListener(new DeleteListener());
        jbtUpdate.addActionListener(new UpdateListener());
        
        setTitle("Programme CRUD");
        setSize(600, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private class RetrieveListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            String code = jtfCode.getText();
            Programme programme = progControl.selectRecord(code);
            if (programme != null) {
                jtfName.setText(programme.getName());
                jtfFaculty.setText(programme.getFaculty());
            } else {
                JOptionPane.showMessageDialog(null, "No such programme code.", "RECORD NOT FOUND", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public class AddListener implements ActionListener {
        
        @Override
        public void actionPerformed(ActionEvent e) {     
            String code = jtfCode.getText();
            Programme programme = progControl.selectRecord(code);
            if (programme == null) {
                progControl.addRecord(code, jtfName.getText(), jtfFaculty.getText());
                clearText();
            }
            else {
                JOptionPane.showMessageDialog(null, "The data existed!", "Error", JOptionPane.ERROR_MESSAGE);
                clearText();
            }
        }
    }
    
    public class DeleteListener implements ActionListener {
        
        @Override
        public void actionPerformed(ActionEvent e) {     
            String code = jtfCode.getText();
            Programme programme = progControl.selectRecord(code);
            if (programme != null) {
                progControl.deleteRecord(code);
                clearText();
            }
            else {
                JOptionPane.showMessageDialog(null, "The code doesnt exist!", "Error", JOptionPane.ERROR_MESSAGE);
                clearText();
            }
        }
    }
    
    public class UpdateListener implements ActionListener {
        
        @Override
        public void actionPerformed(ActionEvent e) {     
            String code = jtfCode.getText();
            Programme programme = progControl.selectRecord(code);
            if (programme != null) {
                progControl.updateRecord(code, jtfName.getText(), jtfFaculty.getText());
                clearText();
            }
            else {
                JOptionPane.showMessageDialog(null, "The code doesnt exist!", "Error", JOptionPane.ERROR_MESSAGE);
                clearText();
            }
        }
    }
    
    public void clearText() {
        jtfCode.setText("");
        jtfName.setText("");
        jtfFaculty.setText("");
    }
}

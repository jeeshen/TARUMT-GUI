/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practical4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 *
 * @author htbac
 */
public class FourTierApp extends JFrame{
    
    private JButton programmeBut = new JButton("Maintain Programme");
    private JButton studentBut = new JButton("Maintain Student");
    
    public FourTierApp(){
        
        setLayout(new GridLayout(2,2));
        add(programmeBut);
        add(studentBut);
        
        programmeBut.addActionListener(new MaintainListener());
        studentBut.addActionListener(new MaintainListener());
        
        pack();
        setTitle("Maintain Information");
        setSize(600, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    
    private class MaintainListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == programmeBut) {
                new MaintainProgrammeFrame();
            }
            else {
                new FourTierApp();
            }
        }
    }
    public static void main(String[] args) {
        new FourTierApp();
    }
}

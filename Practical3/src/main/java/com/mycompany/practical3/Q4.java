/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practical3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 *
 * @author htbac
 */
public class Q4 extends JFrame{
    private JLabel label1 = new JLabel("Enter your password");
    private JTextField passwordInput = new JTextField(10);
    private JButton submitButton = new JButton("Submit");
    private JLabel label2 = new JLabel(" ");
    
    public Q4() {
        setLayout(new BorderLayout());
        
        JPanel panel1 = new JPanel();
        panel1.add(label1, BorderLayout.NORTH);
        
        JPanel panel2 = new JPanel();
        panel2.setLayout(new GridLayout(2,1,5,5));
        panel2.add(passwordInput);
        panel2.add(submitButton);
        panel1.add(panel2, BorderLayout.EAST);
        
        submitButton.addActionListener(new ButtonListener());
        add(panel1, BorderLayout.CENTER);
        add(label2, BorderLayout.SOUTH);
        
        pack();
        setSize(400,150);
        setTitle("Set Password");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new Q4();
    }
    
    private class ButtonListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
            String password = passwordInput.getText();
            try {
                new Password(password);
                label2.setText("Congratulations! Your password is valid.");
                label2.setForeground(Color.GREEN);
            }
            catch (InvalidPasswordException ex) {
                label2.setText(ex.getMessage());
                label2.setForeground(Color.RED);
            }
        }
    }
}

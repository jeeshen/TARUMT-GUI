/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.practical2;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 *
 * @author htbac
 */
public class Q1 extends JFrame{
    private JButton redButton = new JButton("Red");
    private JButton greenButton = new JButton("Green");
    private JButton blueButton = new JButton("Blue");
    private JLabel color = new JLabel("COLOR");
    
    public Q1() {
        JPanel panel1 = new JPanel();
        
        color.setFont(new Font("Times New Roman", Font.BOLD, 30));
        color.setHorizontalAlignment(JLabel.CENTER);
        panel1.add(redButton);
        panel1.add(greenButton);
        panel1.add(blueButton);
        
        add(color, BorderLayout.CENTER);
        add(panel1, BorderLayout.SOUTH);
        
        redButton.addActionListener(new RedButtonListener());
        greenButton.addActionListener(new GreenButtonListener());
        blueButton.addActionListener(new BlueButtonListener());
        
        setSize(300,150);
        setTitle("Primary Colors");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new Q1();
    }
    
    private class RedButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            color.setForeground(Color.RED);
        }
    }
    
    private class GreenButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            color.setForeground(Color.GREEN);
        }
    }
    
    private class BlueButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            color.setForeground(Color.BLUE);
        }
    }
}


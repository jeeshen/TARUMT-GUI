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
public class Q2 extends JFrame{
    private JButton redButton = new JButton("Red");
    private JButton greenButton = new JButton("Green");
    private JButton blueButton = new JButton("Blue");
    private JLabel color = new JLabel("COLOR");
    
    public Q2() {
        JPanel panel1 = new JPanel();
        
        color.setFont(new Font("Times New Roman", Font.BOLD, 30));
        color.setHorizontalAlignment(JLabel.CENTER);
        panel1.add(redButton);
        panel1.add(greenButton);
        panel1.add(blueButton);
        
        add(color, BorderLayout.CENTER);
        add(panel1, BorderLayout.SOUTH);
        
        redButton.addActionListener(new ButtonListener());
        greenButton.addActionListener(new ButtonListener());
        blueButton.addActionListener(new ButtonListener());
        
        setSize(300,150);
        setTitle("Primary Colors");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new Q2();
    }
    
    private class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == redButton) {
                color.setForeground(Color.RED);
            }
            else if (e.getSource() == greenButton) {
                color.setForeground(Color.GREEN);
            }
            else {
                color.setForeground(Color.BLUE);
            }
        }
    }
}


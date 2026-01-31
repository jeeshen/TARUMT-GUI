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
public class Q3 extends JFrame{
    private JButton redButton = new JButton("Red");
    private JButton greenButton = new JButton("Green");
    private JButton blueButton = new JButton("Blue");
    private JLabel color = new JLabel("COLOR");
    
    public Q3() {
        JPanel panel1 = new JPanel();
        
        color.setFont(new Font("Times New Roman", Font.BOLD, 30));
        color.setHorizontalAlignment(JLabel.CENTER);
        panel1.add(redButton);
        panel1.add(greenButton);
        panel1.add(blueButton);
        
        add(color, BorderLayout.CENTER);
        add(panel1, BorderLayout.SOUTH);
        
        redButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                color.setForeground(Color.RED);
            }
        });
        greenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                color.setForeground(Color.GREEN);
            }
        });
        blueButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                color.setForeground(Color.BLUE);
            }
        });
        
        setSize(300,150);
        setTitle("Primary Colors");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new Q3();
    }
}


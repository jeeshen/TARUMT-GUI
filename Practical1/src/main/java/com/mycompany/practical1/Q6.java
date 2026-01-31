/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practical1;
import java.awt.*;
import javax.swing.*;

/**
 *
 * @author htbac
 */
public class Q6 extends JFrame{
    
    public Q6() {
        setLayout(new BorderLayout());
        
        JPanel p1 = new JPanel(new GridLayout(1,2));
        p1.add(new JButton("Hi"));
        p1.add(new JButton("Hi2"));
        
        JPanel p2 = new JPanel(new GridLayout(1,2));
        p2.add(new JButton("Hi"));
        p2.add(new JButton("Hi2"));
        
        add(p1, BorderLayout.SOUTH);
        add(p2, BorderLayout.CENTER);
        
        setSize(500,250);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public static void main(String[] args) {        
        new Q6();
    }
}

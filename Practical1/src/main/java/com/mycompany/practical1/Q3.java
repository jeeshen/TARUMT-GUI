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
public class Q3 extends JFrame{
    
    public Q3() {
        setLayout(new FlowLayout(FlowLayout.LEFT,10,20));
        setTitle("Student Information");
        add(new JLabel("Registration Number"));
        add(new JTextField(10));
        add(new JLabel("Name"));
        add(new JTextField(30));
        add(new JLabel("Programme Code"));
        add(new JTextField(6));
        add(new JButton("Submit"));
        
        setSize(1000,250);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public static void main(String[] args) {        
        new Q3();
    }
}

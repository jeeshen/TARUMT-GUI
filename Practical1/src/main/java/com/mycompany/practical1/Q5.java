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
public class Q5 extends JFrame{
    
    public Q5() {
        setLayout(new FlowLayout());
        JPanel p1 = new JPanel();
        p1.add(new JButton("Hi"));
        p1.add(new JButton("Hi2"));
        JPanel p2 = new JPanel();
        p2.add(new JButton("Hi"));
        p2.add(new JButton("Hi2"));
        
        add(p1);
        add(p2);
        setSize(500,250);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public static void main(String[] args) {        
        new Q5();
    }
}

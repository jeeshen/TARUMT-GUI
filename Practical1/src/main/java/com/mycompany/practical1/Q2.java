/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.practical1;
import javax.swing.JFrame;
import javax.swing.JButton;

/**
 *
 * @author htbac
 */

public class Q2 extends JFrame{
    
    private JButton helloButton = new JButton("Hello");
    
    public Q2() {
        setSize(500,600);
        setTitle("One Frame");
        setLocationRelativeTo(null); //null to center
        add(helloButton);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
            
    public static void main(String[] args) {        
        new Q2();
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practical3;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;

/**
 *
 * @author htbac
 */
public class Q2 extends JFrame{
    private JLabel arrayIndexText = new JLabel("Array Index");
    private JLabel arrayElementText = new JLabel("Array Element");
    private JTextField arrayIndexInput = new JTextField();
    private JTextField arrayElementInput = new JTextField();
    private JButton showButton = new JButton("Show Element");
    private int[] numberList = new int[100];
    Random rand = new Random();
    
    public Q2() {
        for (int i = 0; i < 100; i++) {
            numberList[i] = rand.nextInt(5000 - 0 + 1) + 0;
        }
        arrayElementInput.setEditable(false);
        showButton.addActionListener(new ButtonListener());
        
        JPanel panel1 = new JPanel();
        panel1.setLayout(new GridLayout(2,2));
        panel1.add(arrayIndexText);
        panel1.add(arrayIndexInput);
        panel1.add(arrayElementText);
        panel1.add(arrayElementInput);
        
        add(panel1, BorderLayout.CENTER);
        add(showButton, BorderLayout.SOUTH);
        
        pack();
        setSize(400,150);
        setTitle("Display: Show Bounds Error");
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
            int selectedArray = Integer.parseInt(arrayIndexInput.getText());
            
            try {
                arrayElementInput.setText(" "+ numberList[selectedArray]);
            }
            catch(ArrayIndexOutOfBoundsException et) {
                arrayIndexInput.setText("");
                arrayElementInput.setText("Out Of Bound");
            }
        }
    }
}

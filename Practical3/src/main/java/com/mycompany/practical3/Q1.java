/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.practical3;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

/**
 *
 * @author htbac
 */
public class Q1 extends JFrame{
    private JLabel firstNumber = new JLabel("First Number");
    private JLabel secondNumber = new JLabel("Second Number");
    private JLabel result = new JLabel("Result");
    private JTextField firstNumberInput = new JTextField();
    private JTextField secondNumberInput = new JTextField();
    private JTextField resultNumber = new JTextField();
    private JButton addButton = new JButton("Add");
    private JButton subtractButton = new JButton("Subtract");
    private JButton multiplyButton = new JButton("Multiply");
    private JButton divideButton = new JButton("Divide");
    
    public Q1() {
        resultNumber.setEditable(false);
        addButton.addActionListener(new AddButtonListener());
        subtractButton.addActionListener(new AddButtonListener());
        multiplyButton.addActionListener(new AddButtonListener());
        divideButton.addActionListener(new AddButtonListener());
        
        JPanel panel1 = new JPanel();
        panel1.setLayout(new GridLayout(3,2));
        panel1.add(firstNumber);
        panel1.add(firstNumberInput);
        panel1.add(secondNumber);
        panel1.add(secondNumberInput);
        panel1.add(result);
        panel1.add(resultNumber);
        
        JPanel panel2 = new JPanel();
        panel2.add(addButton);
        panel2.add(subtractButton);
        panel2.add(multiplyButton);
        panel2.add(divideButton);
        
        add(panel1, BorderLayout.CENTER);
        add(panel2, BorderLayout.SOUTH);
        
        pack();
        setSize(400,150);
        setTitle("Simple Calculator");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new Q1();
    }
    
    private class AddButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                double firstNum = Double.parseDouble(firstNumberInput.getText());
                double secondNum = Double.parseDouble(secondNumberInput.getText());
                double resultNum = 0;

                if (e.getSource() == addButton) {
                    resultNum = firstNum + secondNum;
                }
                else if (e.getSource() == subtractButton) {
                    resultNum = firstNum - secondNum;
                }
                else if (e.getSource() == multiplyButton) {
                    resultNum = firstNum * secondNum;
                }
                else {
                    resultNum = firstNum / secondNum;
                }
                resultNumber.setText(resultNum + "");
            }
            catch (NumberFormatException ex) {
                firstNumberInput.setText("");
                secondNumberInput.setText("");
                JOptionPane.showMessageDialog(null, "Non-numeric operand", "Error!", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

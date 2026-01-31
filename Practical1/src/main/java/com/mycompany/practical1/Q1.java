/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.practical1;
import javax.swing.JOptionPane;

/**
 *
 * @author htbac
 */

public class Q1 {
    public static void main(String[] args) {
        int confirmButton = JOptionPane.YES_OPTION;
        
        do {
            String inputStr = JOptionPane.showInputDialog(null, "Enter a temperature in fahrenheit");
        
            double fahrenheit = Double.parseDouble(inputStr);
            double calcius = 5.0/9.0*(fahrenheit - 32);

            JOptionPane.showMessageDialog(null, "Temperature in calcius: "+calcius);

            confirmButton = JOptionPane.showConfirmDialog(null, "Enter another temperature: ");
        } while (confirmButton == JOptionPane.YES_OPTION);
    }
}

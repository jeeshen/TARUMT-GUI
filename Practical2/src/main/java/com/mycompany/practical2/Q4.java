/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.practical2;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

/**
 *
 * @author htbac
 */
public class Q4 extends JFrame{
    private JButton createButton = new JButton("Create");
    private JButton retrieveButton = new JButton("Retrieve");
    private JButton updateButton = new JButton("Update");
    private JButton deleteButton = new JButton("Delete");
    private ArrayList<String> studentList = new ArrayList<String>();
    
    public Q4() {
        JPanel panel1 = new JPanel();
        
        panel1.add(createButton);
        panel1.add(retrieveButton);
        panel1.add(updateButton);
        panel1.add(deleteButton);
        
        add(panel1, BorderLayout.CENTER);
        
        createButton.addActionListener(new AddStudent());
        retrieveButton.addActionListener(new RetrieveStudent());
        updateButton.addActionListener(new UpdateStudent());
        deleteButton.addActionListener(new DeleteStudent());
        
        setSize(500,100);
        setTitle("");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new Q4();
    }
    
    private class AddStudent implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String name = JOptionPane.showInputDialog("Enter new student name: ");
            studentList.add(name);
            new RetrieveStudent().actionPerformed(null);
        }
    } 
    
    private class RetrieveStudent implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String formattedStudentList = "Student List: \n";
            
            if (studentList.size() > 0) {
                for (String student: studentList) {
                    formattedStudentList += (studentList.indexOf(student)+1)+". "+student+"\n";
                }
            }
            else {
                formattedStudentList += "No student found!";
            }

            JOptionPane.showMessageDialog(null, formattedStudentList,"Updated Student List",JOptionPane.INFORMATION_MESSAGE);
        }
    } 
    
    private class UpdateStudent implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (studentList.size() > 0) {
                String name = JOptionPane.showInputDialog("Current student name is "+ studentList.get(studentList.size()-1)+". Enter updated name:");
                studentList.set(studentList.size()-1, name);
                new RetrieveStudent().actionPerformed(null);
            }
            else {
                JOptionPane.showMessageDialog(null, "No student available to update!");
            }
            
        }
    } 
    
    private class DeleteStudent implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (studentList.size() > 0) {
                studentList.remove(studentList.size()-1);
                new RetrieveStudent().actionPerformed(null);
            }
            else {
                JOptionPane.showMessageDialog(null, "No student available to delete!");
            }
          
        }
    } 
}


package practical8;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Practical83 extends JFrame{
    private JLabel label1 = new JLabel("User name");
    private JLabel label2 = new JLabel("Password");
    private JTextField inputName = new JTextField();
    private JPasswordField inputPassword = new JPasswordField();
    private JButton button1 = new JButton("Login");
    private JButton button2 = new JButton("Reset");
    
    public Practical83() {
        JPanel panel1 = new JPanel(new GridLayout(2,2));
        panel1.add(label1);
        panel1.add(inputName);
        panel1.add(label2);
        panel1.add(inputPassword);
        
        JPanel panel2 = new JPanel();
        panel2.add(button1);
        panel2.add(button2);
        
        inputPassword.setEchoChar('*');
        button1.addActionListener(new ButtonListener());
        button2.addActionListener(new ButtonListener());
        
        add(panel1, BorderLayout.CENTER);
        add(panel2, BorderLayout.SOUTH);
        
        setTitle("Login");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public static void main (String[] args) {
        new Practical83();
    }
    
    public class ButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == button1) {
                if (inputName.getText().equals("jee") && inputPassword.getText().equals("123")) {
                    JOptionPane.showMessageDialog(null, "Successfully logged in");
                } else {
                    JOptionPane.showMessageDialog(null, "Wrong credentials!");
                    inputName.setText("");
                    inputPassword.setText("");
                }
            } else {
                inputName.setText("");
                inputPassword.setText("");
            }
        }
    }
}

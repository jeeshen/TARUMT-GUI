package com.mycompany.practical1;
import java.awt.*;
import javax.swing.*;

public class Q7 extends JFrame {
    
    public Q7() {
        setLayout(new BorderLayout());

        ButtonPanel panel1 = new ButtonPanel();
        ButtonPanel panel2 = new ButtonPanel();

        add(panel1, BorderLayout.SOUTH);
        add(panel2, BorderLayout.CENTER);

        setSize(500, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    class ButtonPanel extends JPanel {
        public ButtonPanel() {
            setLayout(new GridLayout(1, 2));
            add(new JButton("Hi"));
            add(new JButton("Hi2"));
        }
    }
    
    public static void main(String[] args) {
        new Q7();
    }
}

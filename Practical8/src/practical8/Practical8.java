package practical8;

import javax.swing.*;

public class Practical8 extends JFrame {
    private JButton button;

    public Practical8() {
        ImageIcon grape = new ImageIcon(getClass().getResource("/image/grape.gif"));
        button = new JButton("Grape", grape);
        add(button);
        
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setVerticalAlignment(SwingConstants.TOP);

        setTitle("Grape Alignment");
        setSize(1000, 1000);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new Practical8();
    }
}
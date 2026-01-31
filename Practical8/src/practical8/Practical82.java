package practical8;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.TitledBorder;

public class Practical82 extends JFrame{
    private JLabel label1 = new JLabel("Annual Interest Rate");
    private JLabel label2 = new JLabel("Number of Years");
    private JLabel label3 = new JLabel("Loan Amount");
    private JLabel label4 = new JLabel("Monthly Payment");
    private JLabel label5 = new JLabel("Total Payment");
    
    private JTextField inputInterest = new JTextField();
    private JTextField inputYears = new JTextField();
    private JTextField inputLoan = new JTextField();
    private JTextField inputMonthly = new JTextField();
    private JTextField inputTotal = new JTextField();
    
    private JButton button1 = new JButton("Compute Payment");
    public Practical82() {
        JPanel panel1 = new JPanel(new GridLayout(5,2));
        panel1.setBorder(new TitledBorder("Enter loan amount, interest rate and years"));
        panel1.add(label1);
        panel1.add(inputInterest);
        panel1.add(label2);
        panel1.add(inputYears);
        panel1.add(label3);
        panel1.add(inputLoan);
        panel1.add(label4);
        panel1.add(inputMonthly);
        panel1.add(label5);
        panel1.add(inputTotal);
        
        JPanel panel2 = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panel2.add(button1);
        
        button1.addActionListener(new ButtonListener());
        add(panel1, BorderLayout.CENTER);
        add(panel2, BorderLayout.SOUTH);
        setSize(300,300);
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new Practical82();
    }
    
    public class ButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            Double interestRate = Double.parseDouble(inputInterest.getText());
            int years = Integer.parseInt(inputYears.getText());
            Double loanAmount = Double.parseDouble(inputLoan.getText());
            
            Loan loan = new Loan(interestRate, years, loanAmount);
            inputMonthly.setText(Double.toString(loan.getMonthlyPayment()));
            inputTotal.setText(Double.toString(loan.getTotalPayment()));
        }
    }
}
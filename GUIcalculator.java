
package guicalculator;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class GUIcalculator {

   public static void main(String[] args) {
        JFrame frame = new JFrame("Simple Calculator");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 10));  

        JLabel firstNumberLabel = new JLabel("Enter First Number:");
        JTextField firstNumberField = new JTextField();
        firstNumberField.setHorizontalAlignment(JTextField.CENTER);
        firstNumberField.setPreferredSize(new Dimension(180, 30));

        JLabel secondNumberLabel = new JLabel("Enter Second Number:");
        JTextField secondNumberField = new JTextField();
        secondNumberField.setHorizontalAlignment(JTextField.CENTER);
        secondNumberField.setPreferredSize(new Dimension(180, 30));

        JLabel resultLabel = new JLabel("Result:");
        JTextField resultField = new JTextField();
        resultField.setHorizontalAlignment(JTextField.CENTER);
        resultField.setPreferredSize(new Dimension(180, 30));
        resultField.setEditable(false); 

        JButton addButton = new JButton("Add");
        JButton clearButton = new JButton("Clear");

        panel.add(firstNumberLabel);
        panel.add(firstNumberField);
        panel.add(secondNumberLabel);
        panel.add(secondNumberField);
        panel.add(resultLabel);
        panel.add(resultField);
        panel.add(addButton);
        panel.add(clearButton);

        frame.add(panel);
        frame.setVisible(true);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double firstNumber = Double.parseDouble(firstNumberField.getText());
                    double secondNumber = Double.parseDouble(secondNumberField.getText());
                    double result = firstNumber + secondNumber;
                    resultField.setText(String.valueOf(result));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid numbers.");
                }
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                firstNumberField.setText("");
                secondNumberField.setText("");
                resultField.setText("");
            }
        });
    }
}
    

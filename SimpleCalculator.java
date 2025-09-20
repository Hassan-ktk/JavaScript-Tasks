/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package simplecalculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class SimpleCalculator {
public static void main(String[] args) {
// Create a new frame
JFrame frame = new JFrame("Number Addition");
frame.setSize(400, 300);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
// Create a panel to hold the components
JPanel panel = new JPanel();
panel.setLayout(null);
// Add labels
JLabel firstNumberLabel = new JLabel("First Number:");
firstNumberLabel.setBounds(50, 50, 100, 30);
panel.add(firstNumberLabel);
JLabel secondNumberLabel = new JLabel("Second Number:");
secondNumberLabel.setBounds(50, 100, 120, 30);
panel.add(secondNumberLabel);
JLabel resultLabel = new JLabel("Result:");
resultLabel.setBounds(50, 150, 100, 30);
panel.add(resultLabel);
// Add text fields
JTextField firstNumberField = new JTextField();
firstNumberField.setBounds(180, 50, 150, 30);
panel.add(firstNumberField);
JTextField secondNumberField = new JTextField();
secondNumberField.setBounds(180, 100, 150, 30);
panel.add(secondNumberField);

JTextField resultField = new JTextField();
resultField.setBounds(180, 150, 150, 30);
resultField.setEditable(false);
panel.add(resultField);
// Add buttons
JButton addButton = new JButton("Add");
addButton.setBounds(50, 200, 80, 30);
panel.add(addButton);
JButton clearButton = new JButton("Clear");
clearButton.setBounds(150, 200, 80, 30);
panel.add(clearButton);
JButton exitButton = new JButton("Exit");
exitButton.setBounds(250, 200, 80, 30);
panel.add(exitButton);
// Add action listeners for buttons
addButton.addActionListener(new ActionListener() {
@Override
public void actionPerformed(ActionEvent e) {
try {
// Parse numbers

double num1 = Double.parseDouble(firstNumberField.getText());
double num2 = Double.parseDouble(secondNumberField.getText());
// Perform addition and display result

double sum = num1 + num2;

resultField.setText(String.valueOf(sum));
} catch (NumberFormatException ex) {
JOptionPane.showMessageDialog(frame, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
}
}
});
clearButton.addActionListener(new ActionListener() {
@Override
public void actionPerformed(ActionEvent e) {
// Clear all fields
firstNumberField.setText("");
secondNumberField.setText("");
resultField.setText("");
}
});
exitButton.addActionListener(new ActionListener() {
@Override
public void actionPerformed(ActionEvent e) {
// Exit the application
System.exit(0);
}
});
// Add panel to frame
frame.add(panel);
// Make frame visible
frame.setVisible(true);
}
}

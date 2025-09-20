package guiexam1;
import java.awt.*;
import java.awt.event.*;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.*;

public class GUIexam1 extends JFrame{

    public static void main(String[] args) {
        new GUIexam1();
    }
        
        GUIexam1(){
        setTitle("Book Insertion");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 10));  
        
        JLabel nameLabel = new JLabel("Enter Name:");
        JTextField nameField = new JTextField();
        nameField.setHorizontalAlignment(JTextField.CENTER);
        nameField.setPreferredSize(new Dimension(180, 20));

        JLabel SnameLabel = new JLabel("Enter Surename");
        JTextField SnameField = new JTextField();
        SnameField.setHorizontalAlignment(JTextField.CENTER);
        SnameField.setPreferredSize(new Dimension(180, 20));

        JLabel AgeLabel = new JLabel("Enter Age");
        JTextField AgeField = new JTextField();
        AgeLabel.setHorizontalAlignment(JTextField.CENTER);
        AgeLabel.setPreferredSize(new Dimension(180, 20));
        
        JButton submitButton = new JButton("Submit");
        JButton clearButton = new JButton("Clear");
        
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(SnameLabel);
        panel.add(SnameField);
        panel.add(AgeLabel);
        panel.add(AgeField);
        panel.add(submitButton);
        panel.add(clearButton);
        
        add(panel);
        setVisible(true);
        
         submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                    String name = nameField.getText();
                    String Sname = SnameField.getText();
                    int Age = Integer.parseInt(AgeField.getText());
                    
                    JOptionPane.showMessageDialog(GUIexam1.this, 
                   "Name: "+ name + "\nSurename: "+ Sname +
                            "\nAge: "+ Age);
                    
            } 
                
            }
        );
         
         clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                    nameField.setText("");
                    SnameField.setText("");
                    AgeField.setText("");
                    
            } 
                
            }
        );
         
    }
}

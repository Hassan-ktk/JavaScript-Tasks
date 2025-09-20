
package practice;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Practice extends JFrame{
    
    private static final String URL="jdbc:mysql://localhost:3306/Databasename";
    private static final String Username="root";
    private static final String password="";
    private static Connection con;
    
    public static void main(String[] args) {
        JFrame frame=new JFrame("Practice");
        frame.setSize(400,500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        
        JPanel panel=new JPanel();
        panel.setLayout(new GridLayout(4,2,10,10));
        
        JLabel idLabel=new JLabel("Enter ID : ");
        JTextField idField=new JTextField(20);
        idField.setHorizontalAlignment(JTextField.CENTER);
        idField.setPreferredSize(new Dimension(180,30));
        
        JLabel nameLabel = new JLabel("Book Name:");
        JTextField nameField = new JTextField();
        nameField.setHorizontalAlignment(JTextField.CENTER);
        nameField.setPreferredSize(new Dimension(180, 30));

        JLabel authorLabel = new JLabel("Author:");
        JTextField authorField = new JTextField();
        authorField.setHorizontalAlignment(JTextField.CENTER);
        authorField.setPreferredSize(new Dimension(180, 30));

        JLabel isbnLabel = new JLabel("ISBN:");
        JTextField isbnField = new JTextField();
        isbnField.setHorizontalAlignment(JTextField.CENTER);
        isbnField.setPreferredSize(new Dimension(180, 30));

        JLabel availabilityLabel = new JLabel("Availability:");
        JTextField availabilityField = new JTextField();
        availabilityField.setHorizontalAlignment(JTextField.CENTER);
        availabilityField.setPreferredSize(new Dimension(180, 30));

        JButton submitButton = new JButton("Insert Book");
        JButton deleteButton = new JButton("Delete Book");
        JButton updateButton = new JButton("Update Book");
        JButton retrieveButton = new JButton("Retrieve Book");

        JTextField retrieveInfoField = new JTextField();
        retrieveInfoField.setPreferredSize(new Dimension(200, 80));
        retrieveInfoField.setEditable(false);
        retrieveInfoField.setHorizontalAlignment(JTextField.CENTER);

        panel.add(idLabel);
        panel.add(idField);
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(authorLabel);
        panel.add(authorField);
        panel.add(isbnLabel);
        panel.add(isbnField);
        panel.add(availabilityLabel);
        panel.add(availabilityField);

        panel.add(deleteButton);
        panel.add(updateButton);
        panel.add(retrieveButton);
        panel.add(submitButton);

        panel.add(new JLabel("Retrieved Info:"));
        panel.add(retrieveInfoField);

        frame.add(panel);
        frame.setVisible(true);
        
        submitButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    con=DriverManager.getConnection(URL,Username,password);
                    
                }
                catch(SQLException ex){
                    
                }
            }
            
            
            
        });
        
        
    }
    
}

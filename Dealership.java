package dealership;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Dealership {

    private static final String URL = "jdbc:mysql://localhost:3306/dealership";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static Connection con;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Customer Insertion");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 10, 10));  

        JLabel idLabel = new JLabel("Customer ID:");
        JTextField idField = new JTextField();
        idField.setHorizontalAlignment(JTextField.CENTER);
        idField.setPreferredSize(new Dimension(180, 30));

        JLabel nameLabel = new JLabel("Customer Name:");
        JTextField nameField = new JTextField();
        nameField.setHorizontalAlignment(JTextField.CENTER);
        nameField.setPreferredSize(new Dimension(180, 30));

        JLabel carTypeLabel = new JLabel("Car Type:");
        JTextField carTypeField = new JTextField();
        carTypeField.setHorizontalAlignment(JTextField.CENTER);
        carTypeField.setPreferredSize(new Dimension(180, 30));

        JLabel priceLabel = new JLabel("Car Price:");
        JTextField priceField = new JTextField();
        priceField.setHorizontalAlignment(JTextField.CENTER);
        priceField.setPreferredSize(new Dimension(180, 30));

        JButton submitButton = new JButton("Insert Customer");
        JButton deleteButton = new JButton("Delete Customer");
        
        JTextField retrieveInfoField = new JTextField();
        retrieveInfoField.setPreferredSize(new Dimension(200, 80));
        retrieveInfoField.setEditable(false);
        retrieveInfoField.setHorizontalAlignment(JTextField.CENTER);

        panel.add(idLabel);
        panel.add(idField);
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(carTypeLabel);
        panel.add(carTypeField);
        panel.add(priceLabel);
        panel.add(priceField);

        panel.add(deleteButton);
        panel.add(submitButton);

        panel.add(new JLabel("Retrieved Info:"));
        panel.add(retrieveInfoField);

        frame.add(panel);
        frame.setVisible(true);

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                try 
                {
                    con = DriverManager.getConnection(URL, USER, PASSWORD);

                    int Id = Integer.parseInt(idField.getText());
                    String Name = nameField.getText();
                    String Car_type = carTypeField.getText();
                    double Price = Double.parseDouble(priceField.getText());

                    createCustomer(Id, Name, Car_type, Price);

                    JOptionPane.showMessageDialog(frame, "Customer inserted successfully!");

                    idField.setText("");
                    nameField.setText("");
                    carTypeField.setText("");
                    priceField.setText("");
                } 
                catch (SQLException ex) 
                {
                    JOptionPane.showMessageDialog(frame, "Error inserting customer: " + ex.getMessage());
                    ex.printStackTrace();
                } 
                catch (NumberFormatException ex) 
                {
                    JOptionPane.showMessageDialog(frame, "Please enter valid numbers for ID and Price.");
                }
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    con = DriverManager.getConnection(URL, USER, PASSWORD);

                    int Id = Integer.parseInt(idField.getText());
                    deleteCustomer(Id);

                    JOptionPane.showMessageDialog(frame, "Customer deleted successfully!");
                    idField.setText("");
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(frame, "Error deleting customer: " + ex.getMessage());
                    ex.printStackTrace();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid ID.");
                }
            }
        });

    }
    private static void createCustomer(int Id, String Name, String Car_type, double Price) {
        String query = "INSERT INTO customers(Id, Name, Car_type, Price) VALUES(?, ?, ?, ?)";
        try (PreparedStatement preStat = con.prepareStatement(query)) 
        {
            preStat.setInt(1, Id);
            preStat.setString(2, Name);
            preStat.setString(3, Car_type);
            preStat.setDouble(4, Price);
            preStat.executeUpdate();
            
        } 
        catch (SQLException ex) 
        {
            System.err.println("Error inserting customer: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private static void deleteCustomer(int Id) {
        String query = "DELETE FROM customers WHERE Id = ?";
        try (PreparedStatement preStat = con.prepareStatement(query)) {
            preStat.setInt(1, Id);
            preStat.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("Error deleting customer: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

}


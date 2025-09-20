/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jdbcexample;
import java.sql.*;
import java.util.Scanner;

public class JDBCExample {
    // JDBC URL, username, and password
    static final String JDBC_URL = "jdbc:mysql://localhost:3306/dealership1"; // Updated database name
    static final String JDBC_USER = "root"; // Update your username
    static final String JDBC_PASSWORD = ""; // Update your password

    public static void main(String[] args) {
        try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD)) {
            System.out.println("Connected to the database!");
            Scanner scanner = new Scanner(System.in);
            int choice;

            do {
                System.out.println("\nDatabase Operations:");
                System.out.println("1. Add Item");
                System.out.println("2. Remove Item");
                System.out.println("3. Display Items");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        // Add item
                        System.out.print("Enter car ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine(); // Consume newline
                        System.out.print("Enter car name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter car price: ");
                        double price = scanner.nextDouble();

                        String insertQuery = "INSERT INTO Cars (id, name, price) VALUES (?, ?, ?)";
                        try (PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {
                            preparedStatement.setInt(1, id);
                            preparedStatement.setString(2, name);
                            preparedStatement.setDouble(3, price);
                            int rowsInserted = preparedStatement.executeUpdate();
                            System.out.println(rowsInserted + " item(s) added successfully!");
                        }
                        break;

                    case 2:
                        // Remove item
                        System.out.print("Enter car ID to remove: ");
                        int idToRemove = scanner.nextInt();

                        String deleteQuery = "DELETE FROM Cars WHERE id = ?";
                        try (PreparedStatement preparedStatement = connection.prepareStatement(deleteQuery)) {
                            preparedStatement.setInt(1, idToRemove);
                            int rowsDeleted = preparedStatement.executeUpdate();
                            System.out.println(rowsDeleted + " item(s) removed successfully!");
                        }
                        break;

                    case 3:
                        // Display items
                        String selectQuery = "SELECT id, name, price FROM Cars";
                        try (Statement statement = connection.createStatement();
                             ResultSet resultSet = statement.executeQuery(selectQuery)) {
                            System.out.println("ID\tName\t\tPrice");
                            System.out.println("----------------------------------");

                            while (resultSet.next()) {
                                int carId = resultSet.getInt("id");
                                String carName = resultSet.getString("name");
                                double carPrice = resultSet.getDouble("price");
                                System.out.println(carId + "\t" + carName + "\t\t" + carPrice);
                            }
                        }
                        break;

                    case 4:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } while (choice != 4);

            scanner.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

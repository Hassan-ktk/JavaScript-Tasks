/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hashmaptask;
import java.util.HashMap;
import java.util.Scanner;
public class HashmapTask {
public static void main(String[] args) {
// Create a HashMap
HashMap<Integer, String> hashMap = new HashMap<>();
// Menu for user operations
Scanner scanner = new Scanner(System.in);
int choice;
do {
System.out.println("\nHashMap Operations:");
System.out.println("1. Add Key-Value Pair");
System.out.println("2. Remove Key-Value Pair");
System.out.println("3. Edit Key-Value Pair");
System.out.println("4. Display HashMap");
System.out.println("5. Exit");
System.out.print("Enter your choice: ");
choice = scanner.nextInt();
switch (choice) {
case 1:
// Add key-value pair

System.out.print("Enter key (integer): ");
int key = scanner.nextInt();

scanner.nextLine(); // Consume newline
System.out.print("Enter value (string): ");

String value = scanner.nextLine();
hashMap.put(key, value);

System.out.println("Added successfully!");
break;
case 2:
// Remove key-value pair

System.out.print("Enter key to remove: ");
int removeKey = scanner.nextInt();
if (hashMap.containsKey(removeKey)) {
hashMap.remove(removeKey);

System.out.println("Removed successfully!");

} else {
System.out.println("Key not found!");
}
break;
case 3:
// Edit key-value pair

System.out.print("Enter key to edit: ");
int editKey = scanner.nextInt();
if (hashMap.containsKey(editKey)) {
scanner.nextLine(); // Consume newline
System.out.print("Enter new value: ");
String newValue = scanner.nextLine();
hashMap.put(editKey, newValue);

System.out.println("Updated successfully!");

} else {
System.out.println("Key not found!");
}
break;
case 4:
// Display HashMap

System.out.println("HashMap Contents: " + hashMap);
break;
case 5:
System.out.println("Exiting...");

break;
default:
System.out.println("Invalid choice! Please try again.");
}
} while (choice != 5);
scanner.close();
}
}

package hashmap;
import java.util.HashMap;
import java.util.Scanner;

public class Hashmap{
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Add Entry");
            System.out.println("2. Update Entry");
            System.out.println("3. Delete Entry");
            System.out.println("4. View All Entries");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter key (integer): ");
                    int key = scanner.nextInt();
                    System.out.print("Enter value (string): ");
                    String value = scanner.next();
                    map.put(key, value);
                    System.out.println("Entry added.");
                    break;

                case 2:
                    System.out.print("Enter key to update: ");
                    key = scanner.nextInt();
                    if (map.containsKey(key)) {
                        System.out.print("Enter new value: ");
                        value = scanner.next();
                        map.put(key, value);
                        System.out.println("Entry updated.");
                    } else {
                        System.out.println("Key not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter key to delete: ");
                    key = scanner.nextInt();
                    if (map.remove(key) != null) {
                        System.out.println("Entry deleted.");
                    } else {
                        System.out.println("Key not found.");
                    }
                    break;
                   

                case 4:
                    System.out.println("All Entries: " + map);
                    break;

                case 5:
                    System.out.println("Exiting");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);

    }
}

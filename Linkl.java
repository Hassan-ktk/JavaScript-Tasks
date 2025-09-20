
package linkl;
import java.util.LinkedList;

public class Linkl {

    public static void main(String[] args) {
        // Create a LinkedList
        LinkedList<Integer> list = new LinkedList<>();

        // Adding elements
        list.add(10);  // Adds to the end
        list.add(20);
        list.add(30);
        System.out.println("Linked list: " + list);

        // Adding an element at a specific position
        list.add(1, 15);  // Adds 15 at index 1
        System.out.println("After adding 15 at index 1: " + list);

        // Removing an element
        list.remove(Integer.valueOf(20));  // Removes the first occurrence of 20
        System.out.println("After removing 20: " + list);

        // Accessing an element
        int element = list.get(1);  // Gets the element at index 1
        System.out.println("Element at index 1: " + element);

        // Checking if the list contains an element
        boolean contains = list.contains(30);
        System.out.println("List contains 30: " + contains);

        // Iterating through the list
        System.out.println("Iterating through the list:");
        for (int num : list) {
            System.out.println(num);
        }

        // Clearing the list
        list.clear();
        System.out.println("After clearing the list: " + list);
    }
    
    
}

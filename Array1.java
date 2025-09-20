package array1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Array1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //1.
        
    ArrayList<String> colors = new ArrayList<>();
    colors.add("Red");
    colors.add("Blue");
    colors.add("Green");
    colors.add("Yellow");
    System.out.println("Colors: " + colors);
    
    //2:
    
    System.out.println("The array list is:");
        for (String color : colors) { 
            System.out.println(color);
        }
        //for (int i = 0; i < colors.size(); i++) {
       // System.out.println(colors.get(i));
         //  
        
    //3.
    System.out.print("Enter a Color to Add at index 0 : ");
    String newColor=sc.nextLine();
    colors.add(0, newColor);
    System.out.println("After Inserting Array becomes:" + colors);
    
    //4.
    System.out.print("Enter an index : ");
    int index=sc.nextInt();
    System.out.println("Element at index "+ index +" is "+colors.get(index));
        
    //5.
    System.out.print("Enter an index : ");
    int n=sc.nextInt();
    sc.nextLine();
    System.out.print("Enter a Color : ");
    String Col = sc.nextLine();
    colors.set(n, Col);
    System.out.println("After updating :" + colors);
    
    //6.
    colors.remove(3);
    System.out.println("After removing the third element : " + colors);
    
    //7.
    System.out.print("Enter Element to Search : ");
    String searchElement = sc.nextLine();
        if (colors.contains(searchElement)) 
        {
            System.out.println(searchElement + " is found at index: " + colors.indexOf(searchElement));
        }
        else
        {
            System.out.println(searchElement + " is not found in the list.");
        }
    
        //8.
        Collections.sort(colors);
        System.out.println("Sorted array list: " + colors);
        
     
    }
    
}


package task1;
public class Main {
     public static void main(String[] args) {
        Shoes s1=new Shoes(11,"Sneakers","Nike","Large",1000.0,2000.0,"No Heel","No Leather");
        s1.Discount(20);
        s1.Show();
        s1.show();
        
         System.out.println("");
        
        Shirt s2=new Shirt(12,"T-Shirt","Gucci","X-Large",1000.0,2000.0,"Cotton","Full Sleeves","Stright Collar");
        s2.Discount(10);
        s2.Show();
        s2.show();
    }
}

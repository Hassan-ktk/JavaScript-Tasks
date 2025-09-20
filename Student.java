
package student;

public class Student {
    
    public int no_of_cookies;
    public String type_of_cookies;
    Student(int no_of_cookies,String type_of_cookies){
        this.no_of_cookies=no_of_cookies;
        this.type_of_cookies=type_of_cookies;
    }
    public void displayType(){
        System.out.println("type of cookies="+type_of_cookies);
    }
   public void displayNumber(){
       System.out.println("Number of cookies= "+no_of_cookies);
   }
    
}

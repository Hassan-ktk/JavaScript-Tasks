
package emplyee;

public class Main {
    
    public static void main(String[] args){
        salEmp s1=new salEmp("Hassan","Khattak","SS1P",1200.0);
        s1.setWeekly(600.0);
        s1.setWeeklySalary(1200.0);
        System.out.println(""+s1.toString());
        //System.out.println(""+s1.getWeekly());
       
    }
    
}

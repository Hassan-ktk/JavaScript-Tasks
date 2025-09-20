
package question2;

public class Question2 {
    
    public double greatest(double first,double second){
        if(first>second){
            return first;
        }
        else
            return second;
    }

    public static void main(String[] args) {
        Question2 obj=new Question2();
        System.out.println("Greatest Number is : "+obj.greatest(15.8, 16.7));
    }
    
}

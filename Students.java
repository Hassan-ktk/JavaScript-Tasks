
package students;

public class Students {
    public static void main(String[] args) 
    {
        Students s1=new Students(5,"Ahmad","Maths",50);
        Students s2=new Students(6,"Abia","English",80);
        Students s3=new Students(10,"Huzaipa","Urdu",4);
        Students s4=new Students(12,"Hassan","Computer",90);
        s4.Display();
        s3.Display();
        s3.curve();
        s3.Display();
    }
    int roll_no;
    String Name;
    String Subject;
    int Marks; 
    Students(int roll_no,String Name,String Subject,int Marks)
    {
        this.roll_no=roll_no;
        this.Name=Name;
        this.Subject=Subject;
        this.Marks=Marks;
    }
    public void Display()
    {
        if(roll_no==10)
        {
            System.out.println("Roll NO: "+roll_no);
            System.out.println("Name: "+Name);
            System.out.println("Subject: "+Subject);
            System.out.println("Marks: "+Marks);
        }
        else
            System.out.println("Wrong roll no!");
    }
    
    public void curve()
    {
        if(Marks<5)
        {
            Marks=Marks+2;
            System.out.println("Marks updated!");
        }
        else
            System.out.println("Marks greater then 5!");
    }
}

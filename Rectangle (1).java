
package shape;


public class Rectangle extends Shape{
    Rectangle(int no1,int no2)
    {
     this.no1=no1;
     this.no2=no2;
    }
    void printArea()
    {
        System.out.println("Area of Rectangle is ="+no1*no2);
    }
}

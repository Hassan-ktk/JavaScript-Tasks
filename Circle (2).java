
package shape;


public class Circle extends Shape {
    double pi=3.14;
    double area;
    Circle(int no1)
    {
        area=pi*no1*no1;
    }
    void printArea()
    {
        System.out.println("Area of circle is ="+area);
    }
}

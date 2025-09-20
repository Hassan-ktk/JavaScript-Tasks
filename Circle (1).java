package geomatricobject;

public class Circle implements GeomatricObject {
    public double radius;
    double pi=3.14;
    Circle(double radius)
    {
        this.radius=radius;
    }
    
    public double getParimeter()
    {
        return 2*pi*radius;
    }
    public double getArea()
    {
        return pi*radius*radius;
    }
    
}

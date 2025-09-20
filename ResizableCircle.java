
package geomatricobject;

public class ResizableCircle extends Circle implements Resizable {
     double perc=11;

    ResizableCircle(double radius) {
        super(radius);
    }
     
     @Override
    public double resize()
    {
        if(perc>10)
        {
            radius++;
        }
        else
        {
            radius--; 
        }
        
        return radius;
    }
}

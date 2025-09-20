package shapeq4;

public class Rectangle extends ShapeQ4 {
    Rectangle(String ShapeName)
    {
        this.shapeName=ShapeName;
    }
     public void displayShape() {
        System.out.println("This is a "+this.shapeName);
    }
    
}

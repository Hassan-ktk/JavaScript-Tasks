package shapeq4;

public class Square extends ShapeQ4{
    Square(String ShapeName)
    {
        this.shapeName=ShapeName;
    }
    public void displayShape() {
        System.out.println("This is a "+this.shapeName);
    }
    
}

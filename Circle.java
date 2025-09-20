
package shapeq4;
public class Circle extends ShapeQ4 {
    Circle(String ShapeName)
    {
        this.shapeName=ShapeName;
    }
    public void displayShape() {
        System.out.println("This is a "+this.shapeName);
    }
}

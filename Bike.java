
package bike;
public abstract class Bike {

    public String color;
    public int model;
    
    Bike(String color,int model)
    {
        this.color = color;
        this.model = model;
    }
   public void ShowStats()
   {
       System.out.println("Color of Bike = "+this.color);
       System.out.println("Model of Bike = "+this.model);
   }
   public abstract void Owner();
    
    
}

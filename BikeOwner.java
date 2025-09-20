
package bike;

public class BikeOwner extends Bike{
    String name;
    int age;
    BikeOwner(String name,int age)
    {
        super("Green",100);
        this.name=name;
        
    }
    public void Owner()
    {
        System.out.println("Muhammad Hassan");
    }
    
}

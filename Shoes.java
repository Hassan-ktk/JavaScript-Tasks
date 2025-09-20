
package task1;

public class Shoes extends Task1{
    String heel;
    String leather;
    
    Shoes(int id,String category,String brand,String size,double cost,double price,String heel,String leather)
    {
        super(id,category,brand,size,cost,price);
        this.heel=heel;
        this.leather=leather;
    }
    
     public void Discount(double discount)
    {
        this.discountA=(discount/100)*this.price;
        this.price-=discountA;
    }
    
    public void show()
    {
        System.out.println("Heel = "+heel);
        System.out.println("Leather = "+leather);
    }
    
}

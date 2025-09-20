package task1;

public class Shirt extends Task1{
    String fabric;
    String sleeves;
    String collarType;
    
    Shirt(int id,String category,String brand,String size,double cost,double price,String fabric,String sleeves,String collarType){
        super(id,category,brand,size,cost,price);
        this.fabric=fabric;
        this.sleeves=sleeves;
        this.collarType=collarType;
        
    }
     public void Discount(double discount)
    {
        this.discountA=(discount/100)*this.price;
        this.price-=discountA;
    }
     
    public void show(){
        System.out.println("Fabric = "+fabric);
        System.out.println("Sleeves = "+sleeves);
        System.out.println("Collar Type = "+collarType);
    }
    
}

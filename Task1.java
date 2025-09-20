
package task1;

public class Task1 {
    int id;
    String category;
    String brand;
    String size;
    double cost;
    double price;
    double discountA;
    
    public Task1(int id,String category,String brand,String size,double cost,double price)
    {
        this.id=id;
        this.category=category;
        this.brand=brand;
        this.size=size;
        this.setCost(cost);
        this.setPrice(price);
    }
    
    void setCost(double cost){
        if(cost>=0){
            this.cost=cost;
        }
    }
    
    void setPrice(double price){
        if(price>=this.cost)
        {
            this.price=price; 
        }
    }
    
    public void Discount(double discount)
    {
        this.discountA=(discount/100)*this.price;
        this.price-=discountA;
    }
    
    public void Show()
    {
        System.out.println("ID = "+id);
        System.out.println("Category = "+category);
        System.out.println("Brand = "+brand);
        System.out.println("Size = "+size);
        System.out.println("Cost = "+cost);
        System.out.println("Price = "+price);
    }
    
    
}

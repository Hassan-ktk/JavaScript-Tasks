package animal;

public class Main {
    public static void main(String[] args) 
    {
        Fish d = new Fish();
        d.SetName("Goldie");
        d.walk();
        d.eat();  
        d.play(); 
        
        Cat c = new Cat("Luffy");
        c.walk(); 
        c.eat(); 
        c.play();
    
        Animal a = new Fish();
        a.walk();
        a.eat();  
        
        Animal s1 = new Spider();
        s1.walk();
        s1.eat();
        
        Pet p = new Cat("Bells");
        p.play(); 
       
    }
    
}

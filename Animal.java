package animal;

public abstract class Animal {

    public int Legs;
    Animal(int Legs)
    {
        this.Legs=Legs;
    }
    abstract void eat();
    public void walk()
    {
        if(Legs==8)
        {
            System.out.println("Walk on 8 legs very fast.");
        }
        else if(Legs==4)
        {
            System.out.println("walks on 4 legs. ");
        }
        else if(Legs==0)
        {
            System.out.println("Has no Legs but have fins.");
        }
        else
            System.out.println("Maybe a human.");
    }
    
}

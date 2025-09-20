
package animal;

public class Fish extends Animal implements Pet {
    private String name;

    public Fish() {
        super(0); 
    }

    public void walk() {
        System.out.println("Fish can't walk, they swim.");
    }
    
    public void eat()
    {
        System.out.println("The fish is eating aquatic food.");
    }
    
    public String getName()
    {
        return this.name;
    }

    public void SetName(String name)
    {
        this.name=name;
    }

    public void play() 
    {
        System.out.println(name +"is swimming with nemo.");
    }
}


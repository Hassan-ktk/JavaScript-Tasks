package animal;

public class Cat extends Animal implements Pet{
    String name;
    Cat(String name)
    {
        super(4);
        this.name=name;
    }
    Cat()
    {
        this("");
    }
    public void SetName(String name) {
        this.name = name;
    }
    public String getName()
    {
        return this.name;
    }
    public void play() {
        System.out.println(name + "is playing with a ball of yarn.");
    }
    public void eat() {
        System.out.println(name +" is eating cat food.");
    }
    
}

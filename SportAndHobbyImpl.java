package personalinterface;

public class SportAndHobbyImpl implements PersonalInterface,SportInterface,HobbyInterface{
    String myname;
    int myage;
    String sportname;
    String hobby;
    public void setName(String myName)
    {
        this.myname=myName;
    }
    public void setAge(int myAge)
    {
        this.myage=myAge;
    }
    public void setMyfavhoriteSport(String SportName)
    {
        this.sportname=SportName;
    }
    public String getMyfavoriteSport()
    {
        return this.sportname;
    }
    public int HowMuchItCostToPlayThisSport()
    {
        return this.myage*10;
    }
    public void setMyHobby(String Hobby)
    {
        this.hobby=Hobby;
    }
    public String whatsMyHobby()
    {
        return this.hobby;
    }
    public void display()
    {
        System.out.println("Name ="+this.myname);
        System.out.println("Age = "+this.myage);
    }
}


package personalinterface;

public class Main {
    public static void main(String[] args) {
      SportAndHobbyImpl s1=new SportAndHobbyImpl();
      s1.setName("Hassan");
      s1.setAge(20);
      s1.setMyfavhoriteSport("Football");
      s1.setMyHobby("Cooking");
      
      s1.display();
        System.out.println("My Favorite Sport ="+s1.getMyfavoriteSport());
        System.out.println("My Hobby ="+s1.whatsMyHobby());
        System.out.println("How much this sport Cost ="+s1.HowMuchItCostToPlayThisSport());
    }  
}

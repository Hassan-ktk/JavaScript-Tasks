
package emplyee;

public abstract class Emplyee {
    private String first;
    private String last;
    private String social;
    
    public Emplyee(String f, String l,String ssn){
        first=f;
        last=l;
        social=ssn;
    }
    public  void  setFirst(String first){
        this.first=first; 
    }
    public String getFirst(){
        return this.first;
    }
     public  void  setLast(String last){
        this.last=last; 
    }
    public String getLast(){
        return this.last;
    }
     public  void  setSocial(String social){
        this.social=social; 
    }
    public String getSocial(){
        return this.social;
    }
    
    public abstract double earnings();
    public String toString()
    {
        return String.format("$s $s\nsocial security number: $s",
        getFirst(),getLast(),getSocial() );
    }
   
    
}

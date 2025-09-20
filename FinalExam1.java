
package finalexam1;

public class FinalExam1 {

    public static void main(String[] args) {
        String s1="Java Programming";
        String s2=" is taught";
        String s3=" at colorado State.";
        
        int iSize=s3.length()+3;
        System.out.println(iSize);
        
        char cChar=s1.charAt(10);
        System.out.println(cChar);
        
        int index=s2.indexOf("P");
        System.out.println(index);
        
        String sSubstr=s1.substring(1,7);
        System.out.println(sSubstr);
        
        boolean bEquals =s2.equals(" is taught");
        System.out.println(bEquals);
       
 
    }
    
}

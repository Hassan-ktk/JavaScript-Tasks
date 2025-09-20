
package student1;

public class Main {
    
    public static void main(String[] args) {
        Student1 s1=new Student1("Hassan",312);
        s1.setCourseName("AOOP");
        s1.setCourseName("Web Programming");
        s1.setCourseName("Calculus");
        s1.setSemCreditHour(3);
        s1.setGrade('A');
        s1.setCGPA(3.5);
        s1.setPercentage(90.0);
        System.out.println("Course Name = "+s1.getCourseName());
        System.out.println("CGPA = "+s1.getCGPA());
        System.out.println("Grade = "+s1.getGrade());
        System.out.println("Percentage = "+s1.getPercentage());
        
        System.out.println("Semester Fee = "+s1.feeCalculator());
        s1.feeAfterScholarShip();
        
        
        
       
    }
    
    
}

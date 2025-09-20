package student1;

public class Student1 {
    String name;
    int id;
    String courseName;
    int semCreditHour;
    char grade;
    double CGPA;
    double percentage;
    int noOfCourses=0;
    
    Student1(String name,int id){
        this.name=name;
        this.id=id;
}
    public void setCourseName(String courseName)
    {
        this.courseName=courseName;
        noOfCourses++;
    }
    public String getCourseName()
    {
        return this.courseName;
    }
    public void setSemCreditHour(int semCreditHour)
    {
        this.semCreditHour=semCreditHour;
    }
    public int getSemCreditHour()
    {
        return this.semCreditHour;
    }
    public void setGrade(char grade)
    {
        this.grade=grade;
    }
    public char getGrade()
    {
        return this.grade;
    }
    public void setCGPA(double CGPA)
    {
        this.CGPA=CGPA;
    }
    public double getCGPA()
    {
        return this.CGPA;
    }
    public void setPercentage(double percentage)
    {
        this.percentage=percentage;
    }
    public double getPercentage()
    {
        return this.percentage;
    }
    
    public int feeCalculator()
    {
        int perCreditHour=4500;
        int semesterFees=perCreditHour*noOfCourses;
        return semesterFees;
    }
    
    public void feeAfterScholarShip()
    {
        if(CGPA>3.0)
        {
            System.out.println("Applicable for Scholarship");
            
        }
        else
        {
            System.out.println("Not Applicable");
        }
    }

    
}

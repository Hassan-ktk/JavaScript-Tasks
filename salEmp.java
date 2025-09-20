package emplyee;

public class salEmp extends Emplyee{
    private double weekly;
    double salary;
    public salEmp(String first,String last,String ssn,double weekly){
        super(first,last,ssn);
        this.weekly=weekly;
        setWeeklySalary(salary);
    }

    public void setWeekly(double weekly) {
        this.weekly = weekly;
    }

    public double getWeekly() {
        return weekly;
    }
    public void setWeeklySalary(double salary){
        weekly=salary < 0.0 ? 0.0 :salary;
    }
    
     public double getWeeklySalary()
    {
        return this.weekly;
    }
    public String toString(){
        return String.format("Slaried Employee : $s\n$s : $%,.2f",
        super.toString(),"Weekly Salary : ",getWeeklySalary());
    }
    
    public double earnings(){
        return getWeeklySalary();
    }
}

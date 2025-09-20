
package account;

public class Driver {
    public static void main(String[] args) {
        Account acc1=new Account();
        Account acc2=new Account("MyAcccount",10000.0);
        acc1.setYearlyInterestRate(5.0,0.0);
        acc1.CalculateMonthlyInterest(5.0);
        acc1.withdrawal(1000.0);
        acc2.withdrawal(10000.0);
        acc1.setYearlyInterestRate(10.0,0.0);
        acc1.CalculateMonthlyInterest(10.0);
        acc1.accInfo();
    }
    
}

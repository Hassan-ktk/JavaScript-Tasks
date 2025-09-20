
package account;

public class Account {
    String name;
    double balance;
    static double yearlyInterestRate;
    
    Account(){
        this("MyAccount",5000.0);
        name="MYAccount";
        balance=5000.0;
        
    }
    
    Account(String name,double balance){
        this.name=name;
        this.balance=balance;
    }
    public void setBalance(double balance){
        this.balance=balance;
    }
    public void withdrawal(double withdrawAmmount){
        if(balance<=0.0)
        {
            System.out.println("Insufficient Balance.");
        }
        else 
            System.out.println("Balance After withdraw : "+(balance-withdrawAmmount));
    }
    public void CalculateMonthlyInterest(double yearlyInterestRate){
        balance+=(balance*yearlyInterestRate)/12;
        System.out.println("Balance After Interest : "+balance);
    }
    public static void setYearlyInterestRate(double newyearlyInterestRate, double yearlyInterstRate){
        yearlyInterstRate=newyearlyInterestRate;
    }
    public void accInfo(){
        System.out.println("Account name = "+name);
        System.out.println("Balance = "+balance);
    }
    
}

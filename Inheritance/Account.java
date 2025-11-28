class Account
 {
    private double balance;

    Account(double  balance)
    { this.balance= balance;}

    public double getBalance()
    { return balance;}

    public void deposit()
    {
        System.out.println(" balance amount is: " + balance );
    }
    
 }
 class SavingsAccount extends Account
 { private double interest;
    SavingsAccount( double interest ,double balance)
    {
        super(balance);
        this.interest = interest;
    }

    public double getInterest()
    {
        return interest;
    }

    public void showInterest()
    {
        System.out.println("Interest is: "+  interest + " Balance is : "+ getBalance());
    }
 }
 class CurrentAccount extends Account
 { private double overdraft;
   CurrentAccount( double overdraft, double balance)
   {
    super(balance);
    this.overdraft= overdraft;
   }

   public double getOverdraft()
   {
     return overdraft;
   }
   public void showOverdraft()
    {
        System.out.println("Overdradft: "+ overdraft + " Balance is : "+ getBalance());
    }

   }
 

 class AccountObj
 { 
  public static void main(String[]args)
  {
   SavingsAccount ref = new SavingsAccount(10, 20);
   CurrentAccount fare= new CurrentAccount(30,40);

   ref.deposit();
   ref.showInterest();
   fare.deposit();
   fare.showOverdraft();
   

  }

 }
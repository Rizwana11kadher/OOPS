
import java.util.*;
class Signin
{ static Scanner sc = new Scanner(System.in);
    String user_id;
    long contact;
    int password;
    boolean check;

    public Signin()
      {}

    public void signUp()
    {
      System.out.print("\t\t\tEnter User ID : ");   
     user_id= sc.nextLine();
      System.out.print("\t\t\tEnter Contact Number : ");   
     contact=sc.nextLong();
      System.out.print("\t\t\tEnter Password : ");   
     password= sc.nextInt();
     sc.nextLine();

     check = true;
    }

    public  boolean login()
    {
        if(check)
        {    System.out.print("\t\t\tEnter User ID : ");   
             String sys_userid= sc.nextLine();
             
             System.out.print("\t\t\tEnter Password : ");   
             int sys_password= sc.nextInt();
             sc.nextLine();
             
            if( sys_userid.equalsIgnoreCase(user_id) && sys_password==password )
              { System.out.println("\t\t\tSuccessfully Logged in");
                return true;
              }
             else{
                 System.out.println("\t\t\tVerification failed u have entered  wrong userid or password...!");
                 return false; 
            }  
        }
        else
        { System.out.println("\t\t\tFirst Sign Up before LogIn ....");
        return false;
        }
    }

    public void  forgettenCred()
    {
        if(check)
        {
            if(doVerification())
            {    System.out.print("\t\t\tEnter New User ID : ");   
                user_id= sc.nextLine();
                 System.out.print("\t\t\tEnter New Password : ");   
                password =  sc.nextInt();
                sc.nextLine();

            }
        }
        else{System.out.println("\t\t\tFirst Create an account...!");}
    }

    public boolean doVerification()
    {    System.out.print("\t\t\tEnter Contact Number : ");   
        long sys_contact = sc.nextLong();
        sc.nextLine();
        if(sys_contact==contact)
         { int otp = (int)(Math.random()*9999+9999);
          System.out.print("\t\t\tGenerated OTP : ");   
           System.out.println(otp);
            System.out.print("\t\t\tEnter the generated OTP : ");
            int sys_otp= sc.nextInt();
            sc.nextLine();
            if( sys_otp==otp)
              return true; 
            else 
            {  System.out.println("\t\t\tEntered Wrong otp..");
              return false;  } 
              
         }
        else
        {
             System.out.println("\t\t\tEntered wrong phone number...\n\t\t\tVerification failed...!");
            return false;
        }
    }


}
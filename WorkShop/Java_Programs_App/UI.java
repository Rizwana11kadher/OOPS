import java.util.*;
class UI
{   static Scanner sc=new Scanner(System.in);
   HomePage program = new HomePage();
   public static void main(String[]args)
    { 
      UI ui = new UI();
      ui.start();

    }  


   public void start()
   { 
        Signin ref1= new Signin();
        

     boolean flag = true;
     do{ 
        System.out.println(" ");  
         System.out.println("\t\t\t************************************************************");   
        System.out.println("\t\t\tWelcome to Java App...!");
        System.out.println("\t\t\t1.Sign Up");
        System.out.println("\t\t\t2.Log In");
        System.out.println("\t\t\t3.Forgetten Credentials");
        System.out.println("\t\t\t4.Exit");
        System.out.println(" ");  
        System.out.print("\t\t\tChoose any one option from above : ");
        int n = sc.nextInt();
        switch(n)
        {
            case 1->{ System.out.println("\n\t\t\t\tSign Up");
                     ref1.signUp();
            }
            case 2->{ System.out.println("\n\t\t\t\tLog In");
                      if(ref1.login())
                      {program.showProgType();}
            }
            case 3->{  System.out.println("\n\t\t\t\tForgetten Credentials");
                       ref1.forgettenCred();
            }
            case 4->{ System.out.println("\n\t\t\t\tExit");
                     flag=false;
                     return;
                     }
            default->{ System.out.println("\t\t\tInvalid Option");}
        }
     }while(flag);

    }
}
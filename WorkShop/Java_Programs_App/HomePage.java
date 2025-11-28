import java.util.*;
class HomePage
{ static Scanner sc=new Scanner(System.in);
  

  ProgArray ans1= new ProgArray();
  ProgString ans2 = new ProgString();
  ProgNum ans3= new ProgNum();
   
  HomePage()
  {}
  
   public void showProgType()
    {boolean prog=true;
     do{
        System.out.println(" ");
        System.out.println("\t\t\t1.Array Programs");
        System.out.println("\t\t\t2.String Programs");
        System.out.println("\t\t\t3.Number Programs");
        System.out.println("\t\t\t4.Exit");

        System.out.print("\n\t\t\tChoose any one of the type of program : ");
        int n=sc.nextInt();
        sc.nextLine();

        switch(n)
        {
            case 1-> {System.out.println("\t\t\t\tArray Programs");
            ans1.showArrProg(); }
            case 2-> {System.out.println("\t\t\t\tString Programs");
            ans2.showStrProg(); }
            case 3-> { System.out.println("\t\t\t\tNumber Programs"); 
            ans3.showNumProg();}
            case 4-> {System.out.println("\t\t\t\tExit ");
                prog= false;
                return;
            }
            default->{System.out.println("\t\t\tInvalid option ...choose the right one...");}


        }

      }while(prog);
    }

}
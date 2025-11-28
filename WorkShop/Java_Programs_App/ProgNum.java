import java.util.*;
class ProgNum
{ static Scanner sc= new Scanner(System.in);
   
   public ProgNum()
   {}
   

  public void showNumProg()
     {
        boolean s_prog= true;
        do{ 
            System.out.println(" ");  
         
        
        System.out.println("\t\t\t1.Check whether the number is Perfect Number or Not ");
        System.out.println("\t\t\t2.Check whether the number is Perfect Square or Not ");
        System.out.println("\t\t\t3.Sum of first N natural numbers");
        System.out.println("\t\t\t4.Prime Numbers within a given range");
        System.out.println("\t\t\t5.Powers of the Numbers ");
        System.out.println("\t\t\t6.Leap year or not ");
        System.out.println("\t\t\t7.Armstrong Numbers in a given range ");
        System.out.println("\t\t\t8.LCM");
        System.out.println("\t\t\t9.Fibonacci Series up to Nth term");
        System.out.println("\t\t\t10.Find Nth term of Fibonacci Series");
        System.out.println("\t\t\t11.Exit ");
        System.out.println(" ");  
        System.out.print("\t\t\tChoose any one option from above : ");
        int n = sc.nextInt();
        switch(n)
        {
            case 1->{ System.out.println("\t\t\t\tCheck whether the number is Perfect Number or Not");
                      perfectNumber();
            }  
            case 2->{ System.out.println("\t\t\t\tCheck whether the number is Perfect Square or Not"); 
                      perfectSquare();
            }  
            case 3->{ System.out.println("\t\t\t\tSum of first N natural numbers"); 
                       naturalSum();
            }  
            case 4->{ System.out.println("\t\t\t\tPrime Numbers within a given range");
                      primeRange();
            }  
            case 5->{ System.out.println("\t\t\t\tPowers of the Numbers");
                      powerNum();
            }  
            case 6->{ System.out.println("\t\t\t\tLeap year or not ");
                      leapYear();
            }  
            case 7->{ System.out.println("\t\t\t\tArmstrong Numbers in a given range");
                    armstrongRange();
            }  
            case 8->{ System.out.println("\t\t\t\tLCM");
                        lcm();
            }  
             case 9->{ System.out.println("\t\t\t\tFibonacci Series up to Nth term");
                       fiboNth();
            } 
             case 10->{ System.out.println("\t\t\t\tFind Nth term of Fibonacci Series");
                         findNthfibo();
            }  
             case 11->{ System.out.println("\t\t\t\tExit");
             s_prog=false;
             return;
             }         
            default->{ System.out.println("\t\t\tInvalid Option");}
        }


        }while(s_prog);

     }
}

/*
40.	Check whether the number is Perfect Number or Not
41.	Check whether the number is Perfect Square or Not
42.	Sum of first N natural numbers
47.	Prime Numbers within a given range
48.	Powers of the Numbers
49.	Armstrong Numbers
50.	Armstrong Numbers in a given range
61.	LCM
53.	Fibonacci Series up to Nth term
54.	Find Nth term of Fibonacci Series

*/


public void perfectNumber()
    {   System.out.print("Enter number : ");
         int num= sc.nextInt();
         sc.nextLine();
         

         
    } 

public void perfectSquare()
    {   System.out.print("Enter number : ");
         int num= sc.nextInt();
         sc.nextLine();
         

         
    } 

public void naturalSum()
    {   System.out.print("Enter number : ");
         int num= sc.nextInt();
         sc.nextLine();
         

         
    } 

public void primeRange()
    {   System.out.print("Enter number : ");
         int num= sc.nextInt();
         sc.nextLine();
         

         
    } 

public void powerNum()
    {   System.out.print("Enter number : ");
         int num= sc.nextInt();
         sc.nextLine();
         

         
    } 

public void leapYear()
    {   System.out.print("Enter number : ");
         int num= sc.nextInt();
         sc.nextLine();
         

         
    } 

public void armstrongRange()
    {   System.out.print("Enter number : ");
         int num= sc.nextInt();
         sc.nextLine();
         

         
    } 

public void lcm()
    {   System.out.print("Enter number : ");
         int num= sc.nextInt();
         sc.nextLine();
         

         
    } 

public void fiboNth()
    {   System.out.print("Enter number : ");
         int num= sc.nextInt();
         sc.nextLine();
         

         
    } 

public void findNthfibo()
    {   System.out.print("Enter number : ");
         int num= sc.nextInt();
         sc.nextLine();
         

         
    }            
           
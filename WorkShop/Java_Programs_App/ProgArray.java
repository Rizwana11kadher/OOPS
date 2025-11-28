import java.util.*;
class ProgArray
{  static Scanner sc= new Scanner(System.in);

  int [] arr;
  public ProgArray()
  {}
  

   public void showArrProg()
     {
        boolean s_prog= true;
        do{ 
            System.out.println(" ");  
         
        
        System.out.println("\t\t\t1.Reverse Array. ");
        System.out.println("\t\t\t2.Remove Duplicates ");
        System.out.println("\t\t\t3.Shift all 1 to left and 0 to right. ");
        System.out.println("\t\t\t4.Sort. ");
        System.out.println("\t\t\t5.Search. ");
        System.out.println("\t\t\t6.Max Sum of SubArray");
        System.out.println("\t\t\t7.Rotation.");
        System.out.println("\t\t\t8.Nth largest.");
        System.out.println("\t\t\t9.Count total prime");
        System.out.println("\t\t\t10.Product  of Sub Array");
        System.out.println("\t\t\t11.Exit");
        System.out.println(" ");  
        System.out.print("\t\t\tChoose any one option from above : ");
        int n = sc.nextInt();
        switch(n)
        {
            case 1->{ System.out.println("\t\t\t\tReverse Array.");
                     doReverseArray();
                 }  
            case 2->{ System.out.println("\t\t\t\tRemove Duplicates ");
                    remDup();
            }  
            case 3->{ System.out.println("\t\t\t\tShift all 1 to left and 0 to right.");
                    shift();
            }  
            case 4->{ System.out.println("\t\t\t\tSort");
                    sort();
            }  
            case 5->{ System.out.println("\t\t\t\tSearch. ");
                    search();
            }  
            case 6->{ System.out.println("\t\t\t\tMax Sum of SubArray");
                     maxSubSum()
            }  
            case 7->{ System.out.println("\t\t\t\tRotation.");
                    rotation();
            }  
            case 8->{ System.out.println("\t\t\t\tNth largest.");
                    nthLargest();
            }  
             case 9->{ System.out.println("\t\t\t\tCount total prime");
                     countPrime();
            } 
             case 10->{ System.out.println("\t\t\t\tProduct  of Sub Array");
                     prodSub();
            }  
             case 11->{ System.out.println("\t\t\t\tExit");
             s_prog=false;
             return;
             }         
            default->{ System.out.println("\t\t\tInvalid Option");}
        }


        }while(s_prog);

     }

    public void doReverseArray()
    {   System.out.print("Enter size : ");
         int size= sc.nextInt();
         sc.nextLine();
         arr=new int[size] ;
         System.out.println("Get elements : " );
         for (int i =0; i<arr.length;i++)
         {  
            arr[i]=sc.nextInt();

         }
        System.out.println("Reversed array: " );
        for(int i=arr.length-1;i>=0;i--)
        {System.out.print(arr[i] + " ");}
         
    }

    

    public void remDup()
   {
    System.out.print("Enter size : ");
    int size = sc.nextInt();
    sc.nextLine();

    arr = new int[size];
    System.out.println("Get elements : ");

    for (int num = 0; num < arr.length; num++) {
        arr[num] = sc.nextInt();  
    }

    int count = 0;

    // Mark duplicates as MAX_VALUE
    for (int i = 0; i < arr.length; i++) {

        if (arr[i] == Integer.MAX_VALUE)  
            continue;

        for (int j = i + 1; j < arr.length; j++) {

            if (arr[i] == arr[j]) {    
                count++;
                arr[j] = Integer.MAX_VALUE;   // mark duplicate
            }
        }
    }

    // Create result array  
    int[] res = new int[arr.length - count];

    // Copy only non-MAX_VALUE items
    int j = 0;   
    for (int i = 0; i < arr.length; i++) {

        if (arr[i] != Integer.MAX_VALUE) {  
            res[j] = arr[i];
            j++;
        }
    }

    System.out.println(Arrays.toString(res));
   }
    public void shift()
    {   System.out.print("Enter size : ");
         int size= sc.nextInt();
         sc.nextLine();
         arr=new int[size] ;
         System.out.println("Get elements : " );
         for (int i =0; i<arr.length;i++)
         {  
            arr[i]=sc.nextInt();

         }

         int l=0, r=arr.length-1;
         System.out.println(Arrays.toString(arr));
         while(l<r)
         {
            if(arr[l]==0 && arr[r]==1)
            {int temp=arr[l];
            arr[]=arr[r]
            arr[r]=temp;
            l++;
            r--;
            }

            if(arr[l]==1)
            {l++;}

            if(arr[r]==0)
            {r--;}
         }
         System.out.println(Arrays.toString(arr));
    }   

    public void sort()
    {   System.out.print("Enter size : ");
         int size= sc.nextInt();
         sc.nextLine();
         arr=new int[size] ;
         System.out.println("Get elements : " );
         for (int i =0; i<arr.length;i++)
         {  
            arr[i]=sc.nextInt();

         }
    } 

    public void search()
    {   System.out.print("Enter size : ");
         int size= sc.nextInt();
         sc.nextLine();
         arr=new int[size] ;
         System.out.println("Get elements : " );
         for (int i =0; i<arr.length;i++)
         {  
            arr[i]=sc.nextInt();

         }
    } 

    public void maxSubSum()
    {   System.out.print("Enter size : ");
         int size= sc.nextInt();
         sc.nextLine();
         arr=new int[size] ;
         System.out.println("Get elements : " );
         for (int i =0; i<arr.length;i++)
         {  
            arr[i]=sc.nextInt();

         }
    } 

    public void rotation()
    {   System.out.print("Enter size : ");
         int size= sc.nextInt();
         sc.nextLine();
         arr=new int[size] ;
         System.out.println("Get elements : " );
         for (int i =0; i<arr.length;i++)
         {  
            arr[i]=sc.nextInt();

         }
    } 

    public void nthLargest()
    {   System.out.print("Enter size : ");
         int size= sc.nextInt();
         sc.nextLine();
         arr=new int[size] ;
         System.out.println("Get elements : " );
         for (int i =0; i<arr.length;i++)
         {  
            arr[i]=sc.nextInt();

         }
    } 

    public void countPrime()
    {   System.out.print("Enter size : ");
         int size= sc.nextInt();
         sc.nextLine();
         arr=new int[size] ;
         System.out.println("Get elements : " );
         for (int i =0; i<arr.length;i++)
         {  
            arr[i]=sc.nextInt();

         }
    } 

    public void prodSub()
    {   System.out.print("Enter size : ");
         int size= sc.nextInt();
         sc.nextLine();
         arr=new int[size] ;
         System.out.println("Get elements : " );
         for (int i =0; i<arr.length;i++)
         {  
            arr[i]=sc.nextInt();

         }
    } 

}
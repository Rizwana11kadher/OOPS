import java.util.*;
class Employee 
{
	int id;
	String dept;
	String name;
	double sal;
	
	Employee(int id , String dept , String name , double sal )
	{
		this.id= id;
		this.dept=dept;
		this.name= name;
		this.sal=sal;
    }
	
	public void detailsOfEmp()
	{
        System.out.println("id "+ id);
		System.out.println("dept "+ dept);
		System.out.println("name "+ name);
		System.out.println("sal "+ sal);
		
    } 
}

class EmployeeObj
{     static Scanner sc = new Scanner(System.in);
	  public static void main(String [] args) 
    	{
			Employee [] emp = new Employee[10];  // 
			int count=0;
			
			while (true)
			{
				System.out.println("\t\t\tWELCOME TO EMPLOYEE MANAGEMENT SYSTEM");
				System.out.println("\t\t\t1.Add Employees");
				System.out.println("\t\t\t2.List Employees");
				System.out.println("\t\t\t3.Remove Employees");
				System.out.println("\t\t\t4.Search Employees");
				System.out.println("\t\t\t5.Exit");
				System.out.print("Select your choice : ");
                int num= sc.nextInt();
				
				switch (num)
				{
				case 1->{ System.out.println("\t\t\t1.Add Employees");
				if (count<emp.length)
				{  System.out.print("Give input for id: ");
					int id=sc.nextInt();
					sc.nextLine();
					 System.out.print("Give input for dept: ");
					 String dept= sc.nextLine();
					  System.out.print("Give input for name: ");
					  String name=sc.nextLine();
					   System.out.print("Give input for sal: ");
					    double sal = sc.nextDouble();
						  System.out.println("Employee " + ( count + 1) + " Added");
						  emp[count++]=new Employee( id , dept , name , sal);					  
						
				}
				else{
					 System.out.println("You cannot add employee as the list is full...");
				}
				
				
				
				}
				case 2->{ System.out.println("\t\t\t2.List Employees ");
				        
						 if (count==0)  // u have not added anything into the list 
						 { System.out.println("Nothing was added in the list to show...");
						 }
						 else
							 {for (int i=0;i<emp.length ;i++)
				                   {
						           	 if (emp[i]!=null )
							           { System.out.println("Listing the details of employee " + i+1 + " is: ");
										 emp[i].detailsOfEmp();}
							           
				                   }
						     }				        
				        
				        }
				case 3->{ System.out.println("\t\t\t3.Remove Employees");
				System.out.print("Enter ID : ");
				
					int enterid= sc.nextInt();
					sc.nextLine();
					boolean flag = false;
					for (int i=0;i<emp.length ;i++ )
					{
						if (emp[i]!=null && emp[i].id == enterid)
						{
							emp[i] = null;
							flag = true;
							System.out.println("Successfully removed..." + i+1 + "employee ");
						}
						
					}
					 if (!flag)
					 {
						 System.out.println("ID has not matched with any of the employee....So it is not possible to remove the id... ");
					 }
				}
				
				case 4->{ System.out.println("\t\t\t4.Search Employees");
				System.out.print("Enter Name : ");
				String searchname = sc.nextLine();
				boolean found=false;
				
				for (int i =0;i<emp.length ;i++ )
				{
					if (emp[i]!=null && emp[i].name.equalsIgnoreCase(searchname))
				      {  System.out.println("\nEmployee found: ");
					     emp[i].detailsOfEmp();
					    found = true;
				      }
					
				}
				
				if (!found )
				{ 
					System.out.println("The employee which u r searching is not present in the Emp management system ...");
				}
				
				}
				case 5->{
					System.out.println("Exit....\n\t\t\tThank you.... ");
				     return;
				}
				default->{System.out.println("Invalid option....choose the right option  ");}
				
				
				}
			}
			}
		}

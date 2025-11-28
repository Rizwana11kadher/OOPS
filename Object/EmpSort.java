class EmpSort
{
	
		// states
		String name;
		int id;
		double salary;
		//constructors
		 public EmpSort(){
			}
		
		 EmpSort( String name, int id , double salary){
			this.name=name;
			this.id=id;
			this.salary=salary;
		  }
		
		//Behavoiours
		public void detailsOfEmp()
		{ System.out.println("Name : " + name);
		   System.out.println("id : " + id);
		    System.out.println("salary : " + salary);
		}
}
  
  
  
class EmpSortObj
{
	public static void main (String[]args)
	{
		EmpSort e1= new EmpSort("Rizwana",1,100);
		EmpSort e2= new EmpSort("Sobitha",2,500);
		EmpSort e3= new EmpSort("Abarna",3,400);
		EmpSort e4= new EmpSort("Steffy",4,200);
		EmpSort e5= new EmpSort("Farhana",5,300);
		
		EmpSort[] emp= {e1,e2,e3,e4,e5};
		  
		  for (int i=0;i<emp.length-1 ;i++ )
		  {
			  for (int j =0;j<emp.length-1 ;j++ )
			  {
				  if (emp[j].salary> emp[j+1].salary)
				  {
					  EmpSort temp= emp[j];
					  emp[j]= emp[j+1];
					  emp[j+1]= temp;
				  }
			  }
		  }
		  
		  for (int i=0; i<emp.length ;i++ )
		  {
			  emp[i].detailsOfEmp();
			  System.out.println("*************************");
		  }
		
	}
}
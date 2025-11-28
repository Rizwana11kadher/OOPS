class  StuGrade
{
	// states
	String name;
	int marks;
	
	
	//constructor
	public StuGrade(){}
	
	public StuGrade(String name, int marks){
		
		this.name=name;
		this.marks= marks;
	
	}	
		
	//behaviours
	public void detailsOfStu()
	{
		System.out.println("Name : " + name);
		System.out.println("Marks : " + marks);
		
	}
	
}

class StuGradeObj
{
	public static void main(String[]args)
	{
      StuGrade b1= new StuGrade("ABC",35);
	   StuGrade b2= new  StuGrade("DEF",84);
	   StuGrade b3= new StuGrade("GHI", 92);
		StuGrade b4= new  StuGrade("JKL",99);
		StuGrade b5= new StuGrade("MNO",50);
				
   StuGrade [] grade= {b1,b2,b3,b4,b5};
	   for (int i=0;i<grade.length ; i++)
	   { if ( grade[i].marks>75)
	      {
		   grade[i].detailsOfStu();
		   System.out.println("**************************");
	      }
	   }
		
		
	}
}


import java.util.Arrays;
class Student 
{  // states and behaviours should be non- static members we can have static member as per requirement
	// states
	int id ;
	String name;
	double marks;
	static  String school = "GHSS";
	
	
	// constructor 
	public Student(int id ,String name , double marks)
	{
		this.id=id;
		this.name=name;
		this.marks= marks;		
	}
	
	//behaviours
	
	public void detailsOfStudent()
	{
		System.out.println("id : " + id);
		System.out.println("name : " + name);
		System.out.println("marks : " + marks);
		System.out.println("school : " + school);
	}
}


class StuObj
{
	
	public static void main(String[] args)
	{
		Student s1= new Student(1,"Rizwana", 40);
		Student s2= new Student(2, "Shobitha" , 20);
		Student s3= new Student(3, "Abarna" , 70);
		Student s4= new Student(4, "Steffy" , 100);
		
		System.out.println(s1);
		//System.out.println(name);
		System.out.println(s1.name);
		System.out.println(s1.school);  // we can access static and non static members using obj ref 
		
		System.out.println("\n\n\n");
		
		// Student[] stu = {s1,s2,s3,s4};
		
		Student[] stu = new Student[4];
		stu[0]=s1;
		stu[1]=s2;
		stu[2]=s3;
		stu[3]=s4;
		
		for (int i=0; i<stu.length ; i++ )
		{
		 if (stu[i].marks>10)
		 {
			 stu[i].detailsOfStudent();
			 System.out.println("***************");
		 }	
		}
		
		for (int i=0; i<stu.length-1 ; i++ )
		{ 
			for (int j =0;j<stu.length-1 ;j++ )
			{
				 if (stu[j].marks>stu[j+1].marks)
				{
					Student temp = stu[j];
					stu[j]= stu[j+1];
					stu[j+1]=temp;
				}
			}
		
		}
		
		System.out.println(Arrays.toString(stu));
		
		System.out.println("\n\n\n");
		
		System.out.println("THE SORTED STUDENT DETAILS BASED ON MARKS : ");
		
		
		for (int i=0; i<stu.length;i++ )
		{
			stu[i].detailsOfStudent();
			System.out.println("***************");
		}
	}
}
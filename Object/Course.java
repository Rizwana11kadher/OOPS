
class Course
{


	// states
	String name;
	String course;
	
	
	//constructor
	public Course(){}
	
	public Course(String name, String course){
		
		this.name=name;
		this.course=course;
		
	}	
		
	//behaviours
	public void detailsOfCourse()
	{
		System.out.println("Name : " + name);
		System.out.println("Course: " + course);
		
	}
	
}

class CourseObj
{
	public static void main(String[]args)
	{
		Course b1= new Course("Rizwana", "Java");
		Course b2= new Course("Sobi", "SQL");
		Course b3= new Course( "Abarna", "Manual Testing");
		Course b4= new Course("Steffy","Java");
		Course b5= new Course("Farhana","Selenium");
				
      Course[] crs= {b1,b2,b3,b4,b5};
	   for (int i=0;i<crs.length ; i++)
	   { if (crs[i].course.equalsIgnoreCase("Java"))
	      {
		   crs[i].detailsOfCourse();
		   System.out.println("****************");
	      }
	   }
		
		
	}
}

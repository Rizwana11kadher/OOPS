class Hotel
{


	// states
	String name;
	String location;
	double rating;
	
	//constructor
	public Hotel(){}
	
	public Hotel(String name, String location, double rating){
		
		this.name=name;
		this.location= location;
		this.rating=rating;
	}	
		
	//behaviours
	public void detailsOfHotel()
	{
		System.out.println("Name : " + name);
		System.out.println("Location : " + location);
		System.out.println("Rating : " + rating);
	}
	
}

class HotelObj
{
	public static void main(String[]args)
	{
		Hotel b1= new Hotel("Rizwana", "Kalpakkam", 5);
		Hotel b2= new Hotel("Sobi", "Kanyakumari", 4.5);
		Hotel b3= new Hotel( "Abarna", "Salem", 3.6);
		Hotel b4= new Hotel("Steffy","Vellore",2);
		Hotel b5= new Hotel("Farhana","Madurai",4);
				
      Hotel[] hotel= {b1,b2,b3,b4,b5};
	   for (int i=0;i<hotel.length ; i++)
	   { if (hotel[i].rating>3)
	      {
		   hotel[i].detailsOfHotel();
		   System.out.println("****************");
	      }
	   }
		
		
	}
}

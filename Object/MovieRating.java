class  MovieRating
{
	// states
	String name;
	int rating;
	int year;
	
	//constructor
	public MovieRating(){}
	
	public MovieRating(String name, int rating, int year){
		
		this.name=name;
		this.rating= rating;
		this.year=year;
	}	
		
	//behaviours
	public void detailsOfMR()
	{
		System.out.println("Name : " + name);
		System.out.println("Rating : " + rating);
		System.out.println("Year : " + year);
	}
	
}

class MovieRatingObj
{
	public static void main(String[]args)
	{
      MovieRating b1= new  MovieRating("ABC",3, 2250);
	   MovieRating b2= new  MovieRating("DEF",5, 2500);
	   MovieRating b3= new  MovieRating("GHI", 1, 1500);
		 MovieRating b4= new  MovieRating("JKL",4,2580);
		 MovieRating b5= new  MovieRating("MNO",2,3000);
				
     MovieRating  [] movie= {b1,b2,b3,b4,b5};
	   for (int i=0;i<movie.length ; i++)
	   { if ( movie[i].rating<3)
	      {
		   movie[i].detailsOfMR();
		   System.out.println("**************************");
	      }
	   }
		
		
	}
}

class  BookFilter
{
	// states
	String title;
	String author;
	double price;
	
	//constructor
	public BookFilter(){}
	
	public BookFilter(String title, String author, double price){
		
		this.title=title;
		this.author= author;
		this.price=price;
	}	
		
	//behaviours
	public void detailsOfBF()
	{
		System.out.println("Title : " + title);
		System.out.println("Author : " + author);
		System.out.println("Price : " + price);
	}
	
}

class BookFilterObj
{
	public static void main(String[]args)
	{
		BookFilter b1= new BookFilter("ABC","Rizwana", 250);
		BookFilter b2= new BookFilter("DEF","Sobi", 500);
		BookFilter b3= new BookFilter("GHI", "Abarna", 1500);
		BookFilter b4= new BookFilter("JKL","Steffy",2580);
		BookFilter b5= new BookFilter("MNO","Farhana",30);
				
      BookFilter[] book= {b1,b2,b3,b4,b5};
	   for (int i=0;i<book.length ; i++)
	   { if (book[i].price>500)
	      {
		   book[i].detailsOfBF();
		   System.out.println("****************");
	      }
	   }
		
		
	}
}

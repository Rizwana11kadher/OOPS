
class  EmpBonus
{
	// states
	String name;
	double salary;
	int experience;
	
	//constructor
	public EmpBonus(){}
	
	public EmpBonus(String name, int price, int quantity){
		
		this.name=name;
		this.price= price;
		this.quantity=quantity;
	}	
		
	//behaviours
	public void detailsOfPro()
	{
		System.out.println("Name : " + name);
		System.out.println("Price: " + price);
		System.out.println("Quantity : " + quantity);
	}
	
}

class ProductObj
{
	public static void main(String[]args)
	{
      Product b1= new  Product("ABC", 2250,12);
	   Product b2= new  Product("DEF", 2500,10);
	   Product b3= new  Product("GHI", 1500,5);
		 Product b4= new  Product("JKL",2580,3);
		 Product b5= new  Product("MNO",3000,4);
				
     Product [] pro= {b1,b2,b3,b4,b5};
	   for (int i=0;i<pro.length ; i++)
	   { if ( pro[i].quantity<=10)
	      {
		   pro[i].detailsOfPro();
		   System.out.println("**************************");
	      }
	   }
		
		
	}
}

class  Car
{
	// states
	String model;
	String brand;
	double price;
	
	//constructor
	public Car(){}
	
	public Car(String model, String brand, double price){
		
		this.model=model;
		this.brand= brand;
		this.price=price;
	}	
		
	//behaviours
	public void detailsOfCar()
	{
		System.out.println("Model : " + model);
		System.out.println("brand : " + brand);
		System.out.println("Price : " + price);
	}
	
}

class CarObj
{
	public static void main(String[]args)
	{
		Car b1= new Car("ABC","Tata", 2500000);
		Car b2= new Car("DEF","Toyota", 500000);
		Car b3= new Car("GHI", "Hyundai", 1500000);
		Car b4= new Car("JKL","BMW",2580000);
		Car b5= new Car("MNO","Kia",300000);
				
      Car[] cp= {b1,b2,b3,b4,b5};
	   
	   for (int i=0; i<cp.length-1 ; i++ )
		{ 
			for (int j =0;j<cp.length-1 ;j++ )
			{
				 if (cp[j].brand .compareTo(cp[j+1].brand)>0)
				{
					Car temp = cp[j];
					cp[j]= cp[j+1];
					cp[j+1]=temp;
				}
			}
		
		}
		
		  for (int i=0; i<cp.length ;i++ )
		  {
			  cp[i].detailsOfCar();
			  System.out.println("*************************");
		  }
		
		
	}
}

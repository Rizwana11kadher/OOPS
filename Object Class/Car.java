class Car 
{
 String name ;
 String color;
 double price ;

 Car(String name , String color , double price)
 {
    this.name = name;
    this.color= color ;
    this.price = price;

 }

 public String toString( )
 { 
    return ( name +": " + color + ": " + price );
 }

}

class Sim
{
 String  operator_name ;
 String bandwidth;
 

 Sim(String operator_name , String bandwidth)
 {
    this.operator_name = operator_name;
    this.bandwidth= bandwidth ;
    

 }

 public String toString( )
 { 
    return ( operator_name +": " + bandwidth );
 }

}

class Laptop
{
 String  name ;
 double price;
 

 Laptop(String name , double price)
 {
    this.name = name;
    this.price= price;
    

 }

 public String toString( )
 { 
    return ( name +": " + price );
 }

}

class CarObj
{
    public static void main(String[]args)
    {
     Object ref1=new Car("BMW","Red",3000000);
     Object ref2=new Car("Swift","Black",4000000);
     Object ref3=new Car("Kia","White",5000000);


     Object ref4=new Sim("Airtel","5G");
     Object ref5=new Sim("Jio","4G");
     Object ref6=new Sim("BSNL","3G");


    Object ref7=new Laptop("HP",50000);
    Object ref8=new Laptop("Lenovo",60000);
    Object ref9=new Laptop("Dell",70000);
    Object ref0=new Laptop("Asus",80000);

    System.out.println(ref1);
     System.out.println(ref2);
      System.out.println(ref3);
       System.out.println(ref4);
        System.out.println(ref5);
         System.out.println(ref6);
          System.out.println(ref7);
           System.out.println(ref8);
            System.out.println(ref9);
             System.out.println(ref0);

    }
}

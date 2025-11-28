class Vehicle
{
   private int speed;

   Vehicle(int speed)
   {
    this.speed = speed;

   }

   public int getSpeed()
   {
     return speed;
   }

   public void showSpeed()
{
    System.out.println("Speed of the car is : " + speed);
}

}

class Car extends Vehicle
{
  Car(int speed )
  { 
    super( speed );
    //LOAD INSTRUCTIONS 

  }

public void playmusic()
{
    System.out.println("Music is playing...");
}


}

class CarObj
{
   public static void main(String[]args)
   {
    Car c1= new Car(50);
    Car c2= new Car(30);

    c1.showSpeed();
     System.out.println(c1.getSpeed());
    c2.playmusic();
   }


}
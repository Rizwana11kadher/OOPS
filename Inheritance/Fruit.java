 class Fruit
 {
    private String taste;

    Fruit(String taste)
    { this.taste= taste;}

    public String getTaste()
    { return  taste;}
 }
 class Mango extends Fruit
 {
    Mango( String taste)
    {
        super(taste);
    }

    public void showMango()
    {
        System.out.println("Mango taste "+  getTaste());
    }
 }
 class Apple extends Fruit
 {
   Apple( String taste)
   {
    super(taste);
   }
   public void showApple()
    {
        System.out.println("Apple taste "+ getTaste());
    }

   }
 

 class FruitObj
 { 
  public static void main(String[]args)
  {
   Mango ref = new Mango("Sweet ");
   Apple fare= new Apple("Not bad ");

   ref.showMango();
   fare.showApple();
  }

 }
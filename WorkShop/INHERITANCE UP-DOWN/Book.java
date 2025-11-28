class Book
{
String author  ;
double price ;

Book(String author , double price)
{
  this.author = author;
  this.price = price;
}

}

class Story extends Book
{
String title;
int total_page;

Story(String title, int total_page, String author, double price )
{
   super(author, price);
   this.title= title;
   this.total_page = total_page;
}
public void detOfStory()
{
    System.out.println("The author of the story is " + author);
     System.out.println("The price of the story is " + price);
      System.out.println("The title of the story is " + title);
       System.out.println("The total page of the story is " + total_page);
       System.out.println("*****************************************");

}


}

class Subject extends Book
{
String sub_name;
int total_page;

Subject(String sub_name, int total_page, String author, double price )
{
   super(author, price);
   this.sub_name= sub_name;
   this.total_page = total_page;
}
public void detOfSubject()
{
    System.out.println("The author of the story is " + author);
     System.out.println("The price of the story is " + price);
      System.out.println("The title of the story is " + sub_name);
       System.out.println("The total page of the story is " + total_page);
       System.out.println("*****************************************");


}


}

class BookObj
{
   public static void main(String[] args)
   {
   Book a1= new Story("Thirukural",1130,"Thiruvalluvar",500);
   Book a2 = new Subject("Tamil",700,"Rizwana",600);

   Story ref1 = (Story) a1;
   Subject ref2= (Subject) a2;

   ref1.detOfStory();
   ref2.detOfSubject();
   }



}
class Test
{
    int x = 10;

    Test()
    {
        this(10);
        System.out.println("Steffy");
    }

    Test(int x)
    {
        this('a');
        System.out.println("Rizwana ");
    }

    Test( char a)
    {
        this(4.5,"Hi");
        System.out.println("Lalitha ");
    }

    Test(double b , String d)
    {
        // Load instructions 

        System.out.println("Farzana ");
    }

   public static void main(String[]args){
    Test ref = new Test();}
}

/*
Farzana 
Lalitha 
Rizwana 
Steffy
*/
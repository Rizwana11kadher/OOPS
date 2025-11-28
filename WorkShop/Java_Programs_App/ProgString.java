import java.util.*;
class ProgString
{   static Scanner sc= new Scanner(System.in);
    
    public ProgString()
    {}
    

     public void showStrProg()
     {
        boolean s_prog= true;
        do{ 
            System.out.println(" ");  
         
        
        System.out.println("\t\t\t1.Check whether the given strings are anagrams or not. ");
        System.out.println("\t\t\t2.Check whether one string is a rotated version of another. ");
        System.out.println("\t\t\t3.Sort and print characters from a mixed string in a defined pattern.");
        System.out.println("\t\t\t4.Print unique elements from a string");
        System.out.println("\t\t\t5.Reverse String of words as well as position & UP TO LC - LC TO UP ");
        System.out.println("\t\t\t6.Compress a string based on consecutive characters.");
        System.out.println("\t\t\t7.Expand a string based on number occurrences.");
        System.out.println("\t\t\t8.Write a Java program to check whether a number is a cyclic prime or not.");
        System.out.println("\t\t\t9.Remove duplicate elements. String arr = \"hello\";");
        System.out.println("\t\t\t10.Panagram");
        System.out.println("\t\t\t11.Exit");
        System.out.println(" ");  
        System.out.print("\t\t\tChoose any one option from above : ");
        int n = sc.nextInt();
        switch(n)
        {
            case 1->{ System.out.println("\t\t\t\tCheck whether the given strings are anagrams or not. ");
                       doAnagram();}  
            case 2->{ System.out.println("\t\t\t\tCheck whether one string is a rotated version of another.");
            dorotation();}  
            case 3->{ System.out.println("\t\t\t\tSort and print characters from a mixed string in a defined pattern.");}  
            case 4->{ System.out.println("\t\t\t\tPrint unique elements from a string");
                     printUnique();}  
            case 5->{ System.out.println("\t\t\t\tReverse String of words as well as position & UP TO LC - LC TO UP ");}  
            case 6->{ System.out.println("\t\t\t\tCompress a string based on consecutive characters.");}  
            case 7->{ System.out.println("\t\t\t\tExpand a string based on number occurrences.");}  
            case 8->{ System.out.println("\t\t\t\tWrite a Java program to check whether a number is a cyclic prime or not");}  
            case 9->{ System.out.println("\t\t\t\tRemove duplicate elements. String arr = \"hello\";");} 
            case 10->{ System.out.println("\t\t\t\tPanagram");}  
            case 11->{ System.out.println("\t\t\t\tExit");
             s_prog=false;
             return;
             }         
            default->{ System.out.println("\t\t\tInvalid Option");}
        }


        }while(s_prog);

     }
}


public void doAnagram()
{
    System.out.println("Enter String value1: ");
    String s1= sc.nextLine();
     System.out.println("Enter String value2: ");
     String s2= sc.nextLine();
     s1= s1.toUpperCase();
     s2= s2.toUpperCase();
     char[] a = s1.toCharArray();
     char[] b = s2.toCharArray();

     Arrays.sort(a);
     Arrays.sort(b);

     s1.equals(s2);

}

/*
133.	Print each word separately from a group of words in a string container (Do it for reverse direction also).
134.	Reverse each word in a given string while maintaining its same position.
135.	Write a Java program: Input: Hi how are → Output: er awo hiH
 String Comparison and Checking
136.	Check whether the given strings are anagrams or not. 
            Example: s1 = Earth, s2 = Heart → Output: true
137.	Check whether one string is a rotated version of another. 
             Example: s1 = abcde, s2 = cdeab → Output: true
138.	Count the number of uppercase, lowercase, digits, and special characters in a string. 
            Example: Input: Riz###WA456na
 String with Numbers
139.	Add all digits present in a string. Example: Input: Ri89252Z
140.	Reverse only the letters in a string, keeping special characters in their same                        positions. Input: Hi@how#are → Output: er@awo#hiH
Sorting and Unique Elements
141.	Sort and print characters from a mixed string in a defined pattern.
            Input: A d z G Z b c E g B → Output: A b c B E d g G z Z
142.	Print unique elements from a string. Example: "a d b a c d b"
String to Integer and Encoded Strings
143.	Convert a string into integers.
144.	Write a program: Input: Hi I Am Rizwana → Output: rIZWANA aM i hI
String Compression and Expansion
145.	Compress a string based on consecutive characters. Input: aaabbaac → Output: a3b2a2c1
146.	Expand a string based on number occurrences. Input: "a4b12c14d3" → Output:
 aaaa
sbbbbbbbbbbbb
 cccccccccccccc
 ddd
Advanced String Problems
147.	Write a Java program to check whether a number is a cyclic prime or not.
148.  input : String[] res= {543, 5124, 8 , 15 , 346 }
ouput: {5124, 15, 346 , 543 , 8}
149.Remove duplicate elements. String arr = "hello";
150.Panagram
*/
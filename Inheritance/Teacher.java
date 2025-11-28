class Teacher
{
    private String  subject;

    Teacher(String subject)
    {
        this.subject = subject;
    }

    public String getSubject()
    {
        return subject;
    }

    public void teach()
    {
        System.out.println("Staff is teaching " + subject + " subject");
    }
}

class JavaTeacher extends Teacher
{
   JavaTeacher(String subject)
   { 
      super(subject);

   }
 
   public void teachJava()
   {
    System.out.println(" Java Staff is taking "+ getSubject() + " class");
   }

}

class TeacherObj
{
    public static void main(String[] args)
    {
        JavaTeacher ref = new JavaTeacher("Java");
        ref.teach();
        ref.teachJava();
    }

}
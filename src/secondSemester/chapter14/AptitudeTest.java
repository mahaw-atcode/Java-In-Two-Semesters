package secondSemester.chapter14;

import java.io.IOException;

public class AptitudeTest
{
    public static void main(String[] args)
    {
      try{
          int score;
          System.out.println("Enter aptitude test score: ");
          score = TestException.getInteger(); // calling class method
          if (score >= 50) {
              System.out.println("you have a place on the course!");
          }
          else{
              System.out.println("Sorry, you failed your test");
          }
      }
       // if something goes wrong!
      catch(NumberFormatException e){
          System.out.println("You entered an invalid number!");
      }
      catch(IOException e)
      {
          System.out.println(e); // calls toString method;
      }

        System.out.println("Goodbye!");

    }
}
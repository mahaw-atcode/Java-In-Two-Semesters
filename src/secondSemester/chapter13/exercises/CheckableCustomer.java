package chapter13.exercises;
import chapter13.Checkable;
public class CheckableCustomer extends Customer implements Checkable
{
    public CheckableCustomer(String IdIn, String nameIn, double limitIn)
    {
        super(IdIn,nameIn,limitIn);
    }
    @Override
    public boolean check()
    {
         String id = getCustomerId();
         boolean idLength = id.length() == 4;
         boolean isLetter  = Character.isLetter(id.charAt(0));
         boolean isNumber ;

         for(int i =1;i <= 3; i++) // started from 1 since the characters after
             // the letter have to be digits
         {
             if(!Character.isDigit(id.charAt(i))){
                 isNumber =false;
             };

         }
          isNumber= true;


         if(!idLength)
         {
             System.out.println("ID length can not be less than or greater than 4");
             return false;
         }
         else if(!(isLetter || isNumber))
         {
             System.out.println("The ID must be a letter followed by  digits");
             return false;
         }
         else
         {
            return true;
         }
    }

}

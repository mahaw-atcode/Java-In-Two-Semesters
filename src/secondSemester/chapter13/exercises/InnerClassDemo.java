package chapter13.exercises;
import chapter13.Checkable;

public class InnerClassDemo {
    public static void main(String [] args){

        // inner class
        class CheckableCustomer extends Customer implements Checkable
        {
            CheckableCustomer(String IdIn, String nameIn, double limitIn)
            {
                super(IdIn,nameIn,limitIn);
            }
            @Override
            public boolean check()
            {

                String id = getCustomerId();
                boolean idLength = id.length() == 4;
                boolean isLetter  = Character.isLetter(id.charAt(0));;
                boolean isNumber = false ;

                for(int i =1;i <= 3; i++) // started from 1 since the characters after
                // the letter have to be digits
                {
                    isNumber = Character.isDigit(id.charAt(i));

                }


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


        chapter13.exercises.CheckableCustomer account1 = new chapter13.exercises.CheckableCustomer("2213","JOhn", 100);
        chapter13.exercises.CheckableCustomer account2 = new chapter13.exercises.CheckableCustomer("A124", "Bob", 200);

        System.out.println("account1 is " + checkValidity(account1));
        System.out.println("account2 is " + checkValidity(account2));
    }

    private static String checkValidity(CheckableCustomer objectIn)
    {
        if(objectIn.check())
        {
            return "valid";
        }
        else
        {
            return "invalid";
        }
    }


}

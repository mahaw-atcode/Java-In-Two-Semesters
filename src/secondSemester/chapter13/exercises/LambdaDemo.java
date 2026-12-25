package chapter13.exercises;

import chapter13.Checkable;

public class LambdaDemo
{
    public static void main (String [] args){
        CheckableCustomer customer1 = new CheckableCustomer("A124","John",100);
        CheckableCustomer customer2 = new CheckableCustomer("D10","Dany", 200);



        System.out.println("oblong is "  + checkValidity( () ->
        {
            String id = customer1.getCustomerId();
            boolean idLength = id.length() == 4;
            boolean isLetter = Character.isLetter(id.charAt(0));
            ;
            boolean isNumber = false;

            if (idLength) {
                for (int i = 1; i <= 3; i++) // started from 1 since the characters after
                // the letter have to be digits
                {
                    isNumber = Character.isDigit(id.charAt(i));

                }
            }


            if (!idLength) {
                System.out.println("ID length can not be less than or greater than 4");
                return false;
            } else if (!(isLetter || isNumber)) {
                System.out.println("The ID must be a letter followed by  digits");
                return false;
            } else {
                return true;
            }



        }
        ));

        // this checks that hte length and the height are not equal
        System.out.println("Oblong is " + checkValidity( () ->
                {
                    String id = customer2.getCustomerId();
                    boolean idLength = id.length() == 4;
                    boolean isLetter = Character.isLetter(id.charAt(0));
                    ;
                    boolean isNumber = false;

                    if (idLength) {
                        for (int i = 1; i <= 3; i++) // started from 1 since the characters after
                        // the letter have to be digits
                        {
                            isNumber = Character.isDigit(id.charAt(i));

                        }
                    }


                    if (!idLength) {
                        System.out.println("ID length can not be less than or greater than 4");
                        return false;
                    } else if (!(isLetter || isNumber)) {
                        System.out.println("The ID must be a letter followed by  digits");
                        return false;
                    } else {
                        return true;
                    }
                }
        ));

    }


    private static String checkValidity(Checkable objectIn) {
        if (objectIn.check())
        {
            return "valid ";
        }
        else
        {
            return "invalid";
        }

    }


}
